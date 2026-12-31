package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizDao {
    @Query("SELECT * FROM domain_stats")
    fun observeAllDomainStats(): Flow<List<DomainStatsEntity>>

    @Query("SELECT * FROM domain_stats WHERE domainId = :domainId LIMIT 1")
    suspend fun getDomainStats(domainId: String): DomainStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDomainStats(stats: DomainStatsEntity)

    @Query("SELECT * FROM domain_stage_progress")
    fun observeAllStageProgress(): Flow<List<DomainStageProgressEntity>>

    @Query("SELECT * FROM domain_stage_progress WHERE stageKey = :stageKey LIMIT 1")
    suspend fun getStageProgress(stageKey: String): DomainStageProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStageProgress(progress: DomainStageProgressEntity)

    @Query("SELECT * FROM match_history ORDER BY playedAtMillis DESC LIMIT 40")
    fun observeMatchHistory(): Flow<List<MatchHistoryEntity>>

    @Insert
    suspend fun insertMatchHistory(match: MatchHistoryEntity)

    @Query("DELETE FROM match_history")
    suspend fun clearMatchHistory()
}
