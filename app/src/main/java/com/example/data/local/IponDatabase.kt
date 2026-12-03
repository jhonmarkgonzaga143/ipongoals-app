package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        SavingsGoalEntity::class,
        SavingsChallengeEntity::class,
        SavingsTransactionEntity::class,
        UnlockedAchievementEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class IponDatabase : RoomDatabase() {
    abstract fun iponDao(): IponDao

    companion object {
        @Volatile
        private var INSTANCE: IponDatabase? = null

        fun getInstance(context: Context): IponDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    IponDatabase::class.java,
                    "ipongoals_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
