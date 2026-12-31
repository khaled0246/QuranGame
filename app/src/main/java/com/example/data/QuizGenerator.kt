package com.example.data

import com.example.model.QuestionCategory
import com.example.model.QuizLevel
import com.example.model.QuizQuestion
import com.example.model.QuizStage
import com.example.model.RevelationType
import com.example.model.SurahInfo
import kotlin.random.Random

object QuizGenerator {

    const val TOTAL_LEVELS = 12
    const val STAGES_PER_LEVEL = 10
    const val QUESTIONS_PER_STAGE = 10

    val levels: List<QuizLevel> = listOf(
        QuizLevel(1, "قصار السور", "من سورة الضحى إلى الناس", "السور 93 - 114", "مبتدئ", 93..114),
        QuizLevel(2, "أوائل جزء عمّ", "من سورة النبأ إلى الليل", "السور 78 - 92", "مبتدئ+", 78..92),
        QuizLevel(3, "جزء تبارك", "من سورة الملك إلى المرسلات", "السور 67 - 77", "متوسط 1", 67..77),
        QuizLevel(4, "سور المفصّل", "من سورة الحجرات إلى التحريم", "السور 49 - 66", "متوسط 2", 49..66),
        QuizLevel(5, "الفتح والذاريات", "من سورة ق إلى الفتح والنجم", "السور 46 - 56", "متوسط 3", 46..56),
        QuizLevel(6, "الحواميم السبعة", "من سورة الزمر إلى الجاثية", "السور 39 - 45", "متقدم 1", 39..45),
        QuizLevel(7, "المثاني والأنبياء", "من سورة الأحزاب إلى ص", "السور 33 - 38", "متقدم 2", 33..38),
        QuizLevel(8, "قصص ووصايا", "من سورة القصص إلى السجدة", "السور 28 - 32", "متقدم 3", 28..32),
        QuizLevel(9, "البصائر والنور", "من سورة الحج إلى النمل", "السور 22 - 27", "خبير 1", 22..27),
        QuizLevel(10, "الإسراء والأنبياء", "من سورة النحل إلى الأنبياء", "السور 16 - 21", "خبير 2", 16..21),
        QuizLevel(11, "أمهات القصص", "من سورة الأعراف إلى الحجر", "السور 7 - 15", "متقن 1", 7..15),
        QuizLevel(12, "السبع الطوال", "من سورة الفاتحة إلى الأنعام", "السور 1 - 6", "حافظ متقن", 1..6)
    )

    private val stageTitles: List<String> = listOf(
        "المرحلة ١: أوائل السور",
        "المرحلة ٢: عدد الآيات",
        "المرحلة ٣: مكية أم مدنية",
        "المرحلة ٤: ترتيب المصحف",
        "المرحلة ٥: مقاصد السور",
        "المرحلة ٦: إتمام الآيات",
        "المرحلة ٧: من أي سورة",
        "المرحلة ٨: الأجزاء القرآنية",
        "المرحلة ٩: مراجعة السور",
        "المرحلة ١٠: التحدي الجامع"
    )

    fun getStageTitle(stageNumber: Int): String =
        stageTitles.getOrElse(stageNumber - 1) { "المرحلة $stageNumber" }

    fun getDefaultStagesForLevel(levelId: Int): List<QuizStage> {
        return (1..STAGES_PER_LEVEL).map { stageNum ->
            QuizStage(
                levelId = levelId,
                stageNumber = stageNum,
                title = getStageTitle(stageNum),
                questionCount = QUESTIONS_PER_STAGE,
                isUnlocked = (levelId == 1 && stageNum == 1)
            )
        }
    }

