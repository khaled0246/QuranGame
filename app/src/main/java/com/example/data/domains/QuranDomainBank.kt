package com.example.data.domains

import com.example.data.SurahCatalog
import com.example.data.VerseQuestionBank
import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion
import com.example.model.RevelationType

object QuranDomainBank {

    val questions: List<QuizQuestion> by lazy {
        val list = mutableListOf<QuizQuestion>()
        val surahs = SurahCatalog.allSurahs
        val allNames = surahs.map { it.arabicName }
        val makkiNames = surahs.filter { it.revelationType == RevelationType.MAKKI }.map { it.arabicName }
        val madaniNames = surahs.filter { it.revelationType == RevelationType.MADANI }.map { it.arabicName }

        // 1. Curated verse completion & identification questions
        VerseQuestionBank.curatedQuestions.forEachIndexed { idx, seed ->
            val diff = when {
                seed.levelGroup <= 3 -> QuestionDifficulty.EASY
                seed.levelGroup <= 8 -> QuestionDifficulty.MEDIUM
                else -> QuestionDifficulty.HARD
            }
            DomainQuestionBuilder.makeQuestion(
                id = "qr_cur_$idx",
                domain = QuizDomain.QURAN,
                difficulty = diff,
                categoryLabel = "آيات وسور",
                prompt = seed.prompt,
                verseSnippet = seed.verseSnippet,
                correctOption = seed.correctOption,
                distractorPool = seed.distractors,
                explanation = seed.reference,
                seed = 101 + idx * 17
            )?.let(list::add)
        }

        // 2. All 114 Surahs × 7 distinct verified facts = 790+ questions
        surahs.forEach { s ->
            val baseDiff = when {
                s.number == 1 || s.number >= 93 -> QuestionDifficulty.EASY
                s.number in 67..92 || s.number in 18..20 || s.number == 36 || s.number == 55 || s.number == 56 -> QuestionDifficulty.MEDIUM
                else -> QuestionDifficulty.HARD
            }

            // (a) Opening verse -> Surah name
            DomainQuestionBuilder.makeQuestion(
                id = "qr_open_${s.number}",
                domain = QuizDomain.QURAN,
                difficulty = baseDiff,
                categoryLabel = "مفتتح السورة",
                prompt = "ما اسم السورة التي تبدأ بهذه الآية الكريمة؟",
                verseSnippet = s.openingHint,
                correctOption = s.arabicName,
                distractorPool = allNames,
                explanation = "سورة ${s.arabicName} رقمها ${s.number} وهي ${s.revelationType.arabicLabel}",
                seed = 1000 + s.number * 13
            )?.let(list::add)

            // (b) Surah theme -> Surah name
            DomainQuestionBuilder.makeQuestion(
                id = "qr_theme_${s.number}",
                domain = QuizDomain.QURAN,
                difficulty = baseDiff,
                categoryLabel = "مقاصد السور",
                prompt = "أي سورة في القرآن الكريم محورها: «${s.themeSummary}»؟",
                correctOption = s.arabicName,
                distractorPool = allNames,
                explanation = "سورة ${s.arabicName} (${s.ayahCount} آية، الجزء ${s.juzStart})",
                seed = 2000 + s.number * 19
            )?.let(list::add)

            // (c) Ayah count
            val countOptions = listOf(-4, -3, -2, -1, 1, 2, 3, 4, 5, 6)
                .map { s.ayahCount + it }
                .filter { it >= 3 && it != s.ayahCount }
                .map { "$it آية" }
            DomainQuestionBuilder.makeQuestion(
                id = "qr_cnt_${s.number}",
                domain = QuizDomain.QURAN,
                difficulty = if (s.ayahCount <= 10) QuestionDifficulty.EASY else QuestionDifficulty.HARD,
                categoryLabel = "عدد الآيات",
                prompt = "كم عدد آيات سورة ${s.arabicName}؟",
                correctOption = "${s.ayahCount} آية",
                distractorPool = countOptions,
                explanation = "عدد آيات سورة ${s.arabicName} هو ${s.ayahCount} آية",
                seed = 3000 + s.number * 23
            )?.let(list::add)

            // (d) Makki / Madani identification
            val isMakki = s.revelationType == RevelationType.MAKKI
            DomainQuestionBuilder.makeQuestion(
                id = "qr_rev_${s.number}",
                domain = QuizDomain.QURAN,
                difficulty = if (s.number >= 90 || s.number <= 5) QuestionDifficulty.EASY else QuestionDifficulty.MEDIUM,
                categoryLabel = "مكية ومدنية",
                prompt = if (isMakki) "أي من السور التالية تُعد سورة مكية (${s.ayahCount} آية)؟"
                else "أي من السور التالية تُعد سورة مدنية (${s.ayahCount} آية)؟",
                correctOption = s.arabicName,
                distractorPool = if (isMakki) madaniNames else makkiNames,
                explanation = "سورة ${s.arabicName} سورة ${s.revelationType.arabicLabel} في الجزء ${s.juzStart}",
                seed = 4000 + s.number * 29
            )?.let(list::add)

            // (e) Surah number in Mushaf
            val numPool = (1..114).filter { it != s.number }.map { "رقم $it" }
            DomainQuestionBuilder.makeQuestion(
                id = "qr_num_${s.number}",
                domain = QuizDomain.QURAN,
                difficulty = if (s.number <= 5 || s.number >= 108) QuestionDifficulty.EASY else QuestionDifficulty.HARD,
                categoryLabel = "ترتيب المصحف",
                prompt = "ما هو ترتيب سورة ${s.arabicName} في المصحف الشريف؟",
                correctOption = "رقم ${s.number}",
                distractorPool = numPool,
                explanation = "سورة ${s.arabicName} هي السورة رقم ${s.number} في المصحف",
                seed = 5000 + s.number * 31
            )?.let(list::add)

            // (f) Juz start
            val juzPool = (1..30).filter { it != s.juzStart }.map { "الجزء $it" }
            DomainQuestionBuilder.makeQuestion(
                id = "qr_juz_${s.number}",
                domain = QuizDomain.QURAN,
                difficulty = if (s.juzStart == 30 || s.juzStart == 1) QuestionDifficulty.EASY else QuestionDifficulty.MEDIUM,
                categoryLabel = "الأجزاء القرآنية",
                prompt = "في أي جزء تبدأ سورة ${s.arabicName}؟",
                correctOption = "الجزء ${s.juzStart}",
                distractorPool = juzPool,
                explanation = "تبدأ سورة ${s.arabicName} في الجزء ${s.juzStart}",
                seed = 6000 + s.number * 37
            )?.let(list::add)

            // (g) Next Surah
            if (s.number < 114) {
                val next = SurahCatalog.byNumber(s.number + 1)
                DomainQuestionBuilder.makeQuestion(
                    id = "qr_next_${s.number}",
                    domain = QuizDomain.QURAN,
                    difficulty = if (s.number >= 95 || s.number <= 5) QuestionDifficulty.EASY else QuestionDifficulty.MEDIUM,
                    categoryLabel = "ترتيب السور",
                    prompt = "ما السورة التي تلي سورة ${s.arabicName} مباشرةً في المصحف؟",
                    correctOption = next.arabicName,
                    distractorPool = allNames.filter { it != s.arabicName },
                    explanation = "سورة ${next.arabicName} (${next.number}) تلي سورة ${s.arabicName} (${s.number})",
                    seed = 7000 + s.number * 41
                )?.let(list::add)
            }

            // (h) Previous Surah
            if (s.number > 1) {
                val prev = SurahCatalog.byNumber(s.number - 1)
                DomainQuestionBuilder.makeQuestion(
                    id = "qr_prev_${s.number}",
                    domain = QuizDomain.QURAN,
                    difficulty = if (s.number >= 95 || s.number <= 5) QuestionDifficulty.EASY else QuestionDifficulty.MEDIUM,
                    categoryLabel = "ترتيب السور",
                    prompt = "ما السورة التي تسبق سورة ${s.arabicName} مباشرةً في المصحف؟",
                    correctOption = prev.arabicName,
                    distractorPool = allNames.filter { it != s.arabicName },
                    explanation = "سورة ${prev.arabicName} (${prev.number}) تسبق سورة ${s.arabicName} (${s.number})",
                    seed = 8000 + s.number * 43
                )?.let(list::add)
            }
        }

        DomainQuestionBuilder.finalizeDomain(list)
    }
}
