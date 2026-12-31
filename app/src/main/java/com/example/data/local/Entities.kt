package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "stage_progress")
data class StageProgressEntity(
    @PrimaryKey val stageKey: String, // e.g. "1_1" for level 1 stage 1
    val levelId: Int,
    val stageNumber: Int,
    val bestScore: Int,
    val starsEarned: Int, // 0..3
    val isCompleted: Boolean,
    val isUnlocked: Boolean,
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "match_history")
data class MatchHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val modeLabel: String, // "بلوتوث" | "ثنائي محلي" | "فردي"
    val levelId: Int,
    val stageNumber: Int,
    val playerOneName: String,
    val playerTwoName: String,
    val playerOneScore: Int,
    val playerTwoScore: Int,
    val totalQuestions: Int,
    val playedAtMillis: Long = System.currentTimeMillis()
)
