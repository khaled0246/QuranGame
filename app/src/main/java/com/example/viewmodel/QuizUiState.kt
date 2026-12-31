package com.example.viewmodel

import com.example.data.QuizGenerator
import com.example.data.local.MatchHistoryEntity
import com.example.data.local.UserSettings
import com.example.model.DuelPhase
import com.example.model.GameMode
import com.example.model.LifelineType
import com.example.model.QuizLevel
import com.example.model.QuizQuestion
import com.example.model.QuizStage
import com.example.model.SurahInfo

enum class EncyclopediaFilter(val arabicLabel: String) {
    ALL("الكل (114)"),
    MAKKI("مكية"),
    MADANI("مدنية")
}

data class ActiveQuizState(
    val mode: GameMode = GameMode.SOLO,
    val levelId: Int = 1,
    val stageNumber: Int = 1,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val phase: DuelPhase = DuelPhase.BUZZER_OPEN,
    val secondsRemaining: Int = 15,
    val maxSecondsForPhase: Int = 15,
    // Player scores & names
    val playerOneName: String = "المتسابق",
    val playerTwoName: String = "المنافس",
    val playerOneScore: Int = 0,
    val playerTwoScore: Int = 0,
    val playerOneStreak: Int = 0,
    val playerTwoStreak: Int = 0,
    val playerOneCorrectCount: Int = 0,
    val playerTwoCorrectCount: Int = 0,
    // Buzzer & turn arbitration
    val localIsPlayerOne: Boolean = true,
    val activeBuzzerPlayer: Int? = null, // 1 = PlayerOne (Host), 2 = PlayerTwo (Guest)
    val isWaitingBuzzerAck: Boolean = false,
    val disabledOptionIndices: Set<Int> = emptySet(),
    val selectedOptionIndex: Int? = null,
    val lastRoundWinnerPlayer: Int? = null, // 1, 2, or null
    val lastRoundMessage: String = "",
    // Solo lifelines & hint
    val usedLifelines: Set<LifelineType> = emptySet(),
    val activeHintText: String? = null,
    val isFinished: Boolean = false
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentIndex)
}

data class HomeOverviewState(
    val levels: List<QuizLevel> = QuizGenerator.levels,
    val stagesByLevel: Map<Int, List<QuizStage>> = emptyMap(),
    val totalStars: Int = 0,
    val maxStars: Int = QuizGenerator.TOTAL_LEVELS * QuizGenerator.STAGES_PER_LEVEL * 3,
    val completedStagesCount: Int = 0,
    val totalStagesCount: Int = QuizGenerator.TOTAL_LEVELS * QuizGenerator.STAGES_PER_LEVEL,
    val settings: UserSettings = UserSettings(),
    val matchHistory: List<MatchHistoryEntity> = emptyList(),
    val filteredSurahs: List<SurahInfo> = emptyList(),
    val encyclopediaQuery: String = "",
    val encyclopediaFilter: EncyclopediaFilter = EncyclopediaFilter.ALL
)
