package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface LevelProgressDao {
    @Query("SELECT * FROM level_progress ORDER BY levelId ASC")
    fun getAllProgress(): Flow<List<LevelProgress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(progress: LevelProgress)

    @Query("UPDATE level_progress SET isCompleted = :completed, score = :score, totalQuestions = :total WHERE levelId = :levelId")
    suspend fun updateLevelSuccess(levelId: Int, completed: Boolean, score: Int, total: Int)

    @Query("UPDATE level_progress SET unlocked = :unlocked WHERE levelId = :levelId")
    suspend fun updateUnlockStatus(levelId: Int, unlocked: Boolean)
}

@Dao
interface ChildToGuideDao {
    @Query("SELECT * FROM children_to_guide ORDER BY timestamp DESC")
    fun getAllChildren(): Flow<List<ChildToGuide>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChild(child: ChildToGuide)

    @Query("DELETE FROM children_to_guide WHERE id = :id")
    suspend fun deleteChild(id: Int)
}
