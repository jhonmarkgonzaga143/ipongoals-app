package com.example.data.model

import com.example.ui.theme.AppThemePreset
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.math.max

object PesoFormatter {
    private val numberFormat = NumberFormat.getNumberInstance(Locale.US).apply {
        maximumFractionDigits = 0
    }

    fun format(amount: Long): String {
        val safe = max(0L, amount)
        return "₱${numberFormat.format(safe)}"
    }

    fun formatSpaced(amount: Long): String {
        val safe = max(0L, amount)
        return "₱ ${numberFormat.format(safe)}"
    }

    fun formatNumber(amount: Long): String = numberFormat.format(max(0L, amount))
}

object DateHelper {
    private const val PATTERN = "yyyy-MM-dd"

    fun todayKey(): String = formatCalendar(Calendar.getInstance())

    fun yesterdayKey(): String = daysAgoKey(1)

    fun daysAgoKey(daysAgo: Int): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -daysAgo)
        return formatCalendar(cal)
    }

    fun addDays(dateKey: String, days: Int): String {
        val cal = parseCalendar(dateKey) ?: Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, days)
        return formatCalendar(cal)
    }

    fun daysBetween(startKey: String, endKey: String): Int {
        val start = parseCalendar(startKey) ?: return 0
        val end = parseCalendar(endKey) ?: return 0
        val diffMs = end.timeInMillis - start.timeInMillis
        return (diffMs / (1000L * 60L * 60L * 24L)).toInt()
    }

    fun formatDisplayDate(dateKey: String): String {
        val cal = parseCalendar(dateKey) ?: return dateKey
        val fmt = SimpleDateFormat("MMM d, yyyy", Locale.US)
        return fmt.format(cal.time)
    }

    fun formatShortDayLabel(dateKey: String): String {
        val cal = parseCalendar(dateKey) ?: return ""
        val fmt = SimpleDateFormat("EEE", Locale.US)
        return fmt.format(cal.time)
    }

    fun isSameMonth(dateKey: String, referenceKey: String = todayKey()): Boolean {
        return dateKey.length >= 7 && referenceKey.length >= 7 &&
            dateKey.substring(0, 7) == referenceKey.substring(0, 7)
    }

    private fun formatCalendar(cal: Calendar): String {
        val fmt = SimpleDateFormat(PATTERN, Locale.US)
        return fmt.format(cal.time)
    }

    private fun parseCalendar(dateKey: String): Calendar? {
        return try {
            val fmt = SimpleDateFormat(PATTERN, Locale.US).apply { isLenient = false }
            val date = fmt.parse(dateKey) ?: return null
            Calendar.getInstance().apply {
                time = date
                set(Calendar.HOUR_OF_DAY, 12)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
        } catch (_: Exception) {
            null
        }
    }
}

enum class GoalCategory(val label: String) {
    SMARTPHONE("New Phone"),
    GAMING_SETUP("Gaming Setup"),
    TRAVEL("Travel"),
    EDUCATION("Education"),
    BICYCLE("Bicycle"),
    PERSONAL("Personal Savings")
}

enum class ChallengeDifficulty(val label: String) {
    EASY("Easy"),
    NORMAL("Normal"),
    MEDIUM("Medium"),
    HARD("Hard"),
    CUSTOM("Custom")
}

enum class ChallengeStatus {
    NOT_STARTED,
    ACTIVE,
    PAUSED,
    COMPLETED
}

enum class AppLanguage(val code: String, val nativeName: String) {
    ENGLISH("en", "English"),
    FILIPINO("fil", "Filipino")
}

enum class AvatarOption(val id: String, val label: String) {
    CROWN_SAVER("crown_saver", "Ipon Champ"),
    PIGGY_HERO("piggy_hero", "Piggy Pal"),
    COIN_WIZARD("coin_wizard", "Peso Wizard"),
    STAR_CHASER("star_chaser", "Goal Star")
}

