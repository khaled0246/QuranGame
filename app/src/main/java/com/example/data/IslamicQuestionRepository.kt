package com.example.data

import com.example.data.domains.AqeedahDomainBank
import com.example.data.domains.FiqhDomainBank
import com.example.data.domains.HadithDomainBank
import com.example.data.domains.HistoryDomainBank
import com.example.data.domains.MannersDomainBank
import com.example.data.domains.ProphetsDomainBank
import com.example.data.domains.QuranDomainBank
import com.example.data.domains.SeerahDomainBank
import com.example.data.domains.TafsirDomainBank
import com.example.data.domains.TajweedDomainBank
import com.example.model.DomainStageSummary
import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion
import kotlin.random.Random

/**
 * 100% offline question bank aggregator across 10 core Islamic domains (6,002 unique questions).
 * Supports BOTH:
 * 1. Sequential non-overlapping stages covering 100% of every domain's questions
 *    (10 questions per stage -> 50 to 99 stages per domain, ~601 stages total!).
 * 2. Fresh randomized progressive rounds for ALL_MIXED and 2-player buzzer duels.
 */
object IslamicQuestionRepository {

    const val QUESTIONS_PER_STAGE = 10

    private val stagesCache = mutableMapOf<QuizDomain, List<List<QuizQuestion>>>()

    fun questionsForDomain(domain: QuizDomain): List<QuizQuestion> {
        return when (domain) {
            QuizDomain.QURAN -> QuranDomainBank.questions
            QuizDomain.TAFSIR -> TafsirDomainBank.questions
            QuizDomain.FIQH -> FiqhDomainBank.questions
            QuizDomain.TAJWEED -> TajweedDomainBank.questions
            QuizDomain.SEERAH -> SeerahDomainBank.questions
            QuizDomain.HADITH -> HadithDomainBank.questions
            QuizDomain.AQEEDAH -> AqeedahDomainBank.questions
            QuizDomain.PROPHETS -> ProphetsDomainBank.questions
            QuizDomain.HISTORY -> HistoryDomainBank.questions
            QuizDomain.MANNERS_ADHKAR -> MannersDomainBank.questions
            QuizDomain.ALL_MIXED -> allQuestions()
        }
    }

    fun allQuestions(): List<QuizQuestion> {
        return QuizDomain.coreDomains.flatMap { questionsForDomain(it) }
    }

    fun questionCountForDomain(domain: QuizDomain): Int = questionsForDomain(domain).size

    fun totalQuestionCount(): Int =
        QuizDomain.coreDomains.sumOf { questionsForDomain(it).size }

    /**
     * Deterministically partitions ALL questions in a domain into sequential, non-overlapping stages.
     * Ordered EASY -> MEDIUM -> HARD so players progress naturally through every question in the domain!
     */
    @Synchronized
    fun getDomainStagePartitions(domain: QuizDomain): List<List<QuizQuestion>> {
        stagesCache[domain]?.let { return it }

        val raw = questionsForDomain(domain)
        val rng = Random(domain.ordinal * 7919L + 1337L)

        // Shuffle inside each difficulty tier deterministically so topics mix richly inside every stage
        val ordered = buildList {
            addAll(raw.filter { it.difficulty == QuestionDifficulty.EASY }.shuffled(rng))
            addAll(raw.filter { it.difficulty == QuestionDifficulty.MEDIUM }.shuffled(rng))
            addAll(raw.filter { it.difficulty == QuestionDifficulty.HARD }.shuffled(rng))
        }

        val rawChunks = ordered.chunked(QUESTIONS_PER_STAGE).toMutableList()
        // Avoid an awkwardly tiny final stage (< 5 questions) by merging into the previous stage
        if (rawChunks.size >= 2 && rawChunks.last().size < 5) {
            val tail = rawChunks.removeAt(rawChunks.lastIndex)
            val prev = rawChunks.removeAt(rawChunks.lastIndex)
            rawChunks.add(prev + tail)
        }

        val result = rawChunks.map { it.toList() }
        stagesCache[domain] = result
        return result
    }

