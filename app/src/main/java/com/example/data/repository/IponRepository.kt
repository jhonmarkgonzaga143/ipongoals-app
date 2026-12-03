package com.example.data.repository

import com.example.data.local.IponDao
import com.example.data.local.SavingsChallengeEntity
import com.example.data.local.SavingsGoalEntity
import com.example.data.local.SavingsTransactionEntity
import com.example.data.local.UnlockedAchievementEntity
import com.example.data.local.UserPrefsDataStore
import com.example.data.model.AchievementCatalog
import com.example.data.model.AchievementDefinition
import com.example.data.model.AchievementItem
import com.example.data.model.AnalyticsSummary
import com.example.data.model.AppLanguage
import com.example.data.model.AvatarOption
import com.example.data.model.ChallengeDifficulty
import com.example.data.model.ChallengeStatus
import com.example.data.model.DateHelper
import com.example.data.model.GoalCategory
import com.example.data.model.LevelSystem
import com.example.data.model.OnboardingAnswers
import com.example.data.model.PersonalizedPlan
import com.example.data.model.PesoFormatter
import com.example.data.model.SaveCelebrationResult
import com.example.data.model.SavingsChallenge
import com.example.data.model.SavingsGoal
import com.example.data.model.SavingsTransaction
import com.example.data.model.UserProfileState
import com.example.ui.i18n.stringsFor
import com.example.ui.theme.AppThemePreset
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlin.math.ceil
import kotlin.math.max