    /**
     * Generates deterministically 10 unique, authentic Quran questions for any (levelId, stageNumber).
     * Guarantees >= 10 questions per stage across all 12 levels x 10 stages (120 stages).
     */
    fun generateStageQuestions(
        levelId: Int,
        stageNumber: Int,
        count: Int = QUESTIONS_PER_STAGE
    ): List<QuizQuestion> {
        val level = levels.find { it.id == levelId } ?: levels.first()
        val seed = levelId * 1009 + stageNumber * 97
        val rng = Random(seed)

        val levelSurahs = level.surahNumbers.map { SurahCatalog.byNumber(it) }
        val pool = mutableListOf<QuizQuestion>()

        // 1. Add all curated verse/theme questions belonging to this level
        val curatedForLevel = VerseQuestionBank.curatedQuestions.filter { it.levelGroup == levelId }
        curatedForLevel.forEach { seedItem ->
            pool.add(buildFromCurated(seedItem, rng))
        }

        // 2. Generate verified Surah metadata questions focused on the level's Surahs
        levelSurahs.forEach { surah ->
            pool.add(buildOpeningWordsQuestion(surah, levelId, rng))
            pool.add(buildAyahCountQuestion(surah, levelId, rng))
            pool.add(buildRevelationTypeQuestion(surah, levelId))
            pool.add(buildThemeQuestion(surah, levelId, rng))
            if (surah.number < 114) {
                pool.add(buildNextSurahOrderQuestion(surah, levelId, rng))
            }
            if (surah.number > 1) {
                pool.add(buildPreviousSurahOrderQuestion(surah, levelId, rng))
            }
            pool.add(buildJuzQuestion(surah, levelId, rng))
        }

        // 3. Also mix in nearby curated questions if needed so every stage has plenty of variety
        val nearbyCurated = VerseQuestionBank.curatedQuestions
            .filter { it.levelGroup != levelId }
            .shuffled(rng)
            .take(6)
            .map { buildFromCurated(it, rng) }

        // Deduplicate by prompt+verseSnippet and select deterministically rotated slice per stage
        val distinctLevelPool = pool.distinctBy { "${it.prompt}|${it.verseSnippet}|${it.reference}" }
            .shuffled(Random(levelId * 7919))

        val selected = mutableListOf<QuizQuestion>()
        val usedKeys = mutableSetOf<String>()

        // Rotate start index by stageNumber so stage 1..10 get distinct slices from the pool
        val startOffset = ((stageNumber - 1) * 5) % distinctLevelPool.size.coerceAtLeast(1)
        for (i in distinctLevelPool.indices) {
            if (selected.size >= count) break
            val candidate = distinctLevelPool[(startOffset + i) % distinctLevelPool.size]
            val key = "${candidate.prompt}|${candidate.verseSnippet}"
            if (usedKeys.add(key)) {
                selected.add(candidate)
            }
        }

        // Fallback fill from nearby curated + global surah questions if a small level range had fewer unique entries
        if (selected.size < count) {
            for (extra in nearbyCurated) {
                if (selected.size >= count) break
                val key = "${extra.prompt}|${extra.verseSnippet}"
                if (usedKeys.add(key)) {
                    selected.add(extra)
                }
            }
        }

        val globalSurahs = SurahCatalog.allSurahs.shuffled(rng)
        var idx = 0
        while (selected.size < count && idx < globalSurahs.size) {
            val s = globalSurahs[idx++]
            val extraQ = buildOpeningWordsQuestion(s, levelId, rng)
            val key = "${extraQ.prompt}|${extraQ.verseSnippet}"
            if (usedKeys.add(key)) {
                selected.add(extraQ)
            }
        }

        return selected.take(count)
    }

    private fun buildFromCurated(seed: CuratedQuestionSeed, rng: Random): QuizQuestion {
        val allOptions = (listOf(seed.correctOption) + seed.distractors).shuffled(rng)
        return QuizQuestion(
            id = seed.id,
            levelId = seed.levelGroup,
            category = seed.category,
            prompt = seed.prompt,
            verseSnippet = seed.verseSnippet,
            options = allOptions,
            correctIndex = allOptions.indexOf(seed.correctOption),
            hint = seed.hint,
            reference = seed.reference
        )
    }

