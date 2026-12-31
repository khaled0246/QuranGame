package com.example.bluetooth

import com.example.model.QuestionCategory
import com.example.model.QuizQuestion
import org.json.JSONArray
import org.json.JSONObject

sealed class DuelPacket {
    data class Hello(val playerName: String) : DuelPacket()
    data class StartMatch(
        val levelId: Int,
        val stageNumber: Int,
        val hostName: String,
        val guestName: String,
        val questions: List<QuizQuestion>
    ) : DuelPacket()

    data class BuzzerPress(val questionIndex: Int, val clientElapsedMs: Long) : DuelPacket()

    data class BuzzerLocked(
        val questionIndex: Int,
        val winnerIsHost: Boolean
    ) : DuelPacket()

    data class AnswerSubmit(
        val questionIndex: Int,
        val optionIndex: Int,
        val remainingSeconds: Int
    ) : DuelPacket()

    data class StealStart(
        val questionIndex: Int,
        val stealerIsHost: Boolean,
        val wrongOptionIndex: Int
    ) : DuelPacket()

    data class RoundResult(
        val questionIndex: Int,
        val pointWinnerIsHost: Boolean?, // null if nobody got it
        val selectedOptionIndex: Int,
        val correctIndex: Int,
        val hostScore: Int,
        val guestScore: Int,
        val hostStreak: Int,
        val guestStreak: Int,
        val pointsAwarded: Int,
        val reference: String
    ) : DuelPacket()

    data class AdvanceQuestion(val nextIndex: Int) : DuelPacket()
    data class MatchOver(val hostScore: Int, val guestScore: Int) : DuelPacket()
    data object LeaveMatch : DuelPacket()
}

object BluetoothDuelProtocol {
    fun encode(packet: DuelPacket): String {
        val json = JSONObject()
        when (packet) {
            is DuelPacket.Hello -> {
                json.put("type", "HELLO")
                json.put("name", packet.playerName)
            }
            is DuelPacket.StartMatch -> {
                json.put("type", "START_MATCH")
                json.put("levelId", packet.levelId)
                json.put("stageNumber", packet.stageNumber)
                json.put("hostName", packet.hostName)
                json.put("guestName", packet.guestName)
                val qArr = JSONArray()
                packet.questions.forEach { q ->
                    val qObj = JSONObject().apply {
                        put("id", q.id)
                        put("levelId", q.levelId)
                        put("category", q.category.name)
                        put("prompt", q.prompt)
                        put("verseSnippet", q.verseSnippet ?: "")
                        put("correctIndex", q.correctIndex)
                        put("hint", q.hint)
                        put("reference", q.reference)
                        val opts = JSONArray()
                        q.options.forEach { opts.put(it) }
                        put("options", opts)
                    }
                    qArr.put(qObj)
                }
                json.put("questions", qArr)
            }
            is DuelPacket.BuzzerPress -> {
                json.put("type", "BUZZER_PRESS")
                json.put("qIndex", packet.questionIndex)
                json.put("elapsed", packet.clientElapsedMs)
            }
            is DuelPacket.BuzzerLocked -> {
                json.put("type", "BUZZER_LOCKED")
                json.put("qIndex", packet.questionIndex)
                json.put("winnerIsHost", packet.winnerIsHost)
            }
            is DuelPacket.AnswerSubmit -> {
                json.put("type", "ANSWER_SUBMIT")
                json.put("qIndex", packet.questionIndex)
                json.put("option", packet.optionIndex)
                json.put("remSec", packet.remainingSeconds)
            }
            is DuelPacket.StealStart -> {
                json.put("type", "STEAL_START")
                json.put("qIndex", packet.questionIndex)
                json.put("stealerIsHost", packet.stealerIsHost)
                json.put("wrongOpt", packet.wrongOptionIndex)
            }
            is DuelPacket.RoundResult -> {
                json.put("type", "ROUND_RESULT")
                json.put("qIndex", packet.questionIndex)
                json.put("winner", when (packet.pointWinnerIsHost) {
                    true -> "HOST"
                    false -> "GUEST"
                    null -> "NONE"
                })
                json.put("selected", packet.selectedOptionIndex)
                json.put("correct", packet.correctIndex)
                json.put("hostScore", packet.hostScore)
                json.put("guestScore", packet.guestScore)
                json.put("hostStreak", packet.hostStreak)
                json.put("guestStreak", packet.guestStreak)
                json.put("pts", packet.pointsAwarded)
                json.put("ref", packet.reference)
            }
            is DuelPacket.AdvanceQuestion -> {
                json.put("type", "ADVANCE")
                json.put("nextIndex", packet.nextIndex)
            }
            is DuelPacket.MatchOver -> {
                json.put("type", "MATCH_OVER")
                json.put("hostScore", packet.hostScore)
                json.put("guestScore", packet.guestScore)
            }
            is DuelPacket.LeaveMatch -> {
                json.put("type", "LEAVE")
            }
        }
        return json.toString()
    }

