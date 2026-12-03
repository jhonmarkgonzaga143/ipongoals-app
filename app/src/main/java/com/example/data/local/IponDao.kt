package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface IponDao {
    // Goals
    @Query("SELECT * FROM savings_goals ORDER BY isCompleted ASC, createdAt DESC")
    fun observeGoals(): Flow<List<SavingsGoalEntity>>

    @Query("SELECT * FROM savings_goals ORDER BY isCompleted ASC, createdAt DESC")
    suspend fun getGoalsOnce(): List<SavingsGoalEntity>

    @Query("SELECT * FROM savings_goals WHERE id = :id LIMIT 1")
    suspend fun getGoalById(id: Long): SavingsGoalEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGoal(goal: SavingsGoalEntity): Long

    @Update
    suspend fun updateGoal(goal: SavingsGoalEntity)

    @Query("DELETE FROM savings_goals WHERE id = :id")
    suspend fun deleteGoalById(id: Long)

    @Query("DELETE FROM savings_goals")
    suspend fun clearAllGoals()

    // Challenges
    @Query("SELECT * FROM savings_challenges ORDER BY id ASC")
    fun observeChallenges(): Flow<List<SavingsChallengeEntity>>

    @Query("SELECT * FROM savings_challenges ORDER BY id ASC")
    suspend fun getChallengesOnce(): List<SavingsChallengeEntity>

    @Query("SELECT * FROM savings_challenges WHERE id = :id LIMIT 1")
    suspend fun getChallengeById(id: Long): SavingsChallengeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenge(challenge: SavingsChallengeEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenges(challenges: List<SavingsChallengeEntity>)

    @Update
    suspend fun updateChallenge(challenge: SavingsChallengeEntity)

    @Query("DELETE FROM savings_challenges")
    suspend fun clearAllChallenges()

    // Transactions
    @Query("SELECT * FROM savings_transactions ORDER BY timestamp DESC")
    fun observeTransactions(): Flow<List<SavingsTransactionEntity>>

    @Query("SELECT * FROM savings_transactions ORDER BY timestamp DESC")
    suspend fun getTransactionsOnce(): List<SavingsTransactionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(tx: SavingsTransactionEntity): Long

    @Query("DELETE FROM savings_transactions WHERE id = :id")
    suspend fun deleteTransactionById(id: Long)

    @Query("DELETE FROM savings_transactions")
    suspend fun clearAllTransactions()

    // Achievements
    @Query("SELECT * FROM unlocked_achievements ORDER BY unlockedAt DESC")
    fun observeUnlockedAchievements(): Flow<List<UnlockedAchievementEntity>>

    @Query("SELECT * FROM unlocked_achievements")
    suspend fun getUnlockedAchievementsOnce(): List<UnlockedAchievementEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUnlockedAchievement(entity: UnlockedAchievementEntity)

    @Query("DELETE FROM unlocked_achievements")
    suspend fun clearAllAchievements()
}
