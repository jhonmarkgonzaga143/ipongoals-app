package com.example.ui.i18n

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.data.model.AppLanguage
import com.example.data.model.AvatarOption
import com.example.data.model.ChallengeDifficulty
import com.example.data.model.ChallengeStatus
import com.example.data.model.GoalCategory
import com.example.ui.theme.AppThemePreset

@Immutable
interface IponStrings {
    val language: AppLanguage

    // Brand & Nav
    val tagline: String
    val navHome: String
    val navChallenges: String
    val navSave: String
    val navGoals: String
    val navMore: String
    val commonBack: String
    val commonCancel: String
    val commonSave: String
    val commonDelete: String
    val commonClose: String
    val commonOk: String
    val commonSkip: String
    val commonNext: String
    val commonStart: String
    val commonOpen: String

    // Splash
    val splashPreparing: String

    // Onboarding
    val onboardingGetStarted: String
    val onboardingPage1Title: String
    val onboardingPage1Body: String
    val onboardingPage2Title: String
    val onboardingPage2Body: String
    val onboardingBadge30Day: String
    val onboardingBadgeStreaks: String
    val onboardingBadgeLevelUp: String
    val onboardingPage3Title: String
    val onboardingPage3Body: String

    // Questionnaire
    val questionProgress: (Int, Int) -> String
    val yourSavingsPlanHeader: String
    val buildMySavingsPlan: String
    val continueText: String
    val launchMyIponGoals: String
    val q1Title: String
    val q1Subtitle: String
    val q2Title: String
    val q2Subtitle: String
    val q3Title: String
    val q3Subtitle: String
    val q4Title: String
    val q4Subtitle: String
    val q5Title: String
    val q5Subtitle: String
    val q6Title: String
    val q6Subtitle: String
    val q7Title: String
    val q7Subtitle: String
    val customAmountOption: String
    val customTargetFieldLabel: String
    val customDailyFieldLabel: String
    val customDateOption: String
    val daysOptionFormat: (Int) -> String
    val targetDateLabel: (String) -> String
    val confirmDate: String
    val errMinTarget50: String
    val errMinDaily5: String
    val planTitle: String
    val planSubtitle: String
    val planPrimaryGoal: String
    val planTargetPrefix: (String, String) -> String
    val planRecommendedPace: String
    val planStartingChallenge: String
    val planEstimatedDays: String
    val planDaysValue: (Int) -> String
    val planMotivationTip: String

    // Home Dashboard
    val editDisplayName: String
    val usernameLabel: String
    val notificationsTitle: String
    val markAllRead: String
    val quickMenuTitle: String
    val quickMenuChallenges: String
    val quickMenuGoals: String
    val quickMenuAnalytics: String
    val quickMenuAchievements: String
    val quickMenuProfile: String
    val goalReachedTitle: String
    val goalReachedBannerBody: (String, String) -> String
    val totalSavings: String
    val thisWeekFormat: (String) -> String
    val goalProgress: String
    val goalReachedBadge: String
    val viewDetails: String
    val challengeDefaultTitle: String
    val hotBadge: String
    val saveDailyForDays: (String, Int) -> String
    val daysProgressFormat: (Int, Int) -> String
    val claimReward: String
    val viewChallenge: String
    val dailyStreak: String
    val daySingular: String
    val dayPlural: String
    val savedToday: String
    val keepItUp: String
    val savingsGoalsTitle: String
    val manageGoals: String
    val emptyGoalsHomePrompt: String
    val goalReachedShort: String
    val goalSavedShort: String

    // Challenges
    val challengesTitle: String
    val challengesSubtitle: String
    val customButton: String
    val customChallengeCardTitle: String
    val customChallengeCardSubtitle: String
    val challengeMetaFormat: (Int, String, String) -> String
    val challengeDaysPercent: (Int, Int, Int) -> String
    val challengeNotFound: String
    val goBack: String
    val dailyTargetLabel: String
    val accumulatedLabel: String
    val rewardLabel: String
    val completedUpcomingFormat: (Int, Int) -> String
    val resumeButton: String
    val startChallengeButton: String
    val pauseButton: String
    val rewardClaimedButton: String
    val claimRewardExclaim: String
    val claimXpFormat: (Int) -> String
    val todaysTaskCompleted: String
    val dayTaskFormat: (Int) -> String
    val alreadyCompletedChallengeToday: String
    val logManuallyForDayFormat: (String, Int) -> String
    val doneButton: String
    val completeButton: String
    val dayCalendarTitle: (Int) -> String
    val dayCalendarHint: String
    val dayChipFormat: (Int) -> String
    val customChallengeDialogTitle: String
    val customChallengeDefaultName: String
    val challengeTitleField: String
    val dailyTargetField: String
    val durationField: String
    val errMinDaily10: String
    val errDurationRange: String

    // Daily Savings
    val logDailySavingsTitle: String
    val currentStreakLabel: String
    val noActiveChallenge: String
    val startChallengeAnytime: String
    val howMuchSavedTitle: String
    val amountPesoLabel: String
    val applyToGoalLabel: String
    val optionalNoteLabel: String
    val confirmSavingsButton: String
    val errAmountGreaterZero: String
    val manualTrackerDisclaimer: String
    val celebrationSuccessFormat: (String) -> String
    val celebrationGoalReachedBody: (String, String) -> String
    val updatedTotalSavings: String
    val xpEarnedLabel: String
    val goalUpdatedLabel: String
    val levelUpTitle: (Int) -> String
    val newRankFormat: (String) -> String
    val achievementUnlockedTitle: String
    val backToDashboard: String
    val logAnotherSaving: String

    // Goals
    val goalsActiveCompletedFormat: (Int, Int) -> String
    val newGoalButton: String
    val noGoalsTitle: String
    val noGoalsSubtitle: String
    val createFirstGoal: String
    val deleteGoalTitle: String
    val deleteGoalBody: (String) -> String
    val targetPrefixFormat: (String, String) -> String
    val remainingLabel: String
    val targetLabel: String
    val percentFundedFormat: (Int) -> String
    val addSavingsButton: String
    val markDoneButton: String
    val createSavingsGoalTitle: String
    val editSavingsGoalTitle: String
    val categoryPickerLabel: String
    val goalNameField: String
    val targetAmountField: String
    val errMinGoal100: String

    // Achievements
    val achievementsTitle: String
    val badgesUnlockedFormat: (Int, Int) -> String
    val levelTitleFormat: (Int, String) -> String
    val totalXpFormat: (Int) -> String
    val xpToNextLevelFormat: (Int, Int, Int) -> String
    val achievementBadgesHeader: String
    val unlockedXpFormat: (Int) -> String
    val playerLevelRanksHeader: String
    val playerLevelRanksSubtitle: String

    // Analytics
    val analyticsTitle: String
    val analyticsSubtitle: String
    val totalSavedLabel: String
    val thisWeekLabel: String
    val thisMonthLabel: String
    val challengesDoneLabel: String
    val goalAndStreakStats: String
    val currentAndBestStreak: (Int, Int) -> String
    val completedActiveGoalsCount: (Int, Int) -> String
    val last7DaysTitle: String
    val last7DaysSubtitle: String
    val weeklyMomentumTitle: String
    val savingsHistoryTitle: String
    val emptyHistoryPrompt: String
    val deleteTxTitle: String
    val deleteTxBody: (String, String) -> String
    val thisWeekShort: String
    val weeksAgoShort: (Int) -> String

