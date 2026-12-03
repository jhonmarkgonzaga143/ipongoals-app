package com.example.ui.viewmodel

import android.app.Application
import android.media.AudioManager
import android.media.ToneGenerator
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.IponDatabase
import com.example.data.local.UserPrefsDataStore
import com.example.data.model.AchievementItem
import com.example.data.model.AnalyticsSummary
import com.example.data.model.AppLanguage
import com.example.data.model.AppNotificationItem
import com.example.data.model.AvatarOption
import com.example.data.model.ChallengeStatus
import com.example.data.model.GoalCategory
import com.example.data.model.OnboardingAnswers
import com.example.data.model.PersonalizedPlan
import com.example.data.model.PesoFormatter
import com.example.data.model.SaveCelebrationResult
import com.example.data.model.SavingsChallenge
import com.example.data.model.SavingsGoal
import com.example.data.model.SavingsTransaction
import com.example.data.model.UserProfileState
import com.example.data.repository.IponRepository
import com.example.notifications.GoalNotificationHelper
import com.example.ui.i18n.stringsFor
import com.example.ui.theme.AppThemePreset
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class IponUiState(
    val isReady: Boolean = false,
    val profile: UserProfileState = UserProfileState(),
    val goals: List<SavingsGoal> = emptyList(),
    val challenges: List<SavingsChallenge> = emptyList(),
    val transactions: List<SavingsTransaction> = emptyList(),
    val achievements: List<AchievementItem> = emptyList(),
    val analytics: AnalyticsSummary = AnalyticsSummary(0L, 0L, 0L, 0, 0, 0, 0, 0, emptyList(), emptyList()),
    val notifications: List<AppNotificationItem> = emptyList(),
    val questionnaireAnswers: OnboardingAnswers = OnboardingAnswers(),
    val generatedPlan: PersonalizedPlan? = null,
    val lastCelebration: SaveCelebrationResult? = null,
    val dismissedGoalBannerIds: Set<Long> = emptySet()
) {
    val activeChallenge: SavingsChallenge?
        get() = challenges.firstOrNull { it.status == ChallengeStatus.ACTIVE }
            ?: challenges.firstOrNull { it.status == ChallengeStatus.PAUSED }
            ?: challenges.firstOrNull()

    val reachedBannerGoal: SavingsGoal?
        get() = goals.firstOrNull { it.isCompleted && it.id !in dismissedGoalBannerIds }

    val totalGoalTarget: Long
        get() {
            val activeSum = goals.filter { !it.isCompleted }.sumOf { it.targetAmount }
            return if (activeSum > 0L) activeSum else goals.sumOf { it.targetAmount }
        }

    val overallSavingsProgress: Float
        get() {
            val target = totalGoalTarget
            if (target <= 0L) return 0f
            return (analytics.totalSaved.toFloat() / target.toFloat()).coerceIn(0f, 1f)
        }

    val overallSavingsPercentage: Int
        get() = (overallSavingsProgress * 100f).toInt().coerceIn(0, 100)

    val unreadNotificationCount: Int
        get() = notifications.count { !it.isRead }
}

class IponViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: IponRepository by lazy {
        val db = IponDatabase.getInstance(application)
        val prefs = UserPrefsDataStore(application)
        IponRepository(db.iponDao(), prefs)
    }

    private val _questionnaireAnswers = MutableStateFlow(OnboardingAnswers())
    private val _generatedPlan = MutableStateFlow<PersonalizedPlan?>(null)
    private val _lastCelebration = MutableStateFlow<SaveCelebrationResult?>(null)
    private val _readNotificationIds = MutableStateFlow<Set<String>>(emptySet())
    private val _dismissedGoalBannerIds = MutableStateFlow<Set<Long>>(emptySet())
    private val _isReady = MutableStateFlow(false)

    private val _toastMessage = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val toastMessage = _toastMessage.asSharedFlow()

    init {
        viewModelScope.launch {
            repository.ensureDefaultChallengesSeeded()
            _isReady.value = true
        }
    }

    private val coreDataFlow = combine(
        repository.userProfile,
        repository.goals,
        repository.challenges,
        repository.transactions,
        repository.achievements
    ) { profile, goals, challenges, transactions, achievements ->
        CoreBundle(profile, goals, challenges, transactions, achievements)
    }

    private val transientFlow = combine(
        _isReady,
        _questionnaireAnswers,
        _generatedPlan,
        _lastCelebration,
        _readNotificationIds,
        _dismissedGoalBannerIds
    ) { array ->
        TransientBundle(
            ready = array[0] as Boolean,
            answers = array[1] as OnboardingAnswers,
            plan = array[2] as PersonalizedPlan?,
            celebration = array[3] as SaveCelebrationResult?,
            readIds = @Suppress("UNCHECKED_CAST") (array[4] as Set<String>),
            dismissedGoalIds = @Suppress("UNCHECKED_CAST") (array[5] as Set<Long>)
        )
    }

    val uiState: StateFlow<IponUiState> = combine(coreDataFlow, transientFlow) { core, trans ->
        val analytics = repository.computeAnalytics(core.profile, core.transactions, core.goals, core.challenges)
        val notifications = buildNotifications(core, analytics, trans.readIds)
        IponUiState(
            isReady = trans.ready,
            profile = core.profile,
            goals = core.goals,
            challenges = core.challenges,
            transactions = core.transactions,
            achievements = core.achievements,
            analytics = analytics,
            notifications = notifications,
            questionnaireAnswers = trans.answers,
            generatedPlan = trans.plan,
            lastCelebration = trans.celebration,
            dismissedGoalBannerIds = trans.dismissedGoalIds
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = IponUiState()
    )

    private fun buildNotifications(
        core: CoreBundle,
        analytics: AnalyticsSummary,
        readIds: Set<String>
    ): List<AppNotificationItem> {
        val strings = stringsFor(core.profile.language)
        val list = mutableListOf<AppNotificationItem>()
        if (!core.profile.savedToday) {
            list.add(
                AppNotificationItem(
                    id = "daily_reminder",
                    title = strings.inAppReminderTitle,
                    message = strings.inAppReminderMessage(core.profile.currentStreak),
                    isRead = "daily_reminder" in readIds
                )
            )
        }
        val activeChallenge = core.challenges.firstOrNull { it.status == ChallengeStatus.ACTIVE }
        if (activeChallenge != null && !activeChallenge.completedToday) {
            list.add(
                AppNotificationItem(
                    id = "challenge_${activeChallenge.id}",
                    title = strings.challengeTitle(activeChallenge.title),
                    message = strings.inAppChallengeMessage(
                        PesoFormatter.format(activeChallenge.dailyTarget),
                        activeChallenge.daysCompletedCount,
                        activeChallenge.durationDays
                    ),
                    isRead = "challenge_${activeChallenge.id}" in readIds
                )
            )
        }
        if (analytics.totalSaved >= 1000L) {
            list.add(
                AppNotificationItem(
                    id = "milestone_1k",
                    title = strings.inAppMilestoneTitle,
                    message = strings.inAppMilestoneMessage(PesoFormatter.format(analytics.totalSaved)),
                    isRead = "milestone_1k" in readIds
                )
            )
        }
        if (list.isEmpty()) {
            list.add(
                AppNotificationItem(
                    id = "welcome",
                    title = strings.inAppWelcomeTitle,
                    message = strings.inAppWelcomeMessage,
                    isRead = "welcome" in readIds
                )
            )
        }
        return list
    }

    fun markAllNotificationsRead() {
        val ids = uiState.value.notifications.map { it.id }.toSet()
        _readNotificationIds.update { it + ids }
    }

    fun completeOnboardingPages() {
        viewModelScope.launch {
            repository.markOnboardingSkippedOrCompleted()
        }
    }

    fun updateQuestionnaireAnswers(transform: (OnboardingAnswers) -> OnboardingAnswers) {
        _questionnaireAnswers.update(transform)
    }

    fun generatePlanPreview() {
        val plan = repository.buildPersonalizedPlan(_questionnaireAnswers.value)
        _generatedPlan.value = plan
    }

    fun confirmPersonalizedPlan(onDone: () -> Unit) {
        viewModelScope.launch {
            val answers = _questionnaireAnswers.value
            val plan = _generatedPlan.value ?: repository.buildPersonalizedPlan(answers)
            repository.applyPersonalizedPlan(answers, plan)
            playSuccessTone()
            onDone()
        }
    }

    fun skipQuestionnaire(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.skipQuestionnaireWithDefaults()
            onDone()
        }
    }

    fun dismissGoalBanner(goalId: Long) {
        _dismissedGoalBannerIds.update { it + goalId }
    }

    fun recordDailySaving(
        amount: Long,
        goalId: Long?,
        challengeId: Long?,
        note: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            val lang = uiState.value.profile.language
            val strings = stringsFor(lang)
            val result = repository.recordDailySaving(amount, goalId, challengeId, note, lang)
            result.onSuccess { celebration ->
                _lastCelebration.value = celebration
                playSuccessTone()
                celebration.goalReached?.let { reached ->
                    notifyGoalReachedIfAllowed(reached)
                }
                onSuccess()
            }.onFailure { err ->
                _toastMessage.tryEmit(err.message ?: strings.toastUnableToLogSavings)
            }
        }
    }

    fun clearCelebration() {
        _lastCelebration.value = null
    }

    fun toggleChallengeDay(challengeId: Long, dayNumber: Int) {
        viewModelScope.launch {
            val lang = uiState.value.profile.language
            val strings = stringsFor(lang)
            repository.toggleChallengeDay(challengeId, dayNumber, lang)
                .onSuccess { msg ->
                    playSuccessTone()
                    _toastMessage.tryEmit(msg)
                }
                .onFailure { err ->
                    _toastMessage.tryEmit(err.message ?: strings.toastActionUnavailable)
                }
        }
    }

    fun startOrResumeChallenge(challengeId: Long) {
        viewModelScope.launch {
            val strings = stringsFor(uiState.value.profile.language)
            repository.startOrResumeChallenge(challengeId)
            playClickTone()
            _toastMessage.tryEmit(strings.toastChallengeActive)
        }
    }

    fun pauseChallenge(challengeId: Long) {
        viewModelScope.launch {
            val strings = stringsFor(uiState.value.profile.language)
            repository.pauseChallenge(challengeId)
            _toastMessage.tryEmit(strings.toastChallengePaused)
        }
    }

    fun claimChallengeReward(challengeId: Long) {
        viewModelScope.launch {
            val lang = uiState.value.profile.language
            val strings = stringsFor(lang)
            repository.claimChallengeReward(challengeId, lang)
                .onSuccess { xp ->
                    playSuccessTone()
                    _toastMessage.tryEmit(strings.toastRewardClaimed(xp))
                }
                .onFailure { err ->
                    _toastMessage.tryEmit(err.message ?: strings.toastCannotClaimYet)
                }
        }
    }

    fun createCustomChallenge(title: String, durationDays: Int, dailyTarget: Long) {
        viewModelScope.launch {
            val strings = stringsFor(uiState.value.profile.language)
            repository.createCustomChallenge(title, durationDays, dailyTarget)
            playSuccessTone()
            _toastMessage.tryEmit(strings.toastCustomChallengeStarted)
        }
    }

    fun saveGoal(
        id: Long?,
        name: String,
        category: GoalCategory,
        targetAmount: Long,
        targetDateKey: String
    ) {
        viewModelScope.launch {
            val strings = stringsFor(uiState.value.profile.language)
            val reached = repository.saveGoal(id, name, category, targetAmount, targetDateKey)
            playClickTone()
            _toastMessage.tryEmit(if (id == null || id == 0L) strings.toastGoalCreated else strings.toastGoalUpdated)
            if (reached != null) {
                notifyGoalReachedIfAllowed(reached)
            }
        }
    }

    fun markGoalCompleted(goalId: Long) {
        viewModelScope.launch {
            val strings = stringsFor(uiState.value.profile.language)
            val reached = repository.markGoalCompleted(goalId)
            playSuccessTone()
            _toastMessage.tryEmit(strings.toastGoalCompleted)
            if (reached != null) {
                notifyGoalReachedIfAllowed(reached)
            }
        }
    }

    fun deleteGoal(goalId: Long) {
        viewModelScope.launch {
            val strings = stringsFor(uiState.value.profile.language)
            repository.deleteGoal(goalId)
            _toastMessage.tryEmit(strings.toastGoalDeleted)
        }
    }

    fun deleteTransaction(txId: Long) {
        viewModelScope.launch {
            val strings = stringsFor(uiState.value.profile.language)
            repository.deleteTransaction(txId)
            _toastMessage.tryEmit(strings.toastEntryRemoved)
        }
    }

    fun updateUsername(name: String) {
        viewModelScope.launch {
            val strings = stringsFor(uiState.value.profile.language)
            repository.updateUsername(name)
            _toastMessage.tryEmit(strings.toastProfileUpdated)
        }
    }

    fun updateAvatar(avatar: AvatarOption) {
        viewModelScope.launch {
            repository.updateAvatar(avatar)
            playClickTone()
        }
    }

    fun updateTheme(preset: AppThemePreset) {
        viewModelScope.launch {
            repository.updateTheme(preset)
            playClickTone()
        }
    }

    fun updateLanguage(language: AppLanguage) {
        viewModelScope.launch {
            repository.updateLanguage(language)
            playClickTone()
            val strings = stringsFor(language)
            _toastMessage.tryEmit(strings.toastLanguageChanged(language.nativeName))
        }
    }

    fun updateSettings(
        notificationsEnabled: Boolean? = null,
        dailyReminderEnabled: Boolean? = null,
        dailyReminderTime: String? = null,
        soundEffectsEnabled: Boolean? = null,
        vibrationEnabled: Boolean? = null
    ) {
        viewModelScope.launch {
            repository.updateSettings(
                notificationsEnabled = notificationsEnabled,
                dailyReminderEnabled = dailyReminderEnabled,
                dailyReminderTime = dailyReminderTime,
                soundEffectsEnabled = soundEffectsEnabled,
                vibrationEnabled = vibrationEnabled
            )
        }
    }

    fun resetAllData(onResetComplete: () -> Unit) {
        viewModelScope.launch {
            repository.resetAllData()
            _questionnaireAnswers.value = OnboardingAnswers()
            _generatedPlan.value = null
            _lastCelebration.value = null
            _dismissedGoalBannerIds.value = emptySet()
            onResetComplete()
        }
    }

    private fun notifyGoalReachedIfAllowed(goal: SavingsGoal) {
        val profile = uiState.value.profile
        if (!profile.notificationsEnabled) return
        GoalNotificationHelper.showGoalReachedNotification(
            context = getApplication(),
            goal = goal,
            soundEnabled = profile.soundEffectsEnabled,
            vibrationEnabled = profile.vibrationEnabled,
            language = profile.language
        )
    }

    private fun playSuccessTone() {
        if (!uiState.value.profile.soundEffectsEnabled) return
        try {
            val tg = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 60)
            tg.startTone(ToneGenerator.TONE_PROP_ACK, 140)
        } catch (_: Exception) {
        }
    }

    private fun playClickTone() {
        if (!uiState.value.profile.soundEffectsEnabled) return
        try {
            val tg = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 40)
            tg.startTone(ToneGenerator.TONE_PROP_BEEP, 70)
        } catch (_: Exception) {
        }
    }

    private data class CoreBundle(
        val profile: UserProfileState,
        val goals: List<SavingsGoal>,
        val challenges: List<SavingsChallenge>,
        val transactions: List<SavingsTransaction>,
        val achievements: List<AchievementItem>
    )

    private data class TransientBundle(
        val ready: Boolean,
        val answers: OnboardingAnswers,
        val plan: PersonalizedPlan?,
        val celebration: SaveCelebrationResult?,
        val readIds: Set<String>,
        val dismissedGoalIds: Set<Long>
    )
}