    fun decode(raw: String): DuelPacket? {
        return try {
            val json = JSONObject(raw)
            when (json.getString("type")) {
                "HELLO" -> DuelPacket.Hello(json.optString("name", "المنافس"))
                "START_MATCH" -> {
                    val qArr = json.getJSONArray("questions")
                    val questions = buildList {
                        for (i in 0 until qArr.length()) {
                            val obj = qArr.getJSONObject(i)
                            val optsArr = obj.getJSONArray("options")
                            val opts = buildList {
                                for (j in 0 until optsArr.length()) {
                                    add(optsArr.getString(j))
                                }
                            }
                            val catName = obj.optString("category", QuestionCategory.SURAH_INFO.name)
                            val cat = QuestionCategory.entries.find { it.name == catName }
                                ?: QuestionCategory.SURAH_INFO
                            val verse = obj.optString("verseSnippet", "").ifEmpty { null }
                            add(
                                QuizQuestion(
                                    id = obj.getString("id"),
                                    levelId = obj.getInt("levelId"),
                                    category = cat,
                                    prompt = obj.getString("prompt"),
                                    verseSnippet = verse,
                                    options = opts,
                                    correctIndex = obj.getInt("correctIndex"),
                                    hint = obj.optString("hint", ""),
                                    reference = obj.optString("reference", "")
                                )
                            )
                        }
                    }
                    DuelPacket.StartMatch(
                        levelId = json.getInt("levelId"),
                        stageNumber = json.getInt("stageNumber"),
                        hostName = json.getString("hostName"),
                        guestName = json.getString("guestName"),
                        questions = questions
                    )
                }
                "BUZZER_PRESS" -> DuelPacket.BuzzerPress(
                    questionIndex = json.getInt("qIndex"),
                    clientElapsedMs = json.optLong("elapsed", 0L)
                )
                "BUZZER_LOCKED" -> DuelPacket.BuzzerLocked(
                    questionIndex = json.getInt("qIndex"),
                    winnerIsHost = json.getBoolean("winnerIsHost")
                )
                "ANSWER_SUBMIT" -> DuelPacket.AnswerSubmit(
                    questionIndex = json.getInt("qIndex"),
                    optionIndex = json.getInt("option"),
                    remainingSeconds = json.optInt("remSec", 0)
                )
                "STEAL_START" -> DuelPacket.StealStart(
                    questionIndex = json.getInt("qIndex"),
                    stealerIsHost = json.getBoolean("stealerIsHost"),
                    wrongOptionIndex = json.optInt("wrongOpt", -1)
                )
                "ROUND_RESULT" -> {
                    val wStr = json.getString("winner")
                    val winnerIsHost = when (wStr) {
                        "HOST" -> true
                        "GUEST" -> false
                        else -> null
                    }
                    DuelPacket.RoundResult(
                        questionIndex = json.getInt("qIndex"),
                        pointWinnerIsHost = winnerIsHost,
                        selectedOptionIndex = json.getInt("selected"),
                        correctIndex = json.getInt("correct"),
                        hostScore = json.getInt("hostScore"),
                        guestScore = json.getInt("guestScore"),
                        hostStreak = json.optInt("hostStreak", 0),
                        guestStreak = json.optInt("guestStreak", 0),
                        pointsAwarded = json.optInt("pts", 10),
                        reference = json.optString("ref", "")
                    )
                }
                "ADVANCE" -> DuelPacket.AdvanceQuestion(json.getInt("nextIndex"))
                "MATCH_OVER" -> DuelPacket.MatchOver(
                    hostScore = json.getInt("hostScore"),
                    guestScore = json.getInt("guestScore")
                )
                "LEAVE" -> DuelPacket.LeaveMatch
                else -> null
            }
        } catch (_: Exception) {
            null
        }
    }
}