    // More & Profile Settings
    val moreProgressTitle: String
    val moreProgressSubtitle: String
    val analyticsHubSubtitle: (String, Int) -> String
    val achievementsHubSubtitle: (Int, Int, Int) -> String
    val profileSettingsTitle: String
    val profileHubSubtitle: (String, String) -> String
    val aboutIponGoalsTitle: String
    val developerCreditText: String
    val aboutIponGoalsBody: String
    val editProfileNameTitle: String
    val privacyInfoTitle: String
    val privacyInfoBody: String
    val gotItButton: String
    val resetDataTitle: String
    val resetDataBody: String
    val continueButton: String
    val finalConfirmTitle: String
    val finalConfirmBody: String
    val eraseEverythingButton: String
    val keepMyDataButton: String
    val profileSummaryStats: (Int, Int, String) -> String
    val chooseAvatarLabel: String
    val changeThemeTitle: String
    val languageSectionTitle: String
    val languageSectionSubtitle: String
    val languageFilipinoLabel: String
    val languageEnglishLabel: String
    val preferencesTitle: String
    val notificationsPrefTitle: String
    val notificationsPrefEnabledSub: String
    val notificationsPrefPermSub: String
    val dailyReminderTitle: String
    val remindMeAtFormat: (String) -> String
    val soundEffectsTitle: String
    val soundEffectsSub: String
    val vibrationTitle: String
    val vibrationSub: String
    val resetApplicationDataAction: String

    // System Notifications, In-App Alerts, ViewModel Toasts & Repo Messages
    val notifGoalTitle: String
    val notifGoalShortBody: String
    val notifGoalExpandedBody: (String, String) -> String
    val notifChannelName: String
    val notifChannelDesc: String
    val inAppReminderTitle: String
    val inAppReminderMessage: (Int) -> String
    val inAppChallengeMessage: (String, Int, Int) -> String
    val inAppMilestoneTitle: String
    val inAppMilestoneMessage: (String) -> String
    val inAppWelcomeTitle: String
    val inAppWelcomeMessage: String
    val toastUnableToLogSavings: String
    val toastActionUnavailable: String
    val toastChallengeActive: String
    val toastChallengePaused: String
    val toastRewardClaimed: (Int) -> String
    val toastCannotClaimYet: String
    val toastCustomChallengeStarted: String
    val toastGoalCreated: String
    val toastGoalUpdated: String
    val toastGoalCompleted: String
    val toastGoalDeleted: String
    val toastEntryRemoved: String
    val toastProfileUpdated: String
    val toastLanguageChanged: (String) -> String
    val repoManualSavingsDefaultNote: String
    val repoChallengeNotFound: String
    val repoResumeChallengeFirst: String
    val repoDayAlreadyDone: (Int) -> String
    val repoAlreadyCompletedToday: String
    val repoDayCompletedToast: (Int, String, Int) -> String
    val repoCompleteAllDaysFirst: (Int) -> String
    val repoRewardAlreadyClaimed: String
    val repoDefaultCustomChallengeTitle: String
    val repoDefaultCustomChallengeBadge: String

    fun optionLabel(rawKey: String): String {
        if (language == AppLanguage.ENGLISH) return rawKey
        return when (rawKey) {
            "New phone" -> "Bagong Telepono"
            "Gaming setup" -> "Gaming Setup"
            "Travel" -> "Paglalakbay"
            "Education" -> "Edukasyon"
            "Emergency savings" -> "Pondong Pang-emerhensya"
            "Personal goal" -> "Personal na Layunin"
            "Other" -> "Iba pa"
            "My Savings Goal" -> "Aking Layunin sa Pag-iipon"
            "Daily" -> "Araw-araw"
            "Every weekday" -> "Tuwing Lunes–Biyernes"
            "Weekly" -> "Lingguhan"
            "Flexible schedule" -> "Flexible na iskedyul"
            "Beginner" -> "Baguhan"
            "Sometimes save" -> "Paminsan-minsang nag-iipon"
            "Regular saver" -> "Regular na nag-iipon"
            "Unlocking achievements" -> "Pag-unlock ng mga tagumpay"
            "Completing challenges" -> "Pagkumpleto ng mga hamon"
            "Reaching my goals" -> "Pag-abot sa mga layunin"
            "Maintaining streaks" -> "Pagpapanatili ng sunod-sunod na ipon"
            else -> rawKey
        }
    }

    fun goalCategoryLabel(category: GoalCategory): String {
        if (language == AppLanguage.ENGLISH) return category.label
        return when (category) {
            GoalCategory.SMARTPHONE -> "Bagong Telepono"
            GoalCategory.GAMING_SETUP -> "Gaming Setup"
            GoalCategory.TRAVEL -> "Paglalakbay"
            GoalCategory.EDUCATION -> "Edukasyon"
            GoalCategory.BICYCLE -> "Bisikleta"
            GoalCategory.PERSONAL -> "Personal na Ipon"
        }
    }

    fun difficultyLabel(difficulty: ChallengeDifficulty): String {
        if (language == AppLanguage.ENGLISH) return difficulty.label
        return when (difficulty) {
            ChallengeDifficulty.EASY -> "Madali"
            ChallengeDifficulty.NORMAL -> "Normal"
            ChallengeDifficulty.MEDIUM -> "Katamtaman"
            ChallengeDifficulty.HARD -> "Mahirap"
            ChallengeDifficulty.CUSTOM -> "Pasadya"
        }
    }

    fun challengeStatusLabel(status: ChallengeStatus): String {
        if (language == AppLanguage.ENGLISH) {
            return when (status) {
                ChallengeStatus.ACTIVE -> "Active"
                ChallengeStatus.PAUSED -> "Paused"
                ChallengeStatus.COMPLETED -> "Completed"
                ChallengeStatus.NOT_STARTED -> "Ready"
            }
        }
        return when (status) {
            ChallengeStatus.ACTIVE -> "Aktibo"
            ChallengeStatus.PAUSED -> "Naka-pause"
            ChallengeStatus.COMPLETED -> "Tapos Na"
            ChallengeStatus.NOT_STARTED -> "Handa"
        }
    }

    fun challengeTitle(rawTitle: String): String {
        if (language == AppLanguage.ENGLISH) return rawTitle
        return when (rawTitle) {
            "Beginner Challenge" -> "Hamon para sa Baguhan"
            "₱20 Daily Challenge" -> "₱20 Araw-araw na Hamon"
            "₱50 Daily Challenge" -> "₱50 Araw-araw na Hamon"
            "₱100 Daily Challenge" -> "₱100 Araw-araw na Hamon"
            "Custom Savings Challenge" -> "Sariling Hamon sa Pag-iipon"
            else -> rawTitle
        }
    }

    fun challengeBadge(rawBadge: String): String {
        if (language == AppLanguage.ENGLISH) return rawBadge
        return when (rawBadge) {
            "Starter Saver" -> "Bagong Tagapag-ipon"
            "Coin Builder" -> "Tagapag-ipon ng Barya"
            "Piggy Pro" -> "Piggy Pro"
            "Ipon Legend" -> "Alamat ng Ipon"
            "Custom Finisher" -> "Tagumpay sa Pasadyang Hamon"
            else -> rawBadge
        }
    }

    fun themeLabel(preset: AppThemePreset): String {
        if (language == AppLanguage.ENGLISH) return preset.label
        return when (preset) {
            AppThemePreset.COSMIC_PURPLE -> "Cosmic Purple"
            AppThemePreset.MIDNIGHT_OCEAN -> "Karagatang Gabi"
            AppThemePreset.EMERALD_VAULT -> "Emerald Vault"
        }
    }

    fun avatarLabel(avatar: AvatarOption): String {
        if (language == AppLanguage.ENGLISH) return avatar.label
        return when (avatar) {
            AvatarOption.CROWN_SAVER -> "Hari ng Ipon"
            AvatarOption.PIGGY_HERO -> "Kaibigang Piggy"
            AvatarOption.COIN_WIZARD -> "Peso Wizard"
            AvatarOption.STAR_CHASER -> "Bituin ng Layunin"
        }
    }