class IponRepository(
    private val dao: IponDao,
    private val prefs: UserPrefsDataStore
) {
    val userProfile: Flow<UserProfileState> = prefs.userProfile

    val goals: Flow<List<SavingsGoal>> = dao.observeGoals().map { list ->
        list.map { it.toDomain() }
    }

    val challenges: Flow<List<SavingsChallenge>> = dao.observeChallenges().map { list ->
        list.map { it.toDomain() }
    }

    val transactions: Flow<List<SavingsTransaction>> = dao.observeTransactions().map { list ->
        list.map { it.toDomain() }
    }

    val achievements: Flow<List<AchievementItem>> = dao.observeUnlockedAchievements().map { unlockedList ->
        val unlockedMap = unlockedList.associateBy { it.achievementId }
        AchievementCatalog.all.map { def ->
            val unlocked = unlockedMap[def.id]
            AchievementItem(
                definition = def,
                isUnlocked = unlocked != null,
                unlockedAt = unlocked?.unlockedAt
            )
        }
    }

    suspend fun ensureDefaultChallengesSeeded() {
        val existing = dao.getChallengesOnce()
        if (existing.isEmpty() || !prefs.isSeededChallenges()) {
            if (existing.isEmpty()) {
                dao.insertChallenges(defaultChallengeEntities())
            }
            prefs.markSeededChallenges()
        }
    }

    suspend fun markOnboardingSkippedOrCompleted() {
        ensureDefaultChallengesSeeded()
        prefs.updateProfile { it.copy(onboardingCompleted = true) }
    }

    fun buildPersonalizedPlan(answers: OnboardingAnswers): PersonalizedPlan {
        val category = when (answers.mainReason) {
            "New phone" -> GoalCategory.SMARTPHONE
            "Gaming setup" -> GoalCategory.GAMING_SETUP
            "Travel" -> GoalCategory.TRAVEL
            "Education" -> GoalCategory.EDUCATION
            "Emergency savings", "Personal goal", "Other" -> GoalCategory.PERSONAL
            else -> GoalCategory.PERSONAL
        }
        val safeTarget = max(100L, answers.targetAmount)
        val safeDaily = max(10L, answers.dailyComfortAmount)
        val targetDateKey = answers.customDateKey ?: DateHelper.addDays(DateHelper.todayKey(), answers.targetDays)
        val daysRemaining = max(7, DateHelper.daysBetween(DateHelper.todayKey(), targetDateKey))
        val challengeTitle = when {
            safeDaily <= 15L -> "Beginner Challenge"
            safeDaily <= 35L -> "₱20 Daily Challenge"
            safeDaily <= 75L -> "₱50 Daily Challenge"
            else -> "₱100 Daily Challenge"
        }
        val tip = when (answers.motivation) {
            "Unlocking achievements" -> "Log every save to unlock rare badges and climb the Ipon levels!"
            "Completing challenges" -> "Stay consistent with your 30-day challenge board to claim bonus XP."
            "Maintaining streaks" -> "Even ₱10 a day keeps your daily streak fire burning bright!"
            else -> "Watch your goal ring fill up step by step—small pesos build big dreams."
        }
        return PersonalizedPlan(
            goalName = if (answers.mainReason == "Other") "My Savings Goal" else answers.mainReason,
            goalCategory = category,
            targetAmount = safeTarget,
            recommendedDailyAmount = safeDaily,
            frequencyLabel = answers.frequency,
            estimatedDays = max(daysRemaining, ceil(safeTarget.toDouble() / safeDaily.toDouble()).toInt()),
            targetDateKey = targetDateKey,
            recommendedChallengeTitle = challengeTitle,
            motivationTip = tip
        )
    }

    suspend fun applyPersonalizedPlan(answers: OnboardingAnswers, plan: PersonalizedPlan) {
        ensureDefaultChallengesSeeded()
        val existingGoals = dao.getGoalsOnce()
        if (existingGoals.isEmpty()) {
            dao.insertGoal(
                SavingsGoalEntity(
                    name = plan.goalName,
                    categoryName = plan.goalCategory.name,
                    targetAmount = plan.targetAmount,
                    currentAmount = 0L,
                    targetDateKey = plan.targetDateKey,
                    isCompleted = false,
                    createdAt = System.currentTimeMillis()
                )
            )
        }
        val challenges = dao.getChallengesOnce()
        val matching = challenges.firstOrNull { it.title == plan.recommendedChallengeTitle }
            ?: challenges.firstOrNull()
        if (matching != null && challenges.none { it.statusName == ChallengeStatus.ACTIVE.name }) {
            dao.updateChallenge(matching.copy(statusName = ChallengeStatus.ACTIVE.name))
        }
        prefs.updateProfile {
            it.copy(
                onboardingCompleted = true,
                questionnaireCompleted = true,
                onboardingReason = answers.mainReason,
                onboardingDailyComfort = answers.dailyComfortAmount
            )
        }
    }

    suspend fun skipQuestionnaireWithDefaults() {
        val defaultAnswers = OnboardingAnswers()
        val plan = buildPersonalizedPlan(defaultAnswers)
        applyPersonalizedPlan(defaultAnswers, plan)
    }

    suspend fun recordDailySaving(
        amount: Long,
        goalId: Long?,
        challengeId: Long?,
        note: String,
        language: AppLanguage = AppLanguage.ENGLISH
    ): Result<SaveCelebrationResult> {
        val strings = stringsFor(language)
        if (amount <= 0L) {
            return Result.failure(IllegalArgumentException(strings.errAmountGreaterZero))
        }

        val today = DateHelper.todayKey()
        val yesterday = DateHelper.yesterdayKey()
        val profileBefore = prefs.getProfileOnce()
        val levelBefore = LevelSystem.calculate(profileBefore.totalXp)

        // 1. Update goal if selected (or default to first active goal)
        var targetGoal = if (goalId != null) dao.getGoalById(goalId) else null
        if (targetGoal == null) {
            targetGoal = dao.getGoalsOnce().firstOrNull { !it.isCompleted }
        }
        var newlyReachedGoal: SavingsGoal? = null
        if (targetGoal != null) {
            val updatedAmount = targetGoal.currentAmount + amount
            val completedNow = updatedAmount >= targetGoal.targetAmount
            val updatedEntity = targetGoal.copy(
                currentAmount = updatedAmount,
                isCompleted = targetGoal.isCompleted || completedNow
            )
            dao.updateGoal(updatedEntity)
            if (completedNow) {
                val notified = prefs.getNotifiedGoalIds()
                if (targetGoal.id !in notified) {
                    prefs.markGoalNotified(targetGoal.id)
                    newlyReachedGoal = updatedEntity.toDomain()
                }
            }
        }

        // 2. Update active challenge if applicable & not already completed today
        var challengeMarkedToday = false
        val targetChallenge = if (challengeId != null) {
            dao.getChallengeById(challengeId)
        } else {
            dao.getChallengesOnce().firstOrNull { it.statusName == ChallengeStatus.ACTIVE.name }
        }
        if (targetChallenge != null && targetChallenge.statusName == ChallengeStatus.ACTIVE.name) {
            if (targetChallenge.lastCompletedDateKey != today) {
                val completedSet = parseDaysCsv(targetChallenge.completedDaysCsv).toMutableSet()
                val nextDay = (1..targetChallenge.durationDays).firstOrNull { it !in completedSet }
                if (nextDay != null) {
                    completedSet.add(nextDay)
                    val isNowDone = completedSet.size >= targetChallenge.durationDays
                    dao.updateChallenge(
                        targetChallenge.copy(
                            completedDaysCsv = serializeDaysCsv(completedSet),
                            accumulatedAmount = targetChallenge.accumulatedAmount + amount,
                            lastCompletedDateKey = today,
                            statusName = if (isNowDone) ChallengeStatus.COMPLETED.name else ChallengeStatus.ACTIVE.name
                        )
                    )
                    challengeMarkedToday = true
                }
            } else {
                // Already ticked today's challenge box; still record extra accumulated amount without duplicating day completion
                dao.updateChallenge(
                    targetChallenge.copy(
                        accumulatedAmount = targetChallenge.accumulatedAmount + amount
                    )
                )
            }
        }

        // 3. Insert transaction record
        dao.insertTransaction(
            SavingsTransactionEntity(
                amount = amount,
                dateKey = today,
                timestamp = System.currentTimeMillis(),
                goalId = targetGoal?.id,
                goalName = targetGoal?.name,
                challengeId = targetChallenge?.id,
                note = note.ifBlank { strings.repoManualSavingsDefaultNote }
            )
        )

        // 4. Update streak (prevent duplicate daily streak rewards on same day)
        val isFirstSaveToday = profileBefore.lastSaveDateKey != today
        val newStreak = when {
            profileBefore.lastSaveDateKey == today -> max(1, profileBefore.currentStreak)
            profileBefore.lastSaveDateKey == yesterday -> profileBefore.currentStreak + 1
            else -> 1
        }
        val newLongestStreak = max(profileBefore.longestStreak, newStreak)

        // 5. Calculate XP earned
        val baseSaveXp = 20 + ((amount / 25L).toInt().coerceIn(5, 80))
        val streakBonusXp = if (isFirstSaveToday) 30 else 0
        val challengeStepXp = if (challengeMarkedToday) 25 else 0
        var totalXpEarned = baseSaveXp + streakBonusXp + challengeStepXp

        // 6. Check achievements & award achievement XP
        val allTransactions = dao.getTransactionsOnce()
        val totalSavings = allTransactions.sumOf { it.amount }
        val allGoals = dao.getGoalsOnce()
        val allChallenges = dao.getChallengesOnce()
        val unlockedIds = dao.getUnlockedAchievementsOnce().map { it.achievementId }.toMutableSet()

        val newlyUnlocked = mutableListOf<AchievementDefinition>()
        suspend fun tryUnlock(id: String) {
            if (id !in unlockedIds) {
                val def = AchievementCatalog.all.firstOrNull { it.id == id } ?: return
                dao.insertUnlockedAchievement(UnlockedAchievementEntity(id, System.currentTimeMillis()))
                unlockedIds.add(id)
                newlyUnlocked.add(def)
                totalXpEarned += def.xpReward
            }
        }

        if (allTransactions.isNotEmpty()) tryUnlock("first_save")
        if (newStreak >= 3) tryUnlock("streak_3")
        if (newStreak >= 7) tryUnlock("streak_7")
        if (newStreak >= 30) tryUnlock("streak_30")
        if (totalSavings >= 1000L) tryUnlock("first_1000")
        if (totalSavings >= 10000L) tryUnlock("savings_master")
        if (allGoals.any { it.isCompleted }) tryUnlock("goal_achiever")
        if (allChallenges.any { it.statusName == ChallengeStatus.COMPLETED.name }) tryUnlock("challenge_winner")

        val updatedXp = profileBefore.totalXp + totalXpEarned
        val levelAfter = LevelSystem.calculate(updatedXp)

        prefs.updateProfile {
            it.copy(
                totalXp = updatedXp,
                currentStreak = newStreak,
                longestStreak = newLongestStreak,
                lastSaveDateKey = today
            )
        }

        return Result.success(
            SaveCelebrationResult(
                amountSaved = amount,
                newTotalSavings = totalSavings,
                xpEarned = totalXpEarned,
                newStreak = newStreak,
                leveledUpTo = if (levelAfter.level > levelBefore.level) levelAfter else null,
                unlockedAchievements = newlyUnlocked,
                challengeDayMarked = challengeMarkedToday,
                goalName = targetGoal?.name,
                goalReached = newlyReachedGoal
            )
        )
    }

    suspend fun toggleChallengeDay(
        challengeId: Long,
        dayNumber: Int,
        language: AppLanguage = AppLanguage.ENGLISH
    ): Result<String> {
        val strings = stringsFor(language)
        val challenge = dao.getChallengeById(challengeId)
            ?: return Result.failure(IllegalArgumentException(strings.repoChallengeNotFound))
        if (challenge.statusName == ChallengeStatus.PAUSED.name) {
            return Result.failure(IllegalStateException(strings.repoResumeChallengeFirst))
        }
        val today = DateHelper.todayKey()
        val completed = parseDaysCsv(challenge.completedDaysCsv).toMutableSet()
        if (dayNumber in completed) {
            return Result.failure(IllegalStateException(strings.repoDayAlreadyDone(dayNumber)))
        }
        if (challenge.lastCompletedDateKey == today) {
            return Result.failure(IllegalStateException(strings.repoAlreadyCompletedToday))
        }
        completed.add(dayNumber)
        val isNowDone = completed.size >= challenge.durationDays
        val updatedStatus = when {
            isNowDone -> ChallengeStatus.COMPLETED.name
            else -> ChallengeStatus.ACTIVE.name
        }
        dao.updateChallenge(
            challenge.copy(
                statusName = updatedStatus,
                completedDaysCsv = serializeDaysCsv(completed),
                accumulatedAmount = challenge.accumulatedAmount + challenge.dailyTarget,
                lastCompletedDateKey = today
            )
        )

        // Also log manual savings entry for the daily challenge task so totals stay consistent
        dao.insertTransaction(
            SavingsTransactionEntity(
                amount = challenge.dailyTarget,
                dateKey = today,
                timestamp = System.currentTimeMillis(),
                goalId = null,
                goalName = challenge.title,
                challengeId = challenge.id,
                note = "${challenge.title} - Day $dayNumber"
            )
        )

        // Update streak & XP
        val profile = prefs.getProfileOnce()
        val yesterday = DateHelper.yesterdayKey()
        val isFirstToday = profile.lastSaveDateKey != today
        val newStreak = when {
            profile.lastSaveDateKey == today -> max(1, profile.currentStreak)
            profile.lastSaveDateKey == yesterday -> profile.currentStreak + 1
            else -> 1
        }
        var xpGain = 25 + if (isFirstToday) 30 else 0
        val unlockedIds = dao.getUnlockedAchievementsOnce().map { it.achievementId }.toMutableSet()
        val totalSaved = dao.getTransactionsOnce().sumOf { it.amount }
        suspend fun tryUnlock(id: String) {
            if (id !in unlockedIds) {
                val def = AchievementCatalog.all.firstOrNull { it.id == id } ?: return
                dao.insertUnlockedAchievement(UnlockedAchievementEntity(id, System.currentTimeMillis()))
                unlockedIds.add(id)
                xpGain += def.xpReward
            }
        }
        tryUnlock("first_save")
        if (newStreak >= 3) tryUnlock("streak_3")
        if (newStreak >= 7) tryUnlock("streak_7")
        if (newStreak >= 30) tryUnlock("streak_30")
        if (totalSaved >= 1000L) tryUnlock("first_1000")
        if (totalSaved >= 10000L) tryUnlock("savings_master")
        if (isNowDone) tryUnlock("challenge_winner")

        prefs.updateProfile {
            it.copy(
                totalXp = it.totalXp + xpGain,
                currentStreak = newStreak,
                longestStreak = max(it.longestStreak, newStreak),
                lastSaveDateKey = today
            )
        }

        return Result.success(strings.repoDayCompletedToast(dayNumber, PesoFormatter.format(challenge.dailyTarget), xpGain))
    }

    suspend fun startOrResumeChallenge(challengeId: Long) {
        val target = dao.getChallengeById(challengeId) ?: return
        if (target.statusName == ChallengeStatus.COMPLETED.name) return
        // Pause any other currently active challenge so user has a focused active challenge
        dao.getChallengesOnce().forEach { ch ->
            if (ch.id != challengeId && ch.statusName == ChallengeStatus.ACTIVE.name) {
                dao.updateChallenge(ch.copy(statusName = ChallengeStatus.PAUSED.name))
            }
        }
        dao.updateChallenge(target.copy(statusName = ChallengeStatus.ACTIVE.name))
    }

    suspend fun pauseChallenge(challengeId: Long) {
        val target = dao.getChallengeById(challengeId) ?: return
        if (target.statusName == ChallengeStatus.ACTIVE.name) {
            dao.updateChallenge(target.copy(statusName = ChallengeStatus.PAUSED.name))
        }
    }

    suspend fun claimChallengeReward(
        challengeId: Long,
        language: AppLanguage = AppLanguage.ENGLISH
    ): Result<Int> {
        val strings = stringsFor(language)
        val challenge = dao.getChallengeById(challengeId)
            ?: return Result.failure(IllegalArgumentException(strings.repoChallengeNotFound))
        val completedCount = parseDaysCsv(challenge.completedDaysCsv).size
        if (completedCount < challenge.durationDays) {
            return Result.failure(IllegalStateException(strings.repoCompleteAllDaysFirst(challenge.durationDays)))
        }
        if (challenge.rewardClaimed) {
            return Result.failure(IllegalStateException(strings.repoRewardAlreadyClaimed))
        }
        dao.updateChallenge(
            challenge.copy(
                statusName = ChallengeStatus.COMPLETED.name,
                rewardClaimed = true
            )
        )
        val unlockedIds = dao.getUnlockedAchievementsOnce().map { it.achievementId }.toSet()
        var bonusXp = challenge.rewardXp
        if ("challenge_winner" !in unlockedIds) {
            val def = AchievementCatalog.all.first { it.id == "challenge_winner" }
            dao.insertUnlockedAchievement(UnlockedAchievementEntity("challenge_winner", System.currentTimeMillis()))
            bonusXp += def.xpReward
        }
        prefs.updateProfile { it.copy(totalXp = it.totalXp + bonusXp) }
        return Result.success(bonusXp)
    }

    suspend fun createCustomChallenge(title: String, durationDays: Int, dailyTarget: Long) {
        val cleanTitle = title.trim().ifEmpty { "Custom Savings Challenge" }
        val safeDays = durationDays.coerceIn(7, 90)
        val safeDaily = max(10L, dailyTarget)
        val entity = SavingsChallengeEntity(
            title = cleanTitle,
            durationDays = safeDays,
            dailyTarget = safeDaily,
            totalTarget = safeDaily * safeDays,
            difficultyName = ChallengeDifficulty.CUSTOM.name,
            rewardXp = (safeDays * 12).coerceAtLeast(150),
            rewardBadgeTitle = "Custom Finisher",
            statusName = ChallengeStatus.ACTIVE.name,
            completedDaysCsv = "",
            accumulatedAmount = 0L,
            lastCompletedDateKey = null,
            rewardClaimed = false,
            isCustom = true
        )
        // Pause active challenge so new custom challenge becomes active
        dao.getChallengesOnce().forEach { ch ->
            if (ch.statusName == ChallengeStatus.ACTIVE.name) {
                dao.updateChallenge(ch.copy(statusName = ChallengeStatus.PAUSED.name))
            }
        }
        dao.insertChallenge(entity)
    }

    suspend fun saveGoal(
        id: Long?,
        name: String,
        category: GoalCategory,
        targetAmount: Long,
        targetDateKey: String
    ): SavingsGoal? {
        val safeName = name.trim().ifEmpty { category.label }
        val safeTarget = max(100L, targetAmount)
        if (id == null || id == 0L) {
            dao.insertGoal(
                SavingsGoalEntity(
                    name = safeName,
                    categoryName = category.name,
                    targetAmount = safeTarget,
                    currentAmount = 0L,
                    targetDateKey = targetDateKey,
                    isCompleted = false,
                    createdAt = System.currentTimeMillis()
                )
            )
            return null
        } else {
            val existing = dao.getGoalById(id) ?: return null
            val isNowReached = existing.currentAmount >= safeTarget
            val updated = existing.copy(
                name = safeName,
                categoryName = category.name,
                targetAmount = safeTarget,
                targetDateKey = targetDateKey,
                isCompleted = isNowReached
            )
            dao.updateGoal(updated)
            if (isNowReached) {
                val notified = prefs.getNotifiedGoalIds()
                if (updated.id !in notified) {
                    prefs.markGoalNotified(updated.id)
                    return updated.toDomain()
                }
            }
            return null
        }
    }

    suspend fun markGoalCompleted(goalId: Long): SavingsGoal? {
        val goal = dao.getGoalById(goalId) ?: return null
        val updated = goal.copy(isCompleted = true)
        dao.updateGoal(updated)
        val unlockedIds = dao.getUnlockedAchievementsOnce().map { it.achievementId }.toSet()
        if ("goal_achiever" !in unlockedIds) {
            val def = AchievementCatalog.all.first { it.id == "goal_achiever" }
            dao.insertUnlockedAchievement(UnlockedAchievementEntity("goal_achiever", System.currentTimeMillis()))
            prefs.updateProfile { it.copy(totalXp = it.totalXp + def.xpReward) }
        }
        val notified = prefs.getNotifiedGoalIds()
        if (updated.id !in notified) {
            prefs.markGoalNotified(updated.id)
            return updated.toDomain()
        }
        return null
    }

    suspend fun deleteGoal(goalId: Long) {
        dao.deleteGoalById(goalId)
    }

    suspend fun deleteTransaction(txId: Long) {
        dao.deleteTransactionById(txId)
    }

    suspend fun updateUsername(name: String) {
        val clean = name.trim().ifEmpty { "IponSaver" }
        prefs.updateProfile { it.copy(username = clean) }
    }

    suspend fun updateAvatar(avatar: AvatarOption) {
        prefs.updateProfile { it.copy(avatarOption = avatar) }
    }

    suspend fun updateTheme(preset: AppThemePreset) {
        prefs.updateProfile { it.copy(themePreset = preset) }
    }

    suspend fun updateLanguage(language: AppLanguage) {
        prefs.updateProfile { it.copy(language = language) }
    }

    suspend fun updateSettings(
        notificationsEnabled: Boolean? = null,
        dailyReminderEnabled: Boolean? = null,
        dailyReminderTime: String? = null,
        soundEffectsEnabled: Boolean? = null,
        vibrationEnabled: Boolean? = null
    ) {
        prefs.updateProfile {
            it.copy(
                notificationsEnabled = notificationsEnabled ?: it.notificationsEnabled,
                dailyReminderEnabled = dailyReminderEnabled ?: it.dailyReminderEnabled,
                dailyReminderTime = dailyReminderTime ?: it.dailyReminderTime,
                soundEffectsEnabled = soundEffectsEnabled ?: it.soundEffectsEnabled,
                vibrationEnabled = vibrationEnabled ?: it.vibrationEnabled
            )
        }
    }

    suspend fun resetAllData() {
        dao.clearAllTransactions()
        dao.clearAllGoals()
        dao.clearAllChallenges()
        dao.clearAllAchievements()
        prefs.clearAll()
        ensureDefaultChallengesSeeded()
    }

    fun computeAnalytics(
        profile: UserProfileState,
        transactions: List<SavingsTransaction>,
        goals: List<SavingsGoal>,
        challenges: List<SavingsChallenge>
    ): AnalyticsSummary {
        val today = DateHelper.todayKey()
        val last7Keys = (6 downTo 0).map { DateHelper.daysAgoKey(it) }
        val last7Set = last7Keys.toSet()

        val totalSaved = transactions.sumOf { it.amount }
        val weeklySaved = transactions.filter { it.dateKey in last7Set }.sumOf { it.amount }
        val monthlySaved = transactions.filter { DateHelper.isSameMonth(it.dateKey, today) }.sumOf { it.amount }

        val dailyTotalsMap = transactions.groupBy { it.dateKey }
            .mapValues { (_, list) -> list.sumOf { it.amount } }
        val last7Series = last7Keys.map { key ->
            DateHelper.formatShortDayLabel(key) to (dailyTotalsMap[key] ?: 0L)
        }

        val strings = stringsFor(profile.language)
        val weeklySeries = (3 downTo 0).map { weekIdx ->
            val startDaysAgo = weekIdx * 7 + 6
            val endDaysAgo = weekIdx * 7
            val weekKeys = (endDaysAgo..startDaysAgo).map { DateHelper.daysAgoKey(it) }.toSet()
            val sum = transactions.filter { it.dateKey in weekKeys }.sumOf { it.amount }
            val label = if (weekIdx == 0) strings.thisWeekShort else strings.weeksAgoShort(weekIdx)
            label to sum
        }

        return AnalyticsSummary(
            totalSaved = totalSaved,
            weeklySaved = weeklySaved,
            monthlySaved = monthlySaved,
            completedChallengesCount = challenges.count { it.status == ChallengeStatus.COMPLETED },
            completedGoalsCount = goals.count { it.isCompleted },
            activeGoalsCount = goals.count { !it.isCompleted },
            currentStreak = profile.currentStreak,
            longestStreak = profile.longestStreak,
            last7DaysSeries = last7Series,
            weeklySeries = weeklySeries
        )
    }

    private fun defaultChallengeEntities(): List<SavingsChallengeEntity> = listOf(
        SavingsChallengeEntity(
            title = "Beginner Challenge",
            durationDays = 30,
            dailyTarget = 10L,
            totalTarget = 300L,
            difficultyName = ChallengeDifficulty.EASY.name,
            rewardXp = 200,
            rewardBadgeTitle = "Starter Saver",
            statusName = ChallengeStatus.NOT_STARTED.name,
            completedDaysCsv = "",
            accumulatedAmount = 0L,
            lastCompletedDateKey = null,
            rewardClaimed = false,
            isCustom = false
        ),
        SavingsChallengeEntity(
            title = "₱20 Daily Challenge",
            durationDays = 30,
            dailyTarget = 20L,
            totalTarget = 600L,
            difficultyName = ChallengeDifficulty.NORMAL.name,
            rewardXp = 300,
            rewardBadgeTitle = "Coin Builder",
            statusName = ChallengeStatus.NOT_STARTED.name,
            completedDaysCsv = "",
            accumulatedAmount = 0L,
            lastCompletedDateKey = null,
            rewardClaimed = false,
            isCustom = false
        ),
        SavingsChallengeEntity(
            title = "₱50 Daily Challenge",
            durationDays = 30,
            dailyTarget = 50L,
            totalTarget = 1500L,
            difficultyName = ChallengeDifficulty.MEDIUM.name,
            rewardXp = 450,
            rewardBadgeTitle = "Piggy Pro",
            statusName = ChallengeStatus.NOT_STARTED.name,
            completedDaysCsv = "",
            accumulatedAmount = 0L,
            lastCompletedDateKey = null,
            rewardClaimed = false,
            isCustom = false
        ),
        SavingsChallengeEntity(
            title = "₱100 Daily Challenge",
            durationDays = 30,
            dailyTarget = 100L,
            totalTarget = 3000L,
            difficultyName = ChallengeDifficulty.HARD.name,
            rewardXp = 650,
            rewardBadgeTitle = "Ipon Legend",
            statusName = ChallengeStatus.NOT_STARTED.name,
            completedDaysCsv = "",
            accumulatedAmount = 0L,
            lastCompletedDateKey = null,
            rewardClaimed = false,
            isCustom = false
        )
    )

    private fun parseDaysCsv(csv: String): Set<Int> {
        if (csv.isBlank()) return emptySet()
        return csv.split(",").mapNotNull { it.trim().toIntOrNull() }.toSet()
    }

    private fun serializeDaysCsv(days: Set<Int>): String = days.sorted().joinToString(",")

    private fun SavingsGoalEntity.toDomain() = SavingsGoal(
        id = id,
        name = name,
        category = GoalCategory.entries.firstOrNull { it.name == categoryName } ?: GoalCategory.PERSONAL,
        targetAmount = targetAmount,
        currentAmount = currentAmount,
        targetDateKey = targetDateKey,
        isCompleted = isCompleted,
        createdAt = createdAt
    )

    private fun SavingsChallengeEntity.toDomain() = SavingsChallenge(
        id = id,
        title = title,
        durationDays = durationDays,
        dailyTarget = dailyTarget,
        totalTarget = totalTarget,
        difficulty = ChallengeDifficulty.entries.firstOrNull { it.name == difficultyName } ?: ChallengeDifficulty.NORMAL,
        rewardXp = rewardXp,
        rewardBadgeTitle = rewardBadgeTitle,
        status = ChallengeStatus.entries.firstOrNull { it.name == statusName } ?: ChallengeStatus.NOT_STARTED,
        completedDays = parseDaysCsv(completedDaysCsv),
        accumulatedAmount = accumulatedAmount,
        lastCompletedDateKey = lastCompletedDateKey,
        rewardClaimed = rewardClaimed,
        isCustom = isCustom
    )

    private fun SavingsTransactionEntity.toDomain() = SavingsTransaction(
        id = id,
        amount = amount,
        dateKey = dateKey,
        timestamp = timestamp,
        goalId = goalId,
        goalName = goalName,
        challengeId = challengeId,
        note = note
    )
}
