package com.example

import com.example.data.QuizGenerator
import com.example.data.SurahCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun surahCatalog_containsAll114SurahsAndExact6236Ayahs() {
        val surahs = SurahCatalog.allSurahs
        assertEquals(114, surahs.size)
        assertEquals((1..114).toList(), surahs.map { it.number })
        assertEquals(6236, surahs.sumOf { it.ayahCount })
    }

    @Test
    fun quizGenerator_has12Levels10StagesAndAtLeast10QuestionsPerStage() {
        assertEquals(12, QuizGenerator.levels.size)
        for (level in QuizGenerator.levels) {
            assertEquals(10, level.stageCount)
            for (stage in 1..10) {
                val questions = QuizGenerator.generateStageQuestions(level.id, stage)
                assertTrue("Expected >= 10 questions for L${level.id} S$stage", questions.size >= 10)
                assertEquals(
                    "Questions in L${level.id} S$stage must be unique",
                    questions.size,
                    questions.distinctBy { it.id }.size
                )
                questions.forEach { q ->
                    assertEquals(4, q.options.size)
                    assertEquals(4, q.options.distinct().size)
                    assertTrue(q.correctIndex in 0..3)
                }
            }
        }
    }

    @Test
    fun quizGenerator_isDeterministicAcrossHostAndGuestDevices() {
        val hostQuestions = QuizGenerator.generateStageQuestions(levelId = 5, stageNumber = 7, count = 15)
        val guestQuestions = QuizGenerator.generateStageQuestions(levelId = 5, stageNumber = 7, count = 15)
        assertEquals(15, hostQuestions.size)
        assertEquals(hostQuestions, guestQuestions)
    }
}
