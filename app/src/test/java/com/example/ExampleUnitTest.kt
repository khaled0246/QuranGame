package com.example

import com.example.data.IslamicQuestionRepository
import com.example.model.QuizDomain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun allTenDomainsHaveAtLeast500UniqueValidQuestions() {
        val coreDomains = QuizDomain.coreDomains
        assertTrue("Expected at least 10 core Islamic domains", coreDomains.size >= 10)

        val shortages = mutableListOf<String>()
        var grandTotal = 0

        for (domain in coreDomains) {
            val questions = IslamicQuestionRepository.questionsForDomain(domain)
            grandTotal += questions.size
            println("DOMAIN_COUNT ${domain.id} (${domain.arabicTitle}) = ${questions.size}")

            if (questions.size < 500) {
                shortages.add("${domain.id}=${questions.size}")
            }

            val ids = mutableSetOf<String>()
            val promptKeys = mutableSetOf<String>()
            for (q in questions) {
                assertTrue("Duplicate ID in ${domain.id}: ${q.id}", ids.add(q.id))
                val key = "${q.prompt.trim()}|${q.verseSnippet?.trim().orEmpty()}"
                assertTrue("Duplicate prompt in ${domain.id}: $key", promptKeys.add(key))
                assertEquals("Expected 4 options for ${q.id}", 4, q.options.size)
                assertEquals("Expected 4 distinct options for ${q.id}: ${q.options}", 4, q.options.toSet().size)
                assertTrue("Invalid correctIndex for ${q.id}", q.correctIndex in 0..3)
                assertTrue("Blank option for ${q.id}", q.options.all { it.isNotBlank() })
            }
        }

        println("GRAND_TOTAL_QUESTIONS = $grandTotal")
        assertTrue("Domains below 500 unique questions: $shortages", shortages.isEmpty())
    }

    @Test
    fun allDomainStagesCoverEveryQuestionWithZeroOverlap() {
        var totalStages = 0
        for (domain in QuizDomain.coreDomains) {
            val allQuestions = IslamicQuestionRepository.questionsForDomain(domain)
            val partitions = IslamicQuestionRepository.getDomainStagePartitions(domain)
            totalStages += partitions.size
            println("STAGE_COUNT ${domain.id} = ${partitions.size} stages covering ${allQuestions.size} questions")

            assertTrue("Expected >= 45 stages for ${domain.id}", partitions.size >= 45)
            val seenIds = mutableSetOf<String>()
            for (stage in partitions) {
                assertTrue("Stage too small in ${domain.id}: ${stage.size}", stage.size >= 5)
                for (q in stage) {
                    assertTrue("Duplicate question across stages in ${domain.id}: ${q.id}", seenIds.add(q.id))
                }
            }
            assertEquals(
                "Stages must cover 100% of questions in ${domain.id}",
                allQuestions.size,
                seenIds.size
            )
            // Verify stage 1 returns valid shuffled options
            val s1 = IslamicQuestionRepository.getQuestionsForStage(domain, 1, seed = 42L)
            assertEquals(partitions.first().size, s1.size)
            assertTrue(s1.all { it.correctIndex in 0..3 && it.options.toSet().size == 4 })
        }
        println("GRAND_TOTAL_STAGES = $totalStages")
        assertTrue("Expected >= 550 total stages across all domains", totalStages >= 550)
    }

    @Test
    fun progressiveRoundIsRandomNonRepeatingAndOrderedByDifficulty() {
        for (domain in listOf(QuizDomain.ALL_MIXED) + QuizDomain.coreDomains) {
            val round1 = IslamicQuestionRepository.generateProgressiveRound(
                domain = domain,
                count = 20,
                seed = 1001L
            )
            assertEquals("Round size mismatch for ${domain.id}", 20, round1.size)
            assertEquals("Duplicates in round1 for ${domain.id}", 20, round1.map { it.id }.toSet().size)

            for (i in 1 until round1.size) {
                assertTrue(
                    "Non-progressive difficulty in ${domain.id} at index $i",
                    round1[i].difficulty.rank >= round1[i - 1].difficulty.rank
                )
            }

            val excluded = round1.map { it.id }.toSet()
            val round2 = IslamicQuestionRepository.generateProgressiveRound(
                domain = domain,
                count = 20,
                excludedIds = excluded,
                seed = 2002L
            )
            assertEquals("Round2 size mismatch for ${domain.id}", 20, round2.size)
            val overlap = round2.map { it.id }.toSet().intersect(excluded)
            assertTrue("Overlap found in ${domain.id}: $overlap", overlap.isEmpty())
            assertNotEquals("Different seeds should randomize order in ${domain.id}", round1.map { it.id }, round2.map { it.id })
        }
    }
}
