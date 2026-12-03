package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.AppLanguage
import com.example.data.model.AvatarOption
import com.example.data.model.UserProfileState
import com.example.ui.theme.AppThemePreset
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.iponPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "ipongoals_prefs")

class UserPrefsDataStore(private val context: Context) {

    private object Keys {
        val USERNAME = stringPreferencesKey("username")
        val AVATAR = stringPreferencesKey("avatar_option")
        val TOTAL_XP = intPreferencesKey("total_xp")
        val CURRENT_STREAK = intPreferencesKey("current_streak")
        val LONGEST_STREAK = intPreferencesKey("longest_streak")
        val LAST_SAVE_DATE = stringPreferencesKey("last_save_date")
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val QUESTIONNAIRE_COMPLETED = booleanPreferencesKey("questionnaire_completed")
        val THEME_PRESET = stringPreferencesKey("theme_preset")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val DAILY_REMINDER_ENABLED = booleanPreferencesKey("daily_reminder_enabled")
        val DAILY_REMINDER_TIME = stringPreferencesKey("daily_reminder_time")
        val SOUND_EFFECTS_ENABLED = booleanPreferencesKey("sound_effects_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        val NOTIFIED_GOAL_IDS = stringSetPreferencesKey("notified_goal_ids")
        val ONBOARDING_REASON = stringPreferencesKey("onboarding_reason")
        val ONBOARDING_DAILY_COMFORT = longPreferencesKey("onboarding_daily_comfort")
        val SEEDED_DEFAULT_CHALLENGES = booleanPreferencesKey("seeded_default_challenges")
        val APP_LANGUAGE = stringPreferencesKey("app_language")
    }

    val userProfile: Flow<UserProfileState> = context.iponPrefsDataStore.data.map { prefs ->
        mapPrefsToProfile(prefs)
    }

    suspend fun getProfileOnce(): UserProfileState {
        return mapPrefsToProfile(context.iponPrefsDataStore.data.first())
    }

    suspend fun isSeededChallenges(): Boolean {
        return context.iponPrefsDataStore.data.first()[Keys.SEEDED_DEFAULT_CHALLENGES] ?: false
    }

    suspend fun markSeededChallenges() {
        context.iponPrefsDataStore.edit { it[Keys.SEEDED_DEFAULT_CHALLENGES] = true }
    }

    suspend fun getNotifiedGoalIds(): Set<Long> {
        val raw = context.iponPrefsDataStore.data.first()[Keys.NOTIFIED_GOAL_IDS] ?: emptySet()
        return raw.mapNotNull { it.toLongOrNull() }.toSet()
    }

    suspend fun markGoalNotified(goalId: Long) {
        context.iponPrefsDataStore.edit { prefs ->
            val current = prefs[Keys.NOTIFIED_GOAL_IDS] ?: emptySet()
            prefs[Keys.NOTIFIED_GOAL_IDS] = current + goalId.toString()
        }
    }

    suspend fun updateProfile(transform: (UserProfileState) -> UserProfileState) {
        context.iponPrefsDataStore.edit { prefs ->
            val current = mapPrefsToProfile(prefs)
            val updated = transform(current)
            prefs[Keys.USERNAME] = updated.username
            prefs[Keys.AVATAR] = updated.avatarOption.name
            prefs[Keys.TOTAL_XP] = updated.totalXp
            prefs[Keys.CURRENT_STREAK] = updated.currentStreak
            prefs[Keys.LONGEST_STREAK] = updated.longestStreak
            if (updated.lastSaveDateKey != null) {
                prefs[Keys.LAST_SAVE_DATE] = updated.lastSaveDateKey
            } else {
                prefs.remove(Keys.LAST_SAVE_DATE)
            }
            prefs[Keys.ONBOARDING_COMPLETED] = updated.onboardingCompleted
            prefs[Keys.QUESTIONNAIRE_COMPLETED] = updated.questionnaireCompleted
            prefs[Keys.THEME_PRESET] = updated.themePreset.name
            prefs[Keys.NOTIFICATIONS_ENABLED] = updated.notificationsEnabled
            prefs[Keys.DAILY_REMINDER_ENABLED] = updated.dailyReminderEnabled
            prefs[Keys.DAILY_REMINDER_TIME] = updated.dailyReminderTime
            prefs[Keys.SOUND_EFFECTS_ENABLED] = updated.soundEffectsEnabled
            prefs[Keys.VIBRATION_ENABLED] = updated.vibrationEnabled
            prefs[Keys.ONBOARDING_REASON] = updated.onboardingReason
            prefs[Keys.ONBOARDING_DAILY_COMFORT] = updated.onboardingDailyComfort
            prefs[Keys.APP_LANGUAGE] = updated.language.name
        }
    }

    suspend fun clearAll() {
        context.iponPrefsDataStore.edit { it.clear() }
    }

    private fun mapPrefsToProfile(prefs: Preferences): UserProfileState {
        val avatarName = prefs[Keys.AVATAR] ?: AvatarOption.CROWN_SAVER.name
        val themeName = prefs[Keys.THEME_PRESET] ?: AppThemePreset.COSMIC_PURPLE.name
        val langName = prefs[Keys.APP_LANGUAGE] ?: AppLanguage.ENGLISH.name
        return UserProfileState(
            username = prefs[Keys.USERNAME] ?: "IponSaver",
            avatarOption = AvatarOption.entries.firstOrNull { it.name == avatarName } ?: AvatarOption.CROWN_SAVER,
            totalXp = prefs[Keys.TOTAL_XP] ?: 0,
            currentStreak = prefs[Keys.CURRENT_STREAK] ?: 0,
            longestStreak = prefs[Keys.LONGEST_STREAK] ?: 0,
            lastSaveDateKey = prefs[Keys.LAST_SAVE_DATE],
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            questionnaireCompleted = prefs[Keys.QUESTIONNAIRE_COMPLETED] ?: false,
            themePreset = AppThemePreset.entries.firstOrNull { it.name == themeName } ?: AppThemePreset.COSMIC_PURPLE,
            notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: true,
            dailyReminderEnabled = prefs[Keys.DAILY_REMINDER_ENABLED] ?: true,
            dailyReminderTime = prefs[Keys.DAILY_REMINDER_TIME] ?: "8:00 PM",
            soundEffectsEnabled = prefs[Keys.SOUND_EFFECTS_ENABLED] ?: true,
            vibrationEnabled = prefs[Keys.VIBRATION_ENABLED] ?: true,
            onboardingReason = prefs[Keys.ONBOARDING_REASON] ?: "New phone",
            onboardingDailyComfort = prefs[Keys.ONBOARDING_DAILY_COMFORT] ?: 50L,
            language = AppLanguage.entries.firstOrNull { it.name == langName } ?: AppLanguage.ENGLISH
        )
    }
}