    fun levelTitle(level: Int, fallback: String): String {
        if (language == AppLanguage.ENGLISH) return fallback
        return when (level) {
            1 -> "Baguhang Tagapag-ipon"
            2 -> "Mag-aaral sa Pera"
            3 -> "Manlalakbay sa Ipon"
            4 -> "Tagahabol ng Layunin"
            5 -> "Kampeon sa Pag-iipon"
            6 -> "Ipon Master"
            7 -> "Alamat sa Piso"
            8 -> "Tagapagbantay ng Yaman"
            9 -> "Estratehista sa Ginto"
            10 -> "Pinuno ng Vault"
            else -> "Dakilang Alamat ng Ipon"
        }
    }

    fun achievementTitle(id: String, fallback: String): String {
        if (language == AppLanguage.ENGLISH) return fallback
        return when (id) {
            "first_save" -> "Unang Ipon"
            "streak_3" -> "3-Araw na Streak"
            "streak_7" -> "7-Araw na Streak"
            "streak_30" -> "Kampeon ng 30-Araw"
            "first_1000" -> "Unang ₱1,000"
            "savings_master" -> "Master sa Pag-iipon"
            "goal_achiever" -> "Nakakamit ng Layunin"
            "challenge_winner" -> "Nagwagi sa Hamon"
            else -> fallback
        }
    }

    fun achievementDescription(id: String, fallback: String): String {
        if (language == AppLanguage.ENGLISH) return fallback
        return when (id) {
            "first_save" -> "Itala ang iyong pinakaunang manual na ipon."
            "streak_3" -> "Mag-ipon nang tuloy-tuloy sa loob ng 3 araw."
            "streak_7" -> "Panatilihing buhay ang iyong daily streak sa 7 araw."
            "streak_30" -> "Makamit ang kahanga-hangang 30-araw na streak!"
            "first_1000" -> "Umabot sa ₱1,000 na kabuuang naipon."
            "savings_master" -> "Palaguin ang iyong kabuuang ipon hanggang ₱10,000."
            "goal_achiever" -> "Tapusin ang iyong unang personal na layunin sa pag-iipon."
            "challenge_winner" -> "Tapusin ang anumang 30-araw na hamon sa pag-iipon."
            else -> fallback
        }
    }

    fun planMotivationTip(rawMotivation: String): String {
        if (language == AppLanguage.ENGLISH) {
            return when (rawMotivation) {
                "Unlocking achievements" -> "Log every save to unlock rare badges and climb the Ipon levels!"
                "Completing challenges" -> "Stay consistent with your 30-day challenge board to claim bonus XP."
                "Maintaining streaks" -> "Even ₱10 a day keeps your daily streak fire burning bright!"
                else -> "Watch your goal ring fill up step by step—small pesos build big dreams."
            }
        }
        return when (rawMotivation) {
            "Unlocking achievements" -> "Itala ang bawat ipon upang mag-unlock ng mga bihirang badge at tumaas ang antas!"
            "Completing challenges" -> "Maging consistent sa iyong 30-araw na hamon para makuha ang bonus na XP."
            "Maintaining streaks" -> "Kahit ₱10 bawat araw ay nagpapanatiling maliwanag sa iyong daily streak!"
            else -> "Panoorin ang pagpuno ng iyong goal ring hakbang-hakbang—ang maliliit na piso ay bumubuo ng malalaking pangarap."
        }
    }

    fun transactionNote(rawNote: String): String {
        if (language == AppLanguage.ENGLISH) return rawNote
        return if (rawNote == "Manual savings entry") "Manual na pagtatala ng ipon" else rawNote
    }
}

