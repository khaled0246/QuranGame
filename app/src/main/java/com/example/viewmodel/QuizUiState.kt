package com.example.viewmodel

import com.example.data.local.DomainStatsEntity
import com.example.data.local.MatchHistoryEntity
import com.example.data.local.UserSettings
import com.example.model.DomainStageSummary
import com.example.model.DuelPhase
import com.example.model.GameMode
import com.example.model.LifelineType
import com.example.model.QuizDomain
import com.example.model.QuizQuestion

data class ActiveQuizState(
    val mode: GameMode = GameMode.SOLO,
    val domain: QuizDomain = QuizDomain.ALL_MIXED,
    val stageNumber: Int? = null,        // 1-based stage inside a domain (null for ALL_MIXED or duels)
    val totalStagesInDomain: Int = 0,
    val earnedStars: Int = 0,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val phase: DuelPhase = DuelPhase.BUZZER_OPEN,
    val secondsRemaining: Int = 15,
    val maxSecondsForPhase: Int = 15,
    // Player scores & names (duel scores can be negative due to -1 wrong penalty)
    val playerOneName: String = "اللاعب الأول",
    val playerTwoName: String = "اللاعب الثاني",
    val playerOneScore: Int = 0,
    val playerTwoScore: Int = 0,
    val playerOneStreak: Int = 0,
    val playerTwoStreak: Int = 0,
    val playerOneMaxStreak: Int = 0,
    val playerOneCorrectCount: Int = 0,
    val playerTwoCorrectCount: Int = 0,
    // Buzzer & steal arbitration
    val localIsPlayerOne: Boolean = true,
    val activeBuzzerPlayer: Int? = null,
    val lastPenalizedPlayer: Int? = null,
    val isWaitingBuzzerAck: Boolean = false,
    val disabledOptionIndices: Set<Int> = emptySet(),
    val selectedOptionIndex: Int? = null,
    val lastRoundWinnerPlayer: Int? = null,
    val lastRoundMessage: String = "",
    // Solo lifelines & hint
    val usedLifelines: Set<LifelineType> = emptySet(),
    val activeHintText: String? = null,
    val isFinished: Boolean = false
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)

    val hasNextStage: Boolean
        get() = mode == GameMode.SOLO && stageNumber != null && stageNumber < totalStagesInDomain
}

data class HomeOverviewState(
    val domainCounts: Map<QuizDomain, Int> = emptyMap(),
    val domainStageCounts: Map<QuizDomain, Int> = emptyMap(),
    val stagesByDomain: Map<QuizDomain, List<DomainStageSummary>> = emptyMap(),
    val completedStagesByDomain: Map<QuizDomain, Int> = emptyMap(),
    val earnedStarsByDomain: Map<QuizDomain, Int> = emptyMap(),
    val totalQuestionsCount: Int = 0,
    val totalStagesAll: Int = 0,
    val totalCompletedStagesAll: Int = 0,
    val totalEarnedStarsAll: Int = 0,
    val domainStatsById: Map<String, DomainStatsEntity> = emptyMap(),
    val totalRoundsPlayed: Int = 0,
    val totalAnsweredAll: Int = 0,
    val totalCorrectAll: Int = 0,
    val settings: UserSettings = UserSettings(),
    val matchHistory: List<MatchHistoryEntity> = emptyList()
)