    private fun buildOpeningWordsQuestion(
        surah: SurahInfo,
        levelId: Int,
        rng: Random
    ): QuizQuestion {
        val distractors = SurahCatalog.allSurahs
            .filter { it.number != surah.number }
            .shuffled(rng)
            .take(3)
            .map { it.arabicName }
        val options = (listOf(surah.arabicName) + distractors).shuffled(rng)
        return QuizQuestion(
            id = "open_${surah.number}",
            levelId = levelId,
            category = QuestionCategory.OPENING_WORDS,
            prompt = "ما اسم السورة التي تبدأ بهذه الآية الكريمة؟",
            verseSnippet = surah.openingHint,
            options = options,
            correctIndex = options.indexOf(surah.arabicName),
            hint = "سورة ${surah.revelationType.arabicLabel} في الجزء ${surah.juzStart} وعدد آياتها ${surah.ayahCount}",
            reference = "سورة ${surah.arabicName} (رقم ${surah.number})"
        )
    }

    private fun buildAyahCountQuestion(
        surah: SurahInfo,
        levelId: Int,
        rng: Random
    ): QuizQuestion {
        val correct = "${surah.ayahCount} آية"
        val offsets = listOf(-3, -2, -1, 1, 2, 3, 4, 5, -4, 6).shuffled(rng)
        val distractorCounts = mutableSetOf<Int>()
        for (off in offsets) {
            val candidate = surah.ayahCount + off
            if (candidate >= 3 && candidate != surah.ayahCount) {
                distractorCounts.add(candidate)
            }
            if (distractorCounts.size == 3) break
        }
        val options = (listOf(correct) + distractorCounts.map { "$it آية" }).shuffled(rng)
        return QuizQuestion(
            id = "count_${surah.number}",
            levelId = levelId,
            category = QuestionCategory.SURAH_INFO,
            prompt = "كم عدد آيات سورة ${surah.arabicName}؟",
            verseSnippet = null,
            options = options,
            correctIndex = options.indexOf(correct),
            hint = "تقع في الجزء ${surah.juzStart} وهي سورة ${surah.revelationType.arabicLabel}",
            reference = "سورة ${surah.arabicName}: ${surah.ayahCount} آية"
        )
    }

    private fun buildRevelationTypeQuestion(surah: SurahInfo, levelId: Int): QuizQuestion {
        val correct = surah.revelationType.arabicLabel
        val options = listOf(
            RevelationType.MAKKI.arabicLabel,
            RevelationType.MADANI.arabicLabel,
            "مختلف فيها تماماً",
            "نزلت قبل الهجرة وبعدها بالتساوي"
        ).take(2) + listOf("غير ذلك", "سورة مزدوجة الاسم") // Wait: for Makki/Madani, let's make 4 clean Surah-based options!
        // Better: "أي من السور التالية سورة مكية/مدنية؟" OR 4-option question for revelation + order!
        val sameType = SurahCatalog.allSurahs
            .filter { it.revelationType == surah.revelationType && it.number != surah.number }
        val otherType = SurahCatalog.allSurahs
            .filter { it.revelationType != surah.revelationType }
        val targetIsMakki = surah.revelationType == RevelationType.MAKKI
        val promptText = if (targetIsMakki) {
            "أي من السور التالية سورة مكية؟"
        } else {
            "أي من السور التالية سورة مدنية؟"
        }
        val threeOther = otherType.shuffled(Random(surah.number * 31)).take(3).map { it.arabicName }
        val opts = (listOf(surah.arabicName) + threeOther).shuffled(Random(surah.number * 17))
        return QuizQuestion(
            id = "rev_${surah.number}_${sameType.size}",
            levelId = levelId,
            category = QuestionCategory.SURAH_INFO,
            prompt = promptText,
            verseSnippet = null,
            options = opts,
            correctIndex = opts.indexOf(surah.arabicName),
            hint = "تبدأ بـ: ${surah.openingHint}",
            reference = "سورة ${surah.arabicName} (${correct})"
        )
    }