    fun stageCountForDomain(domain: QuizDomain): Int {
        return if (domain == QuizDomain.ALL_MIXED) {
            QuizDomain.coreDomains.sumOf { getDomainStagePartitions(it).size }
        } else {
            getDomainStagePartitions(domain).size
        }
    }

    fun getStageMetadata(domain: QuizDomain): List<DomainStageSummary> {
        return getDomainStagePartitions(domain).mapIndexed { index, qs ->
            val dominantDiff = qs.groupingBy { it.difficulty }.eachCount()
                .maxByOrNull { it.value }?.key ?: QuestionDifficulty.EASY
            DomainStageSummary(
                domain = domain,
                stageNumber = index + 1,
                questionCount = qs.size,
                difficulty = dominantDiff
            )
        }
    }

    /**
     * Returns the exact questions belonging to [stageNumber] (1-based) of [domain],
     * with freshly shuffled options and slightly randomized question order so replays feel fresh.
     */
    fun getQuestionsForStage(
        domain: QuizDomain,
        stageNumber: Int,
        seed: Long = System.nanoTime()
    ): List<QuizQuestion> {
        val partitions = getDomainStagePartitions(domain)
        val stageQuestions = partitions.getOrNull(stageNumber - 1) ?: return emptyList()
        val rng = Random(seed)
        return stageQuestions
            .sortedBy { it.difficulty.rank }
            .shuffled(rng)
            .sortedBy { it.difficulty.rank }
            .map { q ->
                val correctText = q.options[q.correctIndex]
                val shuffledOpts = q.options.shuffled(rng)
                q.copy(
                    options = shuffledOpts,
                    correctIndex = shuffledOpts.indexOf(correctText)
                )
            }
    }

    /**
     * Generates a fresh randomized, non-repeating list of questions ordered progressively:
     * EASY -> MEDIUM -> HARD (used for Duels & ALL_MIXED quick challenge).
     */
    fun generateProgressiveRound(
        domain: QuizDomain,
        count: Int,
        excludedIds: Set<String> = emptySet(),
        seed: Long = System.nanoTime()
    ): List<QuizQuestion> {
        val rng = Random(seed)
        val rawPool = questionsForDomain(domain)
        val available = rawPool.filter { it.id !in excludedIds }
        val pool = if (available.size >= count) available else rawPool

        val easy = pool.filter { it.difficulty == QuestionDifficulty.EASY }.shuffled(rng)
        val medium = pool.filter { it.difficulty == QuestionDifficulty.MEDIUM }.shuffled(rng)
        val hard = pool.filter { it.difficulty == QuestionDifficulty.HARD }.shuffled(rng)

        val targetEasy = (count * 0.35).toInt().coerceAtLeast(1)
        val targetHard = (count * 0.25).toInt().coerceAtLeast(1)
        val targetMedium = (count - targetEasy - targetHard).coerceAtLeast(1)

        val usedIds = mutableSetOf<String>()
        val easyPicked = easy.take(targetEasy).onEach { usedIds.add(it.id) }
        val medPicked = medium.filter { it.id !in usedIds }.take(targetMedium).onEach { usedIds.add(it.id) }
        val hardPicked = hard.filter { it.id !in usedIds }.take(targetHard).onEach { usedIds.add(it.id) }

        val combined = mutableListOf<QuizQuestion>()
        combined.addAll(easyPicked)
        combined.addAll(medPicked)
        combined.addAll(hardPicked)

        if (combined.size < count) {
            val leftovers = pool.filter { it.id !in usedIds }
                .shuffled(rng)
                .take(count - combined.size)
            combined.addAll(leftovers)
        }

        val ordered = combined.take(count).sortedBy { it.difficulty.rank }

        return ordered.map { q ->
            val correctText = q.options[q.correctIndex]
            val shuffledOpts = q.options.shuffled(rng)
            q.copy(
                options = shuffledOpts,
                correctIndex = shuffledOpts.indexOf(correctText)
            )
        }
    }
}