data class PlayerLevelInfo(
    val level: Int,
    val title: String,
    val totalXp: Int,
    val xpIntoLevel: Int,
    val xpForNextLevel: Int
) {
    val progress: Float
        get() = if (xpForNextLevel <= 0) 1f else (xpIntoLevel.toFloat() / xpForNextLevel.toFloat()).coerceIn(0f, 1f)
}

object LevelSystem {
    private val thresholds = listOf(
        0,     // Lv 1
        200,   // Lv 2
        500,   // Lv 3
        900,   // Lv 4
        1400,  // Lv 5
        2000,  // Lv 6
        2700,  // Lv 7
        3500,  // Lv 8
        4400,  // Lv 9
        5400   // Lv 10
    )

    private val titles = listOf(
        "Beginner Saver",
        "Money Learner",
        "Saving Explorer",
        "Goal Chaser",
        "Savings Champion",
        "Ipon Master",
        "Peso Legend",
        "Wealth Guardian",
        "Gold Strategist",
        "Vault Sovereign"
    )

    fun calculate(totalXp: Int): PlayerLevelInfo {
        val safeXp = max(0, totalXp)
        var level = 1
        var currentStart = 0
        var nextThreshold = thresholds[1]

        for (i in 1 until thresholds.size) {
            if (safeXp >= thresholds[i]) {
                level = i + 1
                currentStart = thresholds[i]
                nextThreshold = if (i + 1 < thresholds.size) thresholds[i + 1] else thresholds.last() + 1000
            } else {
                nextThreshold = thresholds[i]
                break
            }
        }

        while (level >= thresholds.size && safeXp >= nextThreshold) {
            level++
            currentStart = nextThreshold
            nextThreshold += 1000
        }

        val title = if (level - 1 < titles.size) titles[level - 1] else "Grand Ipon Legend"
        return PlayerLevelInfo(
            level = level,
            title = title,
            totalXp = safeXp,
            xpIntoLevel = safeXp - currentStart,
            xpForNextLevel = max(1, nextThreshold - currentStart)
        )
    }

    fun getLevelLadder(): List<Pair<Int, String>> {
        return titles.mapIndexed { index, name -> (index + 1) to name }
    }
}

data class AchievementDefinition(
    val id: String,
    val title: String,
    val description: String,
    val xpReward: Int,
    val badgeKey: String
)

object AchievementCatalog {
    val all = listOf(
        AchievementDefinition("first_save", "First Save", "Log your very first manual savings entry.", 50, "coin"),
        AchievementDefinition("streak_3", "3-Day Streak", "Save consistently for 3 days in a row.", 100, "flame"),
        AchievementDefinition("streak_7", "7-Day Streak", "Keep your daily streak alive for 7 days.", 200, "fire"),
        AchievementDefinition("streak_30", "30-Day Champion", "Achieve an incredible 30-day streak!", 500, "crown"),
        AchievementDefinition("first_1000", "First ₱1,000", "Reach ₱1,000 in total accumulated savings.", 150, "wallet"),
        AchievementDefinition("savings_master", "Savings Master", "Build your total savings up to ₱10,000.", 400, "trophy"),
        AchievementDefinition("goal_achiever", "Goal Achiever", "Complete your first personal savings goal.", 250, "target"),
        AchievementDefinition("challenge_winner", "Challenge Winner", "Finish any 30-day savings challenge.", 350, "medal")
    )
}

data class OnboardingAnswers(
    val mainReason: String = "New phone",
    val targetAmount: Long = 5000L,
    val dailyComfortAmount: Long = 50L,
    val frequency: String = "Daily",
    val experience: String = "Beginner",
    val motivation: String = "Completing challenges",
    val targetDays: Int = 60,
    val customDateKey: String? = null
)

data class PersonalizedPlan(
    val goalName: String,
    val goalCategory: GoalCategory,
    val targetAmount: Long,
    val recommendedDailyAmount: Long,
    val frequencyLabel: String,
    val estimatedDays: Int,
    val targetDateKey: String,
    val recommendedChallengeTitle: String,
    val motivationTip: String
)

