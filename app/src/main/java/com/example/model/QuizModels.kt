package com.example.model

enum class QuestionDifficulty(val arabicLabel: String, val rank: Int) {
    EASY("سهل", 1),
    MEDIUM("متوسط", 2),
    HARD("صعب", 3)
}

enum class QuizDomain(
    val id: String,
    val arabicTitle: String,
    val shortTitle: String,
    val subtitle: String,
    val iconKey: String,
    val colorHex: Long
) {
    ALL_MIXED(
        id = "mixed",
        arabicTitle = "التحدي الشامل",
        shortTitle = "شامل",
        subtitle = "مزيج عشوائي من كل المجالات الدينية",
        iconKey = "auto_awesome",
        colorHex = 0xFFB87D14
    ),
    QURAN(
        id = "quran",
        arabicTitle = "القرآن الكريم",
        shortTitle = "القرآن",
        subtitle = "سور وآيات وترتيب المصحف والأجزاء",
        iconKey = "menu_book",
        colorHex = 0xFF0D6B4F
    ),
    TAFSIR(
        id = "tafsir",
        arabicTitle = "التفسير والمعاني",
        shortTitle = "التفسير",
        subtitle = "معاني الكلمات القرآنية ومواضعها",
        iconKey = "lightbulb",
        colorHex = 0xFF1A6E7A
    ),
    FIQH(
        id = "fiqh",
        arabicTitle = "الفقه والعبادات",
        shortTitle = "الفقه",
        subtitle = "الطهارة والصلاة والزكاة والصوم والحج",
        iconKey = "balance",
        colorHex = 0xFF2B59A2
    ),
    TAJWEED(
        id = "tajweed",
        arabicTitle = "أحكام التجويد",
        shortTitle = "التجويد",
        subtitle = "النون والميم والمدود ومخارج الحروف",
        iconKey = "graphic_eq",
        colorHex = 0xFF0E7C66
    ),
    SEERAH(
        id = "seerah",
        arabicTitle = "السيرة النبوية",
        shortTitle = "السيرة",
        subtitle = "حياة النبي ﷺ والغزوات والأحداث",
        iconKey = "mosque",
        colorHex = 0xFF9C6B19
    ),
    HADITH(
        id = "hadith",
        arabicTitle = "الحديث وعلومه",
        shortTitle = "الحديث",
        subtitle = "مصطلح الحديث والرواة ودواوين السنة",
        iconKey = "article",
        colorHex = 0xFF4A5899
    ),
    AQEEDAH(
        id = "aqeedah",
        arabicTitle = "العقيدة والتوحيد",
        shortTitle = "العقيدة",
        subtitle = "الأسماء الحسنى وأركان الإيمان والكتب",
        iconKey = "verified",
        colorHex = 0xFF0B5D4A
    ),
    PROPHETS(
        id = "prophets",
        arabicTitle = "الأنبياء والرسل",
        shortTitle = "الأنبياء",
        subtitle = "ألقاب الأنبياء ومعجزاتهم وقصصهم",
        iconKey = "auto_stories",
        colorHex = 0xFF7B5A28
    ),
    HISTORY(
        id = "history",
        arabicTitle = "الصحابة والتاريخ",
        shortTitle = "التاريخ",
        subtitle = "الصحابة والخلفاء والعلماء والفتوحات",
        iconKey = "history_edu",
        colorHex = 0xFF395B64
    ),
    MANNERS_ADHKAR(
        id = "manners",
        arabicTitle = "الآداب والأذكار",
        shortTitle = "الأذكار",
        subtitle = "الأذكار اليومية والأخلاق والسنن",
        iconKey = "favorite",
        colorHex = 0xFF28735F
    );

    companion object {
        val coreDomains: List<QuizDomain> = entries.filter { it != ALL_MIXED }
        fun fromId(id: String): QuizDomain = entries.find { it.id == id } ?: QURAN
    }
}

data class QuizQuestion(
    val id: String,
    val domain: QuizDomain,
    val difficulty: QuestionDifficulty,
    val categoryLabel: String,
    val prompt: String,
    val verseSnippet: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

enum class GameMode {
    SOLO,
    BLUETOOTH_DUEL,
    LOCAL_TWO_PLAYER
}

enum class DuelPhase {
    BUZZER_OPEN,         // Both see question + buzzer button, options hidden
    BUZZER_LOCKED,       // First player pressed -> sees options only; opponent locked
    STEAL_BUZZER_OPEN,   // First player wrong/timeout (-1 pt) -> 5s steal buzzer window for opponent
    STEAL_ANSWER_LOCKED, // Opponent pressed within 5s -> answers for +1 or -1 penalty
    ROUND_FEEDBACK,      // Shows correct answer & explanation briefly before next question
    MATCH_FINISHED
}

enum class LifelineType(val arabicName: String) {
    FIFTY_FIFTY("حذف إجابتين"),
    HINT("تلميح"),
    EXTRA_TIME("وقت إضافي")
}

data class DomainStageSummary(
    val domain: QuizDomain,
    val stageNumber: Int,
    val questionCount: Int,
    val difficulty: QuestionDifficulty,
    val starsEarned: Int = 0,
    val bestCorrect: Int = 0,
    val isCompleted: Boolean = false,
    val isUnlocked: Boolean = false
)