object EnglishStrings : IponStrings {
    override val language = AppLanguage.ENGLISH
    override val tagline = "Save. Play. Achieve!"
    override val navHome = "Home"
    override val navChallenges = "Challenges"
    override val navSave = "Save"
    override val navGoals = "Goals"
    override val navMore = "More"
    override val commonBack = "Back"
    override val commonCancel = "Cancel"
    override val commonSave = "Save"
    override val commonDelete = "Delete"
    override val commonClose = "Close"
    override val commonOk = "OK"
    override val commonSkip = "Skip"
    override val commonNext = "Next"
    override val commonStart = "Start"
    override val commonOpen = "Open"
    override val splashPreparing = "Preparing your piggy bank..."
    override val onboardingGetStarted = "Get Started"
    override val onboardingPage1Title = "Start Saving"
    override val onboardingPage1Body = "Turn everyday Philippine Peso coins and bills into a fun habit. Log your manual savings anytime—even offline—and watch your stash grow!"
    override val onboardingPage2Title = "Complete Challenges"
    override val onboardingPage2Body = "Join 30-day savings challenges from ₱10 a day to custom targets. Maintain daily streaks, earn XP, and unlock rare achievement rewards!"
    override val onboardingBadge30Day = "30-Day\nChampion"
    override val onboardingBadgeStreaks = "Daily\nStreaks"
    override val onboardingBadgeLevelUp = "Level Up\nXP"
    override val onboardingPage3Title = "Reach Your Goals"
    override val onboardingPage3Body = "Track separate goals for a new phone, gaming setup, travel, or emergency fund with live progress rings and smart savings milestones."
    override val questionProgress = { idx: Int, total: Int -> "Question $idx of $total" }
    override val yourSavingsPlanHeader = "Your Savings Plan"
    override val buildMySavingsPlan = "Build My Savings Plan"
    override val continueText = "Continue"
    override val launchMyIponGoals = "Launch My IponGoals!"
    override val q1Title = "What is your main reason for saving?"
    override val q1Subtitle = "Pick the dream you want to fund first."
    override val q2Title = "How much money would you like to save?"
    override val q2Subtitle = "You can customize or adjust your goal anytime."
    override val q3Title = "How much can you comfortably save each day?"
    override val q3Subtitle = "No pressure—choose a pace that fits your budget."
    override val q4Title = "How frequently would you like to save?"
    override val q4Subtitle = "Pick a rhythm that feels natural for you."
    override val q5Title = "What is your current savings experience?"
    override val q5Subtitle = "We'll match your starting challenge difficulty."
    override val q6Title = "What motivates you the most?"
    override val q6Subtitle = "IponGoals adapts tips to keep you excited!"
    override val q7Title = "When would you like to achieve your goal?"
    override val q7Subtitle = "Pick a target timeline or choose a custom date."
    override val customAmountOption = "Custom amount"
    override val customTargetFieldLabel = "Custom target amount (₱)"
    override val customDailyFieldLabel = "Custom daily amount (₱)"
    override val customDateOption = "Custom date"
    override val daysOptionFormat = { d: Int -> "$d days" }
    override val targetDateLabel = { d: String -> "Target Date: $d" }
    override val confirmDate = "Confirm"
    override val errMinTarget50 = "Please enter a target amount of at least ₱50."
    override val errMinDaily5 = "Please enter a daily savings amount of at least ₱5."
    override val planTitle = "Your Personalized Ipon Plan"
    override val planSubtitle = "Everything is customizable anytime on your dashboard."
    override val planPrimaryGoal = "Primary Goal"
    override val planTargetPrefix = { amt: String, date: String -> "Target: $amt • $date" }
    override val planRecommendedPace = "Recommended Pace"
    override val planStartingChallenge = "Starting Challenge"
    override val planEstimatedDays = "Estimated Days"
    override val planDaysValue = { d: Int -> "$d days" }
    override val planMotivationTip = "Motivation Tip"
    override val editDisplayName = "Edit Display Name"
    override val usernameLabel = "Username"
    override val notificationsTitle = "Notifications"
    override val markAllRead = "Mark all read"
    override val quickMenuTitle = "IponGoals Quick Menu"
    override val quickMenuChallenges = "30-Day Challenges"
    override val quickMenuGoals = "Savings Goals"
    override val quickMenuAnalytics = "Savings Analytics & History"
    override val quickMenuAchievements = "Achievements & Levels"
    override val quickMenuProfile = "Profile & Settings"
    override val goalReachedTitle = "Goal Reached! 🎉"
    override val goalReachedBannerBody = { amt: String, name: String -> "Congrats! You've hit $amt for $name!" }
    override val totalSavings = "Total Savings"
    override val thisWeekFormat = { amt: String -> "+ $amt this week" }
    override val goalProgress = "Goal Progress"
    override val goalReachedBadge = "Goal Reached!"
    override val viewDetails = "View Details"
    override val challengeDefaultTitle = "30-Day Challenge"
    override val hotBadge = "🔥 Hot!"
    override val saveDailyForDays = { amt: String, d: Int -> "Save $amt Daily for $d Days!" }
    override val daysProgressFormat = { done: Int, total: Int -> "$done / $total Days" }
    override val claimReward = "Claim Reward"
    override val viewChallenge = "View Challenge"
    override val dailyStreak = "Daily Streak"
    override val daySingular = "Day"
    override val dayPlural = "Days"
    override val savedToday = "Saved Today!"
    override val keepItUp = "Keep it up!"
    override val savingsGoalsTitle = "Savings Goals"
    override val manageGoals = "Manage Goals"
    override val emptyGoalsHomePrompt = "Tap Manage Goals to create your first savings goal!"
    override val goalReachedShort = "Reached!"
    override val goalSavedShort = "Saved"
    override val challengesTitle = "30-Day Challenges"
    override val challengesSubtitle = "Build daily momentum & earn bonus XP!"
    override val customButton = "Custom"
    override val customChallengeCardTitle = "Custom Savings Challenge"
    override val customChallengeCardSubtitle = "Choose your own daily target & duration (7–90 days)"
    override val challengeMetaFormat = { days: Int, daily: String, total: String -> "$days Days • $daily/day • Goal $total" }
    override val challengeDaysPercent = { done: Int, total: Int, pct: Int -> "$done / $total Days ($pct%)" }
    override val challengeNotFound = "Challenge not found."
    override val goBack = "Go Back"
    override val dailyTargetLabel = "Daily Target"
    override val accumulatedLabel = "Accumulated"
    override val rewardLabel = "Reward"
    override val completedUpcomingFormat = { done: Int, rem: Int -> "$done Completed • $rem Upcoming" }
    override val resumeButton = "Resume"
    override val startChallengeButton = "Start Challenge"
    override val pauseButton = "Pause"
    override val rewardClaimedButton = "Reward Claimed"
    override val claimRewardExclaim = "Claim Reward!"
    override val claimXpFormat = { xp: Int -> "Claim (+$xp XP)" }
    override val todaysTaskCompleted = "Today's Task Completed!"
    override val dayTaskFormat = { d: Int -> "Day $d Task" }
    override val alreadyCompletedChallengeToday = "You already completed a challenge day today. Come back tomorrow!"
    override val logManuallyForDayFormat = { amt: String, d: Int -> "Log $amt manually to complete Day $d." }
    override val doneButton = "Done"
    override val completeButton = "Complete"
    override val dayCalendarTitle = { d: Int -> "$d-Day Calendar" }
    override val dayCalendarHint = "Tap the highlighted day to log today's savings task."
    override val dayChipFormat = { d: Int -> "D$d" }
    override val customChallengeDialogTitle = "Custom Savings Challenge"
    override val customChallengeDefaultName = "My 30-Day Ipon"
    override val challengeTitleField = "Challenge Title"
    override val dailyTargetField = "Daily Target (₱)"
    override val durationField = "Duration (7–90 days)"
    override val errMinDaily10 = "Daily target must be at least ₱10."
    override val errDurationRange = "Duration must be between 7 and 90 days."
    override val logDailySavingsTitle = "Log Daily Savings"
    override val currentStreakLabel = "Current Streak"
    override val noActiveChallenge = "No Active Challenge"
    override val startChallengeAnytime = "Start a challenge anytime!"
    override val howMuchSavedTitle = "How much did you save?"
    override val amountPesoLabel = "Amount in Philippine Peso"
    override val applyToGoalLabel = "Apply to Savings Goal"
    override val optionalNoteLabel = "Note (optional, e.g., Baon leftover)"
    override val confirmSavingsButton = "Confirm Savings"
    override val errAmountGreaterZero = "Please enter an amount greater than ₱0."
    override val manualTrackerDisclaimer = "Manual savings tracker: entries record the cash or coins you set aside yourself. No real bank transfer occurs."
    override val celebrationSuccessFormat = { amt: String -> "Nice work! You saved $amt today!" }
    override val celebrationGoalReachedBody = { amt: String, name: String -> "Congratulations! You've reached your $amt savings goal for $name!" }
    override val updatedTotalSavings = "Updated Total Savings"
    override val xpEarnedLabel = "XP Earned"
    override val goalUpdatedLabel = "Goal Updated"
    override val levelUpTitle = { lv: Int -> "LEVEL UP! Level $lv" }
    override val newRankFormat = { title: String -> "New Rank: $title" }
    override val achievementUnlockedTitle = "Achievement Unlocked!"
    override val backToDashboard = "Back to Dashboard"
    override val logAnotherSaving = "Log Another Saving"
    override val goalsActiveCompletedFormat = { active: Int, done: Int -> "$active active • $done completed" }
    override val newGoalButton = "New Goal"
    override val noGoalsTitle = "No savings goals yet"
    override val noGoalsSubtitle = "Create a target for a new phone, travel, gaming setup, or emergency fund."
    override val createFirstGoal = "Create First Goal"
    override val deleteGoalTitle = "Delete Goal?"
    override val deleteGoalBody = { name: String -> "Remove \"$name\"? Your historical savings transactions will stay in analytics." }
    override val targetPrefixFormat = { cat: String, date: String -> "$cat • Target $date" }
    override val remainingLabel = "Remaining"
    override val targetLabel = "Target"
    override val percentFundedFormat = { pct: Int -> "$pct% funded" }
    override val addSavingsButton = "Add Savings"
    override val markDoneButton = "Mark Done"
    override val createSavingsGoalTitle = "Create Savings Goal"
    override val editSavingsGoalTitle = "Edit Savings Goal"
    override val categoryPickerLabel = "Illustration / Category"
    override val goalNameField = "Goal Name"
    override val targetAmountField = "Target Amount (₱)"
    override val errMinGoal100 = "Target amount must be at least ₱100."
    override val achievementsTitle = "Achievements & Levels"
    override val badgesUnlockedFormat = { unlocked: Int, total: Int -> "$unlocked of $total badges unlocked" }
    override val levelTitleFormat = { lv: Int, title: String -> "Level $lv • $title" }
    override val totalXpFormat = { xp: Int -> "Total XP: $xp" }
    override val xpToNextLevelFormat = { cur: Int, req: Int, nextLv: Int -> "$cur / $req XP to Level $nextLv" }
    override val achievementBadgesHeader = "Achievement Badges"
    override val unlockedXpFormat = { xp: Int -> "Unlocked • +$xp XP" }
    override val playerLevelRanksHeader = "Player Level Ranks"
    override val playerLevelRanksSubtitle = "Keep saving to climb beyond Level 6 Ipon Master!"
    override val analyticsTitle = "Savings Analytics"
    override val analyticsSubtitle = "Your Philippine Peso savings insights & history"
    override val totalSavedLabel = "Total Saved"
    override val thisWeekLabel = "This Week"
    override val thisMonthLabel = "This Month"
    override val challengesDoneLabel = "Challenges Done"
    override val goalAndStreakStats = "Goal & Streak Stats"
    override val currentAndBestStreak = { cur: Int, best: Int -> "Current Streak: ${cur}d • Best: ${best}d" }
    override val completedActiveGoalsCount = { done: Int, active: Int -> "$done Completed • $active Active Goals" }
    override val last7DaysTitle = "Last 7 Days Savings"
    override val last7DaysSubtitle = "Daily Philippine Peso deposits logged"
    override val weeklyMomentumTitle = "Weekly Momentum (4 Weeks)"
    override val savingsHistoryTitle = "Savings History"
    override val emptyHistoryPrompt = "No savings entries yet. Tap the piggy button below to record your first ₱ save!"
    override val deleteTxTitle = "Delete Savings Entry?"
    override val deleteTxBody = { amt: String, date: String -> "Remove entry of $amt on $date?" }
    override val thisWeekShort = "This Wk"
    override val weeksAgoShort = { w: Int -> "${w}w ago" }
    override val moreProgressTitle = "More & Progress"
    override val moreProgressSubtitle = "Analytics, achievements, and profile settings"
    override val analyticsHubSubtitle = { amt: String, streak: Int -> "Total: $amt • Streak: $streak days" }
    override val achievementsHubSubtitle = { unlocked: Int, total: Int, xp: Int -> "$unlocked of $total badges unlocked • $xp XP" }
    override val profileSettingsTitle = "Profile & Settings"
    override val profileHubSubtitle = { theme: String, lang: String -> "Theme ($theme), $lang, notifications & sound" }
    override val aboutIponGoalsTitle = "About IponGoals"
    override val developerCreditText = "Created by Jhon Mark Gonzaga"
    override val aboutIponGoalsBody = "IponGoals is a personal savings tracking and financial habit-building application.\n\nThe application allows users to manually record, organize, and monitor their personal savings goals.\n\nIponGoals does not accept deposits, hold funds, process money transfers, or provide banking services.\n\nAll savings amounts displayed are user-recorded estimates and do not represent verified bank balances or actual funds held by IponGoals.\n\nVirtual coins, XP, achievements, and rewards are for entertainment and progress tracking only."
    override val editProfileNameTitle = "Edit Profile Name"
    override val privacyInfoTitle = "Privacy Information"
    override val privacyInfoBody = "IponGoals stores all your savings goals, challenges, streaks, and profile settings locally on your device. No bank accounts are linked, no real money transfers occur, and your data works offline without requiring an account."
    override val gotItButton = "Got It"
    override val resetDataTitle = "Reset Application Data?"
    override val resetDataBody = "This will permanently erase all savings entries, goals, challenge progress, XP, streaks, and achievements."
    override val continueButton = "Continue"
    override val finalConfirmTitle = "Final Confirmation"
    override val finalConfirmBody = "Are you absolutely sure you want to start completely fresh?"
    override val eraseEverythingButton = "Erase Everything"
    override val keepMyDataButton = "Keep My Data"
    override val profileSummaryStats = { xp: Int, badges: Int, saved: String -> "$xp XP • $badges Badges • $saved Saved" }
    override val chooseAvatarLabel = "Choose Avatar"
    override val changeThemeTitle = "Change Theme"
    override val languageSectionTitle = "Language"
    override val languageSectionSubtitle = "Switch the entire app between Filipino and English"
    override val languageFilipinoLabel = "Filipino"
    override val languageEnglishLabel = "English"
    override val preferencesTitle = "Preferences"
    override val notificationsPrefTitle = "Notifications"
    override val notificationsPrefEnabledSub = "Goal completion & milestone alerts"
    override val notificationsPrefPermSub = "Android permission needed for alerts"
    override val dailyReminderTitle = "Daily Reminder"
    override val remindMeAtFormat = { t: String -> "Remind me at $t" }
    override val soundEffectsTitle = "Sound Effects"
    override val soundEffectsSub = "Play celebratory tones & notification chime"
    override val vibrationTitle = "Vibration"
    override val vibrationSub = "Vibrate on goal completion alerts"
    override val resetApplicationDataAction = "Reset Application Data"
    override val notifGoalTitle = "🎉 Goal Reached!"
    override val notifGoalShortBody = "Congratulations! You've reached your savings goal!"
    override val notifGoalExpandedBody = { name: String, amt: String -> "Congratulations! You've reached your savings goal for $name ($amt)!" }
    override val notifChannelName = "Goal Completion Alerts"
    override val notifChannelDesc = "Notifies you when a savings goal reaches 100%"
    override val inAppReminderTitle = "Keep Your Streak Alive!"
    override val inAppReminderMessage = { streak: Int -> "Log your manual savings today to protect your $streak-day streak." }
    override val inAppChallengeMessage = { daily: String, done: Int, total: Int -> "Save $daily today ($done/$total days done)." }
    override val inAppMilestoneTitle = "Milestone Reached!"
    override val inAppMilestoneMessage = { amt: String -> "You've accumulated $amt in total manual savings." }
    override val inAppWelcomeTitle = "Welcome to IponGoals!"
    override val inAppWelcomeMessage = "Save. Play. Achieve! Start a 30-day challenge or add a goal."
    override val toastUnableToLogSavings = "Unable to log savings."
    override val toastActionUnavailable = "Action unavailable"
    override val toastChallengeActive = "Challenge is now active!"
    override val toastChallengePaused = "Challenge paused."
    override val toastRewardClaimed = { xp: Int -> "Reward claimed! +$xp XP awarded!" }
    override val toastCannotClaimYet = "Cannot claim reward yet."
    override val toastCustomChallengeStarted = "Custom challenge started!"
    override val toastGoalCreated = "Goal created!"
    override val toastGoalUpdated = "Goal updated!"
    override val toastGoalCompleted = "Goal marked as completed!"
    override val toastGoalDeleted = "Goal deleted."
    override val toastEntryRemoved = "Entry removed."
    override val toastProfileUpdated = "Profile updated!"
    override val toastLanguageChanged = { lang: String -> "Language set to $lang" }
    override val repoManualSavingsDefaultNote = "Manual savings entry"
    override val repoChallengeNotFound = "Challenge not found"
    override val repoResumeChallengeFirst = "Resume this challenge first to log days."
    override val repoDayAlreadyDone = { d: Int -> "Day $d is already completed!" }
    override val repoAlreadyCompletedToday = "You already completed a challenge day today. Come back tomorrow!"
    override val repoDayCompletedToast = { d: Int, amt: String, xp: Int -> "Day $d completed! +$amt & +$xp XP" }
    override val repoCompleteAllDaysFirst = { d: Int -> "Complete all $d days before claiming the reward." }
    override val repoRewardAlreadyClaimed = "Reward already claimed!"
    override val repoDefaultCustomChallengeTitle = "Custom Savings Challenge"
    override val repoDefaultCustomChallengeBadge = "Custom Finisher"
}

