package com.example.model

enum class QuestionCategory(val arabicLabel: String) {
    COMPLETE_AYAH("أكمل الآية"),
    WHICH_SURAH("في أي سورة وردت؟"),
    SURAH_INFO("معلومات السور"),
    SURAH_ORDER("ترتيب المصحف"),
    OPENING_WORDS("مفتتح السورة"),
    MEANINGS_THEMES("معاني ومقاصد")
}

data class QuizQuestion(
    val id: String,
    val levelId: Int,
    val category: QuestionCategory,
    val prompt: String,
    val verseSnippet: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val hint: String,
    val reference: String
)

data class QuizLevel(
    val id: Int,
    val title: String,
    val subtitle: String,
    val surahRangeLabel: String,
    val difficultyLabel: String,
    val surahNumbers: IntRange,
    val stageCount: Int = 10
)

data class QuizStage(
    val levelId: Int,
    val stageNumber: Int,
    val title: String,
    val questionCount: Int = 10,
    val starsEarned: Int = 0,
    val bestScore: Int = 0,
    val isUnlocked: Boolean = false,
    val isCompleted: Boolean = false
)

enum class GameMode {
    SOLO,
    BLUETOOTH_DUEL,
    LOCAL_TWO_PLAYER
}

enum class DuelPhase {
    WAITING_TO_START,
    COUNTDOWN_READY,
    BUZZER_OPEN,       // Both players see question + giant buzzer button
    BUZZER_LOCKED,     // One player pressed first; winner sees 4 options, loser waits
    STEAL_OPPORTUNITY, // First player missed/timed out; opponent gets chance to steal
    ROUND_FEEDBACK,    // Brief reveal of correct answer + points before next question
    MATCH_FINISHED
}

enum class LifelineType(val arabicName: String) {
    FIFTY_FIFTY("حذف إجابتين"),
    HINT("تلميح"),
    EXTRA_TIME("وقت إضافي")
}
