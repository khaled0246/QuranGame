package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "domain_stats")
data class DomainStatsEntity(
    @PrimaryKey val domainId: String,
    val bestScore: Int = 0,
    val totalAnswered: Int = 0,
    val totalCorrect: Int = 0,
    val roundsPlayed: Int = 0,
    val bestStreak: Int = 0,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "domain_stage_progress")
data class DomainStageProgressEntity(
    @PrimaryKey val stageKey: String, // "${domainId}_${stageNumber}"
    val domainId: String,
    val stageNumber: Int,
    val starsEarned: Int = 0,
    val bestCorrect: Int = 0,
    val totalQuestions: Int = 10,
    val isCompleted: Boolean = false,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "match_history")
data class MatchHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val modeLabel: String, // "بلوتوث" | "ثنائي" | "فردي"
    val domainId: String,
    val domainTitle: String,
    val playerOneName: String,
    val playerTwoName: String,
    val playerOneScore: Int,
    val playerTwoScore: Int,
    val totalQuestions: Int,
    val playedAtMillis: Long = System.currentTimeMillis()
)
