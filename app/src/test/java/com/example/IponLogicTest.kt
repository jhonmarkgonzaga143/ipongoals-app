package com.example

import com.example.data.model.DateHelper
import com.example.data.model.LevelSystem
import com.example.data.model.OnboardingAnswers
import com.example.data.model.PesoFormatter
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class IponLogicTest {

    @Test
    fun pesoFormatter_formatsNonNegativeWithComma() {
        assertEquals("₱0", PesoFormatter.format(-50L))
        assertEquals("₱1,250", PesoFormatter.format(1250L))
        assertEquals("₱ 12,450", PesoFormatter.formatSpaced(12450L))
    }

    @Test
    fun levelSystem_progressesThroughAndBeyondLevel6() {
        val lv1 = LevelSystem.calculate(0)
        assertEquals(1, lv1.level)
        assertEquals("Beginner Saver", lv1.title)

        val lv6 = LevelSystem.calculate(2000)
        assertEquals(6, lv6.level)
        assertEquals("Ipon Master", lv6.title)

        val lv8 = LevelSystem.calculate(3600)
        assertEquals(8, lv8.level)
        assertEquals("Wealth Guardian", lv8.title)

        val lv12 = LevelSystem.calculate(7500)
        assertTrue(lv12.level >= 11)
    }

    @Test
    fun dateHelper_calculatesValidDatesAndRanges() {
        val today = DateHelper.todayKey()
        val next30 = DateHelper.addDays(today, 30)
        assertEquals(30, DateHelper.daysBetween(today, next30))
        assertTrue(DateHelper.isSameMonth(today, today))
    }

    @Test
    fun onboardingAnswers_defaultValuesAreValid() {
        val answers = OnboardingAnswers()
        assertTrue(answers.targetAmount > 0L)
        assertTrue(answers.dailyComfortAmount > 0L)
    }

    @Test
    fun goalReachedAndPreferences_defaultsAreValid() {
        val profile = com.example.data.model.UserProfileState()
        assertTrue(profile.notificationsEnabled)
        assertTrue(profile.soundEffectsEnabled)
        assertTrue(profile.vibrationEnabled)

        val goal = com.example.data.model.SavingsGoal(
            id = 1L,
            name = "New Phone",
            category = com.example.data.model.GoalCategory.SMARTPHONE,
            targetAmount = 1000L,
            currentAmount = 1000L,
            targetDateKey = DateHelper.todayKey(),
            isCompleted = true,
            createdAt = 1L
        )
        assertEquals(100, goal.percentage)
        assertEquals(0L, goal.remainingAmount)
    }

    @Test
    fun appLanguage_switchesBetweenEnglishAndFilipinoStrings() {
        val defaultProfile = com.example.data.model.UserProfileState()
        assertEquals(com.example.data.model.AppLanguage.ENGLISH, defaultProfile.language)

        val en = com.example.ui.i18n.stringsFor(com.example.data.model.AppLanguage.ENGLISH)
        val fil = com.example.ui.i18n.stringsFor(com.example.data.model.AppLanguage.FILIPINO)

        assertEquals("Home", en.navHome)
        assertEquals("Tahanan", fil.navHome)
        assertEquals("Save. Play. Achieve!", en.tagline)
        assertEquals("Mag-ipon. Maglaro. Magtagumpay!", fil.tagline)
        assertEquals("Hamon para sa Baguhan", fil.challengeTitle("Beginner Challenge"))
        assertEquals("🎉 Goal Reached!", en.notifGoalTitle)
        assertTrue(fil.notifGoalShortBody.contains("Binabati ka namin"))
        assertEquals("Created by Jhon Mark Gonzaga", fil.developerCreditText)
    }
}