object FilipinoStrings : IponStrings {
    override val language = AppLanguage.FILIPINO
    override val tagline = "Mag-ipon. Maglaro. Magtagumpay!"
    override val navHome = "Tahanan"
    override val navChallenges = "Mga Hamon"
    override val navSave = "Mag-ipon"
    override val navGoals = "Layunin"
    override val navMore = "Iba Pa"
    override val commonBack = "Bumalik"
    override val commonCancel = "Kanselahin"
    override val commonSave = "I-save"
    override val commonDelete = "Burahin"
    override val commonClose = "Isara"
    override val commonOk = "OK"
    override val commonSkip = "Laktawan"
    override val commonNext = "Susunod"
    override val commonStart = "Simulan"
    override val commonOpen = "Buksan"
    override val splashPreparing = "Inihahanda ang iyong alkansya..."
    override val onboardingGetStarted = "Magsimula"
    override val onboardingPage1Title = "Simulang Mag-ipon"
    override val onboardingPage1Body = "Gawing masayang nakagawian ang pag-iipon ng mga barya at perang papel na Piso. Itala ang iyong ipon anumang oras—kahit offline—at panoorin itong lumago!"
    override val onboardingPage2Title = "Tapusin ang mga Hamon"
    override val onboardingPage2Body = "Sumali sa mga 30-araw na hamon mula ₱10 bawat araw hanggang sa sarili mong target. Panatilihin ang daily streak, kumita ng XP, at mag-unlock ng mga gantimpala!"
    override val onboardingBadge30Day = "Kampeon ng\n30-Araw"
    override val onboardingBadgeStreaks = "Araw-araw\nna Streak"
    override val onboardingBadgeLevelUp = "Antas ng\nXP"
    override val onboardingPage3Title = "Abutin ang mga Layunin"
    override val onboardingPage3Body = "Subaybayan ang magkakahiwalay na layunin para sa bagong telepono, gaming setup, paglalakbay, o emergency fund gamit ang live na progress rings."
    override val questionProgress = { idx: Int, total: Int -> "Tanong $idx sa $total" }
    override val yourSavingsPlanHeader = "Iyong Plano sa Pag-iipon"
    override val buildMySavingsPlan = "Gawin ang Aking Plano sa Ipon"
    override val continueText = "Magpatuloy"
    override val launchMyIponGoals = "Simulan ang Aking IponGoals!"
    override val q1Title = "Ano ang pangunahing dahilan ng iyong pag-iipon?"
    override val q1Subtitle = "Piliin ang pangarap na gusto mong unang pag-ipunan."
    override val q2Title = "Magkano ang gusto mong maipon?"
    override val q2Subtitle = "Maaari mong baguhin ang iyong layunin anumang oras."
    override val q3Title = "Magkano ang komportable mong maipon bawat araw?"
    override val q3Subtitle = "Walang pressure—pumili ng halagang akma sa iyong badyet."
    override val q4Title = "Gaano kadalas mo gustong mag-ipon?"
    override val q4Subtitle = "Pumili ng ritmo na natural para sa iyo."
    override val q5Title = "Ano ang iyong kasalukuyang karanasan sa pag-iipon?"
    override val q5Subtitle = "Itutugma namin ang antas ng iyong panimulang hamon."
    override val q6Title = "Ano ang pinakanagpapagana sa iyo?"
    override val q6Subtitle = "Iniaangkop ng IponGoals ang mga tip para manatili kang ganado!"
    override val q7Title = "Kailan mo gustong maabot ang iyong layunin?"
    override val q7Subtitle = "Pumili ng target na panahon o pasadyang petsa."
    override val customAmountOption = "Pasadyang halaga"
    override val customTargetFieldLabel = "Pasadyang target na halaga (₱)"
    override val customDailyFieldLabel = "Pasadyang araw-araw na ipon (₱)"
    override val customDateOption = "Pasadyang petsa"
    override val daysOptionFormat = { d: Int -> "$d na araw" }
    override val targetDateLabel = { d: String -> "Target na Petsa: $d" }
    override val confirmDate = "Kumpirmahin"
    override val errMinTarget50 = "Maglagay ng target na halagang hindi bababa sa ₱50."
    override val errMinDaily5 = "Maglagay ng araw-araw na ipon na hindi bababa sa ₱5."
    override val planTitle = "Iyong Personal na Plano sa Ipon"
    override val planSubtitle = "Lahat ay maaaring baguhin anumang oras sa iyong dashboard."
    override val planPrimaryGoal = "Pangunahing Layunin"
    override val planTargetPrefix = { amt: String, date: String -> "Target: $amt • $date" }
    override val planRecommendedPace = "Inirerekomendang Bilis"
    override val planStartingChallenge = "Panimulang Hamon"
    override val planEstimatedDays = "Tinatayang Araw"
    override val planDaysValue = { d: Int -> "$d na araw" }
    override val planMotivationTip = "Tip sa Motibasyon"
    override val editDisplayName = "I-edit ang Pangalan"
    override val usernameLabel = "Pangalan ng User"
    override val notificationsTitle = "Mga Abiso"
    override val markAllRead = "Markahan lahat na nabasa"
    override val quickMenuTitle = "Mabilisang Menu ng IponGoals"
    override val quickMenuChallenges = "Mga 30-Araw na Hamon"
    override val quickMenuGoals = "Mga Layunin sa Pag-iipon"
    override val quickMenuAnalytics = "Estadistika at Kasaysayan ng Ipon"
    override val quickMenuAchievements = "Mga Tagumpay at Antas"
    override val quickMenuProfile = "Profile at Mga Setting"
    override val goalReachedTitle = "Naabot ang Layunin! 🎉"
    override val goalReachedBannerBody = { amt: String, name: String -> "Binabati ka namin! Naabot mo na ang $amt para sa $name!" }
    override val totalSavings = "Kabuuang Ipon"
    override val thisWeekFormat = { amt: String -> "+ $amt ngayong linggo" }
    override val goalProgress = "Progreso ng Layunin"
    override val goalReachedBadge = "Naabot Na!"
    override val viewDetails = "Tingnan"
    override val challengeDefaultTitle = "30-Araw na Hamon"
    override val hotBadge = "🔥 Patok!"
    override val saveDailyForDays = { amt: String, d: Int -> "Mag-ipon ng $amt Araw-araw sa $d Araw!" }
    override val daysProgressFormat = { done: Int, total: Int -> "$done / $total Araw" }
    override val claimReward = "Kunin ang Gantimpala"
    override val viewChallenge = "Tingnan ang Hamon"
    override val dailyStreak = "Daily Streak"
    override val daySingular = "Araw"
    override val dayPlural = "Araw"
    override val savedToday = "Nakaipon Ngayon!"
    override val keepItUp = "Ipagpatuloy!"
    override val savingsGoalsTitle = "Mga Layunin sa Ipon"
    override val manageGoals = "Ayusin"
    override val emptyGoalsHomePrompt = "Pindutin ang Ayusin upang gumawa ng unang layunin!"
    override val goalReachedShort = "Naabot!"
    override val goalSavedShort = "Naipon"
    override val challengesTitle = "Mga 30-Araw na Hamon"
    override val challengesSubtitle = "Panatilihin ang araw-araw na sipag at kumita ng bonus XP!"
    override val customButton = "Pasadya"
    override val customChallengeCardTitle = "Sariling Hamon sa Pag-iipon"
    override val customChallengeCardSubtitle = "Piliin ang sariling target bawat araw at tagal (7–90 araw)"
    override val challengeMetaFormat = { days: Int, daily: String, total: String -> "$days Araw • $daily/araw • Target $total" }
    override val challengeDaysPercent = { done: Int, total: Int, pct: Int -> "$done / $total Araw ($pct%)" }
    override val challengeNotFound = "Hindi nahanap ang hamon."
    override val goBack = "Bumalik"
    override val dailyTargetLabel = "Target Bawat Araw"
    override val accumulatedLabel = "Kabuuang Naipon"
    override val rewardLabel = "Gantimpala"
    override val completedUpcomingFormat = { done: Int, rem: Int -> "$done Tapos Na • $rem Natitira" }
    override val resumeButton = "Ituloy"
    override val startChallengeButton = "Simulan ang Hamon"
    override val pauseButton = "I-pause"
    override val rewardClaimedButton = "Nakuha na ang Gantimpala"
    override val claimRewardExclaim = "Kunin ang Gantimpala!"
    override val claimXpFormat = { xp: Int -> "Kunin (+$xp XP)" }
    override val todaysTaskCompleted = "Tapos na ang Gawain Ngayong Araw!"
    override val dayTaskFormat = { d: Int -> "Gawain sa Araw $d" }
    override val alreadyCompletedChallengeToday = "Nakumpleto mo na ang isang araw ng hamon ngayon. Bumalik bukas!"
    override val logManuallyForDayFormat = { amt: String, d: Int -> "Itala nang manual ang $amt upang matapos ang Araw $d." }
    override val doneButton = "Tapos Na"
    override val completeButton = "Tapusin"
    override val dayCalendarTitle = { d: Int -> "$d-Araw na Kalendaryo" }
    override val dayCalendarHint = "Pindutin ang naka-highlight na araw upang itala ang ipon ngayon."
    override val dayChipFormat = { d: Int -> "A$d" }
    override val customChallengeDialogTitle = "Sariling Hamon sa Pag-iipon"
    override val customChallengeDefaultName = "Aking 30-Araw na Ipon"
    override val challengeTitleField = "Pamagat ng Hamon"
    override val dailyTargetField = "Target Bawat Araw (₱)"
    override val durationField = "Tagal (7–90 araw)"
    override val errMinDaily10 = "Ang target bawat araw ay dapat hindi bababa sa ₱10."
    override val errDurationRange = "Ang tagal ay dapat nasa pagitan ng 7 at 90 araw."
    override val logDailySavingsTitle = "Itala ang Araw-araw na Ipon"
    override val currentStreakLabel = "Kasalukuyang Streak"
    override val noActiveChallenge = "Walang Aktibong Hamon"
    override val startChallengeAnytime = "Magsimula ng hamon anumang oras!"
    override val howMuchSavedTitle = "Magkano ang naipon mo?"
    override val amountPesoLabel = "Halaga sa Philippine Peso"
    override val applyToGoalLabel = "Ilagay sa Layunin sa Pag-iipon"
    override val optionalNoteLabel = "Tala (opsyonal, hal. Sobrang baon)"
    override val confirmSavingsButton = "Kumpirmahin ang Ipon"
    override val errAmountGreaterZero = "Maglagay ng halagang mas malaki sa ₱0."
    override val manualTrackerDisclaimer = "Manual na tagasubaybay ng ipon: itinatala nito ang perang itinabi mo mismo. Walang totoong bank transfer ang nagaganap."
    override val celebrationSuccessFormat = { amt: String -> "Ang galing! Nakaipon ka ng $amt ngayong araw!" }
    override val celebrationGoalReachedBody = { amt: String, name: String -> "Binabati ka namin! Naabot mo na ang $amt na layunin para sa $name!" }
    override val updatedTotalSavings = "Bagong Kabuuang Ipon"
    override val xpEarnedLabel = "Nakuhang XP"
    override val goalUpdatedLabel = "Na-update na Layunin"
    override val levelUpTitle = { lv: Int -> "TUMAAS ANG ANTAS! Antas $lv" }
    override val newRankFormat = { title: String -> "Bagong Ranggo: $title" }
    override val achievementUnlockedTitle = "Tagumpay na Na-unlock!"
    override val backToDashboard = "Bumalik sa Dashboard"
    override val logAnotherSaving = "Magtala ng Isa Pang Ipon"
    override val goalsActiveCompletedFormat = { active: Int, done: Int -> "$active aktibo • $done tapos na" }
    override val newGoalButton = "Bagong Layunin"
    override val noGoalsTitle = "Wala pang layunin sa pag-iipon"
    override val noGoalsSubtitle = "Gumawa ng target para sa bagong telepono, paglalakbay, gaming setup, o emergency fund."
    override val createFirstGoal = "Gumawa ng Unang Layunin"
    override val deleteGoalTitle = "Burahin ang Layunin?"
    override val deleteGoalBody = { name: String -> "Tanggalin ang \"$name\"? Mananatili sa analytics ang iyong nakaraang mga naitalang ipon." }
    override val targetPrefixFormat = { cat: String, date: String -> "$cat • Target $date" }
    override val remainingLabel = "Natitira"
    override val targetLabel = "Target"
    override val percentFundedFormat = { pct: Int -> "$pct% naipon" }
    override val addSavingsButton = "Magdagdag ng Ipon"
    override val markDoneButton = "Markahang Tapos"
    override val createSavingsGoalTitle = "Gumawa ng Layunin sa Ipon"
    override val editSavingsGoalTitle = "I-edit ang Layunin sa Ipon"
    override val categoryPickerLabel = "Kategorya / Larawan"
    override val goalNameField = "Pangalan ng Layunin"
    override val targetAmountField = "Target na Halaga (₱)"
    override val errMinGoal100 = "Ang target na halaga ay dapat hindi bababa sa ₱100."
    override val achievementsTitle = "Mga Tagumpay at Antas"
    override val badgesUnlockedFormat = { unlocked: Int, total: Int -> "$unlocked sa $total na badge ang na-unlock" }
    override val levelTitleFormat = { lv: Int, title: String -> "Antas $lv • $title" }
    override val totalXpFormat = { xp: Int -> "Kabuuang XP: $xp" }
    override val xpToNextLevelFormat = { cur: Int, req: Int, nextLv: Int -> "$cur / $req XP patungong Antas $nextLv" }
    override val achievementBadgesHeader = "Mga Badge ng Tagumpay"
    override val unlockedXpFormat = { xp: Int -> "Na-unlock • +$xp XP" }
    override val playerLevelRanksHeader = "Mga Ranggo ng Manlalaro"
    override val playerLevelRanksSubtitle = "Magpatuloy sa pag-iipon upang lumampas sa Antas 6 Ipon Master!"
    override val analyticsTitle = "Estadistika ng Ipon"
    override val analyticsSubtitle = "Iyong mga ulat at kasaysayan ng ipon sa Piso"
    override val totalSavedLabel = "Kabuuang Naipon"
    override val thisWeekLabel = "Ngayong Linggo"
    override val thisMonthLabel = "Ngayong Buwan"
    override val challengesDoneLabel = "Natapos na Hamon"
    override val goalAndStreakStats = "Estadistika ng Layunin at Streak"
    override val currentAndBestStreak = { cur: Int, best: Int -> "Kasalukuyang Streak: ${cur}a • Pinakamataas: ${best}a" }
    override val completedActiveGoalsCount = { done: Int, active: Int -> "$done Tapos Na • $active Aktibong Layunin" }
    override val last7DaysTitle = "Ipon sa Nakaraang 7 Araw"
    override val last7DaysSubtitle = "Mga naitalang ipon bawat araw sa Piso"
    override val weeklyMomentumTitle = "Lingguhang Pag-usad (4 na Linggo)"
    override val savingsHistoryTitle = "Kasaysayan ng Pag-iipon"
    override val emptyHistoryPrompt = "Wala pang naitalang ipon. Pindutin ang piggy button sa ibaba upang itala ang una mong ipon!"
    override val deleteTxTitle = "Burahin ang Tala ng Ipon?"
    override val deleteTxBody = { amt: String, date: String -> "Tanggalin ang tala ng $amt noong $date?" }
    override val thisWeekShort = "Linggong Ito"
    override val weeksAgoShort = { w: Int -> "${w}L nakalipas" }
    override val moreProgressTitle = "Iba Pa at Progreso"
    override val moreProgressSubtitle = "Estadistika, mga tagumpay, at mga setting ng profile"
    override val analyticsHubSubtitle = { amt: String, streak: Int -> "Kabuuan: $amt • Streak: $streak araw" }
    override val achievementsHubSubtitle = { unlocked: Int, total: Int, xp: Int -> "$unlocked sa $total badge ang na-unlock • $xp XP" }
    override val profileSettingsTitle = "Profile at Mga Setting"
    override val profileHubSubtitle = { theme: String, lang: String -> "Tema ($theme), $lang, mga abiso at tunog" }
    override val aboutIponGoalsTitle = "Tungkol sa IponGoals"
    override val developerCreditText = "Created by Jhon Mark Gonzaga"
    override val aboutIponGoalsBody = "Ang IponGoals ay isang personal na app para sa pagsubaybay ng ipon at paghubog ng magandang gawi sa pananalapi.\n\nPinapayagan ng app ang mga user na manual na magtala, mag-ayos, at sumubaybay ng kanilang sariling mga layunin sa pag-iipon.\n\nAng IponGoals ay hindi tumatanggap ng deposito, hindi humahawak ng totoong pera, hindi nagpoproseso ng money transfer, at hindi nagbibigay ng serbisyong pambangko.\n\nLahat ng halagang ipinapakita ay mga tala lamang ng user at hindi kumakatawan sa totoong balanse sa bangko.\n\nAng mga virtual na barya, XP, tagumpay, at gantimpala ay para lamang sa libangan at pagsubaybay ng progreso."
    override val editProfileNameTitle = "I-edit ang Pangalan sa Profile"
    override val privacyInfoTitle = "Impormasyon sa Privacy"
    override val privacyInfoBody = "Lokal na iniimbak ng IponGoals sa iyong device ang lahat ng iyong layunin sa pag-iipon, mga hamon, streak, at setting ng profile. Walang naka-link na bank account, walang totoong paglipat ng pera, at gumagana ang iyong data offline nang hindi nangangailangan ng account."
    override val gotItButton = "Naiintindihan"
    override val resetDataTitle = "I-reset ang Data ng App?"
    override val resetDataBody = "Permanenteng mabubura nito ang lahat ng tala ng ipon, layunin, progreso sa hamon, XP, streak, at mga tagumpay."
    override val continueButton = "Magpatuloy"
    override val finalConfirmTitle = "Huling Kumpirmasyon"
    override val finalConfirmBody = "Sigurado ka bang gusto mong burahin ang lahat at magsimula muli?"
    override val eraseEverythingButton = "Burahin Lahat"
    override val keepMyDataButton = "Panatilihin ang Data"
    override val profileSummaryStats = { xp: Int, badges: Int, saved: String -> "$xp XP • $badges Badge • $saved Naipon" }
    override val chooseAvatarLabel = "Pumili ng Avatar"
    override val changeThemeTitle = "Palitan ang Tema"
    override val languageSectionTitle = "Wika"
    override val languageSectionSubtitle = "Ilipat ang buong app sa Filipino o English"
    override val languageFilipinoLabel = "Filipino"
    override val languageEnglishLabel = "English"
    override val preferencesTitle = "Mga Kagustuhan"
    override val notificationsPrefTitle = "Mga Abiso"
    override val notificationsPrefEnabledSub = "Mga alerto kapag naabot ang layunin at milestone"
    override val notificationsPrefPermSub = "Kailangan ng pahintulot ng Android para sa mga alerto"
    override val dailyReminderTitle = "Araw-araw na Paalala"
    override val remindMeAtFormat = { t: String -> "Paalalahanan ako tuwing $t" }
    override val soundEffectsTitle = "Mga Tunog"
    override val soundEffectsSub = "Magpatugtog ng tunog sa tagumpay at abiso"
    override val vibrationTitle = "Pag-vibrate"
    override val vibrationSub = "Mag-vibrate kapag naabot ang layunin sa ipon"
    override val resetApplicationDataAction = "I-reset ang Data ng App"
    override val notifGoalTitle = "🎉 Naabot ang Layunin!"
    override val notifGoalShortBody = "Binabati ka namin! Naabot mo na ang iyong layunin sa pag-iipon!"
    override val notifGoalExpandedBody = { name: String, amt: String -> "Binabati ka namin! Naabot mo na ang iyong layunin sa pag-iipon para sa $name ($amt)!" }
    override val notifChannelName = "Mga Alerto sa Naabot na Layunin"
    override val notifChannelDesc = "Nagbibigay ng abiso kapag umabot sa 100% ang iyong layunin sa ipon"
    override val inAppReminderTitle = "Panatilihing Buhay ang Iyong Streak!"
    override val inAppReminderMessage = { streak: Int -> "Itala ang iyong ipon ngayong araw upang mapanatili ang iyong $streak-araw na streak." }
    override val inAppChallengeMessage = { daily: String, done: Int, total: Int -> "Mag-ipon ng $daily ngayon ($done/$total araw tapos na)." }
    override val inAppMilestoneTitle = "Naabot ang Milestone!"
    override val inAppMilestoneMessage = { amt: String -> "Umabot ka na sa $amt na kabuuang manual na ipon." }
    override val inAppWelcomeTitle = "Maligayang Pagdating sa IponGoals!"
    override val inAppWelcomeMessage = "Mag-ipon. Maglaro. Magtagumpay! Magsimula ng 30-araw na hamon o magdagdag ng layunin."
    override val toastUnableToLogSavings = "Hindi maitala ang ipon."
    override val toastActionUnavailable = "Hindi magamit ang aksyon"
    override val toastChallengeActive = "Aktibo na ngayon ang hamon!"
    override val toastChallengePaused = "Naka-pause ang hamon."
    override val toastRewardClaimed = { xp: Int -> "Nakuha ang gantimpala! +$xp XP!" }
    override val toastCannotClaimYet = "Hindi pa maaaring kunin ang gantimpala."
    override val toastCustomChallengeStarted = "Nasimulan na ang pasadyang hamon!"
    override val toastGoalCreated = "Nagawa na ang layunin!"
    override val toastGoalUpdated = "Na-update ang layunin!"
    override val toastGoalCompleted = "Minarkahang tapos na ang layunin!"
    override val toastGoalDeleted = "Nabura ang layunin."
    override val toastEntryRemoved = "Natanggal ang tala."
    override val toastProfileUpdated = "Na-update ang profile!"
    override val toastLanguageChanged = { lang: String -> "Naitakda ang wika sa $lang" }
    override val repoManualSavingsDefaultNote = "Manual na pagtatala ng ipon"
    override val repoChallengeNotFound = "Hindi nahanap ang hamon"
    override val repoResumeChallengeFirst = "Ituloy muna ang hamong ito upang makapagtala ng araw."
    override val repoDayAlreadyDone = { d: Int -> "Tapos na ang Araw $d!" }
    override val repoAlreadyCompletedToday = "Nakapagtala ka na ng araw ng hamon ngayon. Bumalik bukas!"
    override val repoDayCompletedToast = { d: Int, amt: String, xp: Int -> "Tapos na ang Araw $d! +$amt at +$xp XP" }
    override val repoCompleteAllDaysFirst = { d: Int -> "Tapusin muna ang lahat ng $d araw bago kunin ang gantimpala." }
    override val repoRewardAlreadyClaimed = "Nakuha na ang gantimpala!"
    override val repoDefaultCustomChallengeTitle = "Sariling Hamon sa Pag-iipon"
    override val repoDefaultCustomChallengeBadge = "Tagumpay sa Pasadyang Hamon"
}

fun stringsFor(language: AppLanguage): IponStrings {
    return when (language) {
        AppLanguage.ENGLISH -> EnglishStrings
        AppLanguage.FILIPINO -> FilipinoStrings
    }
}

val LocalStrings = staticCompositionLocalOf<IponStrings> { EnglishStrings }
