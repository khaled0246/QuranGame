package com.example.data.domains

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion
import kotlin.random.Random

/**
 * Shared helper ensuring every generated question has:
 * - exactly 4 distinct options
 * - valid correctIndex in 0..3
 * - unique question ID and prompt
 */
object DomainQuestionBuilder {

    fun makeQuestion(
        id: String,
        domain: QuizDomain,
        difficulty: QuestionDifficulty,
        categoryLabel: String,
        prompt: String,
        correctOption: String,
        distractorPool: List<String>,
        explanation: String,
        verseSnippet: String? = null,
        seed: Int = id.hashCode()
    ): QuizQuestion? {
        val cleanCorrect = correctOption.trim()
        if (cleanCorrect.isEmpty()) return null
        val rng = Random(seed)
        val distractors = distractorPool
            .map { it.trim() }
            .filter { it.isNotEmpty() && it != cleanCorrect }
            .distinct()
            .shuffled(rng)
            .take(3)
        if (distractors.size < 3) return null
        val options = (listOf(cleanCorrect) + distractors).shuffled(rng)
        return QuizQuestion(
            id = id,
            domain = domain,
            difficulty = difficulty,
            categoryLabel = categoryLabel,
            prompt = prompt,
            verseSnippet = verseSnippet,
            options = options,
            correctIndex = options.indexOf(cleanCorrect),
            explanation = explanation
        )
    }

    /**
     * Ensures a list has no duplicate prompts within the domain.
     */
    fun finalizeDomain(items: List<QuizQuestion>): List<QuizQuestion> {
        val seenIds = mutableSetOf<String>()
        val seenPrompts = mutableSetOf<String>()
        return items.filter { q ->
            val promptKey = "${q.prompt}|${q.verseSnippet.orEmpty()}"
            q.options.size == 4 &&
                q.options.distinct().size == 4 &&
                q.correctIndex in 0..3 &&
                seenIds.add(q.id) &&
                seenPrompts.add(promptKey)
        }
    }
}
