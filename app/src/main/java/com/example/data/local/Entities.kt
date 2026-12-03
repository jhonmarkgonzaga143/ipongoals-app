package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "savings_goals")
data class SavingsGoalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val categoryName: String,
    val targetAmount: Long,
    val currentAmount: Long,
    val targetDateKey: String,
    val isCompleted: Boolean,
    val createdAt: Long
)

@Entity(tableName = "savings_challenges")
data class SavingsChallengeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val durationDays: Int,
    val dailyTarget: Long,
    val totalTarget: Long,
    val difficultyName: String,
    val rewardXp: Int,
    val rewardBadgeTitle: String,
    val statusName: String,
    val completedDaysCsv: String,
    val accumulatedAmount: Long,
    val lastCompletedDateKey: String?,
    val rewardClaimed: Boolean,
    val isCustom: Boolean
)

@Entity(tableName = "savings_transactions")
data class SavingsTransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amount: Long,
    val dateKey: String,
    val timestamp: Long,
    val goalId: Long?,
    val goalName: String?,
    val challengeId: Long?,
    val note: String
)

@Entity(tableName = "unlocked_achievements")
data class UnlockedAchievementEntity(
    @PrimaryKey val achievementId: String,
    val unlockedAt: Long
)
