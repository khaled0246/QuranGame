package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizDao {
    @Query("SELECT * FROM stage_progress ORDER BY levelId ASC, stageNumber ASC")
    fun observeAllStageProgress(): Flow<List<StageProgressEntity>>

    @Query("SELECT * FROM stage_progress WHERE levelId = :levelId ORDER BY stageNumber ASC")
    fun observeLevelProgress(levelId: Int): Flow<List<StageProgressEntity>>

    @Query("SELECT * FROM stage_progress WHERE stageKey = :stageKey LIMIT 1")
    suspend fun getStageProgress(stageKey: String): StageProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStageProgress(progress: StageProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllStageProgress(items: List<StageProgressEntity>)

    @Query("SELECT * FROM match_history ORDER BY playedAtMillis DESC LIMIT 50")
    fun observeMatchHistory(): Flow<List<MatchHistoryEntity>>

    @Insert
    suspend fun insertMatchHistory(match: MatchHistoryEntity)

    @Query("DELETE FROM match_history")
    suspend fun clearMatchHistory()
}