    private fun buildThemeQuestion(
        surah: SurahInfo,
        levelId: Int,
        rng: Random
    ): QuizQuestion {
        val distractors = SurahCatalog.allSurahs
            .filter { it.number != surah.number }
            .shuffled(rng)
            .take(3)
            .map { it.arabicName }
        val options = (listOf(surah.arabicName) + distractors).shuffled(rng)
        return QuizQuestion(
            id = "theme_${surah.number}",
            levelId = levelId,
            category = QuestionCategory.MEANINGS_THEMES,
            prompt = "أي سورة يصفها هذا المقصد القرآني: «${surah.themeSummary}»؟",
            verseSnippet = null,
            options = options,
            correctIndex = options.indexOf(surah.arabicName),
            hint = "سورة ${surah.revelationType.arabicLabel} عدد آياتها ${surah.ayahCount}",
            reference = "سورة ${surah.arabicName}"
        )
    }

    private fun buildNextSurahOrderQuestion(
        surah: SurahInfo,
        levelId: Int,
        rng: Random
    ): QuizQuestion {
        val nextSurah = SurahCatalog.byNumber(surah.number + 1)
        val distractors = SurahCatalog.allSurahs
            .filter { it.number != nextSurah.number && it.number != surah.number }
            .shuffled(rng)
            .take(3)
            .map { it.arabicName }
        val options = (listOf(nextSurah.arabicName) + distractors).shuffled(rng)
        return QuizQuestion(
            id = "next_${surah.number}",
            levelId = levelId,
            category = QuestionCategory.SURAH_ORDER,
            prompt = "ما السورة التي تلي سورة ${surah.arabicName} مباشرةً في ترتيب المصحف؟",
            verseSnippet = null,
            options = options,
            correctIndex = options.indexOf(nextSurah.arabicName),
            hint = "ترتيبها في المصحف رقم ${nextSurah.number}",
            reference = "سورة ${surah.arabicName} (${surah.number}) ← سورة ${nextSurah.arabicName} (${nextSurah.number})"
        )
    }

    private fun buildPreviousSurahOrderQuestion(
        surah: SurahInfo,
        levelId: Int,
        rng: Random
    ): QuizQuestion {
        val prevSurah = SurahCatalog.byNumber(surah.number - 1)
        val distractors = SurahCatalog.allSurahs
            .filter { it.number != prevSurah.number && it.number != surah.number }
            .shuffled(rng)
            .take(3)
            .map { it.arabicName }
        val options = (listOf(prevSurah.arabicName) + distractors).shuffled(rng)
        return QuizQuestion(
            id = "prev_${surah.number}",
            levelId = levelId,
            category = QuestionCategory.SURAH_ORDER,
            prompt = "ما السورة التي تسبق سورة ${surah.arabicName} مباشرةً في المصحف؟",
            verseSnippet = null,
            options = options,
            correctIndex = options.indexOf(prevSurah.arabicName),
            hint = "ترتيبها في المصحف رقم ${prevSurah.number}",
            reference = "سورة ${prevSurah.arabicName} (${prevSurah.number}) ← سورة ${surah.arabicName} (${surah.number})"
        )
    }

    private fun buildJuzQuestion(
        surah: SurahInfo,
        levelId: Int,
        rng: Random
    ): QuizQuestion {
        val correct = "الجزء ${surah.juzStart}"
        val candidateJuz = ((1..30).filter { it != surah.juzStart }).shuffled(rng).take(3)
        val options = (listOf(correct) + candidateJuz.map { "الجزء $it" }).shuffled(rng)
        return QuizQuestion(
            id = "juz_${surah.number}",
            levelId = levelId,
            category = QuestionCategory.SURAH_INFO,
            prompt = "في أي جزء تبدأ سورة ${surah.arabicName}؟",
            verseSnippet = null,
            options = options,
            correctIndex = options.indexOf(correct),
            hint = "ترتيب السورة في المصحف هو ${surah.number}",
            reference = "سورة ${surah.arabicName} - الجزء ${surah.juzStart}"
        )
    }
}