data class SavingsGoal(
    val id: Long = 0,
    val name: String,
    val category: GoalCategory,
    val targetAmount: Long,
    val currentAmount: Long,
    val targetDateKey: String,
    val isCompleted: Boolean,
    val createdAt: Long
) {
    val remainingAmount: Long get() = max(0L, targetAmount - currentAmount)
    val progress: Float get() = if (targetAmount <= 0L) 0f else (currentAmount.toFloat() / targetAmount.toFloat()).coerceIn(0f, 1f)
    val percentage: Int get() = (progress * 100f).toInt().coerceIn(0, 100)
}

data class SavingsChallenge(
    val id: Long = 0,
    val title: String,
    val durationDays: Int,
    val dailyTarget: Long,
    val totalTarget: Long,
    val difficulty: ChallengeDifficulty,
    val rewardXp: Int,
    val rewardBadgeTitle: String,
    val status: ChallengeStatus,
    val completedDays: Set<Int>,
    val accumulatedAmount: Long,
    val lastCompletedDateKey: String?,
    val rewardClaimed: Boolean,
    val isCustom: Boolean
) {
    val daysCompletedCount: Int get() = completedDays.size
    val daysRemaining: Int get() = max(0, durationDays - completedDays.size)
    val progress: Float get() = if (durationDays <= 0) 0f else (completedDays.size.toFloat() / durationDays.toFloat()).coerceIn(0f, 1f)
    val percentage: Int get() = (progress * 100f).toInt().coerceIn(0, 100)
    val completedToday: Boolean get() = lastCompletedDateKey == DateHelper.todayKey()
}

data class SavingsTransaction(
    val id: Long = 0,
    val amount: Long,
    val dateKey: String,
    val timestamp: Long,
    val goalId: Long?,
    val goalName: String?,
    val challengeId: Long?,
    val note: String
)

data class AchievementItem(
    val definition: AchievementDefinition,
    val isUnlocked: Boolean,
    val unlockedAt: Long?
)

data class AppNotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val isRead: Boolean
)

data class UserProfileState(
    val username: String = "IponSaver",
    val avatarOption: AvatarOption = AvatarOption.CROWN_SAVER,
    val totalXp: Int = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastSaveDateKey: String? = null,
    val onboardingCompleted: Boolean = false,
    val questionnaireCompleted: Boolean = false,
    val themePreset: AppThemePreset = AppThemePreset.COSMIC_PURPLE,
    val notificationsEnabled: Boolean = true,
    val dailyReminderEnabled: Boolean = true,
    val dailyReminderTime: String = "8:00 PM",
    val soundEffectsEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val onboardingReason: String = "New phone",
    val onboardingDailyComfort: Long = 50L,
    val language: AppLanguage = AppLanguage.ENGLISH
) {
    val levelInfo: PlayerLevelInfo get() = LevelSystem.calculate(totalXp)
    val savedToday: Boolean get() = lastSaveDateKey == DateHelper.todayKey()
}

data class SaveCelebrationResult(
    val amountSaved: Long,
    val newTotalSavings: Long,
    val xpEarned: Int,
    val newStreak: Int,
    val leveledUpTo: PlayerLevelInfo? = null,
    val unlockedAchievements: List<AchievementDefinition> = emptyList(),
    val challengeDayMarked: Boolean = false,
    val goalName: String? = null,
    val goalReached: SavingsGoal? = null
)

data class AnalyticsSummary(
    val totalSaved: Long,
    val weeklySaved: Long,
    val monthlySaved: Long,
    val completedChallengesCount: Int,
    val completedGoalsCount: Int,
    val activeGoalsCount: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val last7DaysSeries: List<Pair<String, Long>>,
    val weeklySeries: List<Pair<String, Long>>
)
