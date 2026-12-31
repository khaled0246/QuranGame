package com.example.bluetooth

import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.model.QuizQuestion
import org.json.JSONArray
import org.json.JSONObject

sealed class DuelPacket {
    data class Hello(val playerName: String) : DuelPacket()
    data class StartMatch(
        val domainId: String,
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

    /**
     * Sent when the first player answers WRONG or times out:
     * They lose 1 point immediately, and the opponent gets 5 seconds to press their buzzer!
     */
    data class StealBuzzerOpen(
        val questionIndex: Int,
        val wrongPlayerIsHost: Boolean,
        val wrongOptionIndex: Int,
        val hostScore: Int,
        val guestScore: Int
    ) : DuelPacket()

    /** Sent by guest if they press the steal buzzer within the 5-second window */
    data class StealBuzzerPress(val questionIndex: Int) : DuelPacket()

    /** Host confirms steal player pressed in time and unlocks remaining options for them */
    data class StealAnswerLocked(
        val questionIndex: Int,
        val stealerIsHost: Boolean
    ) : DuelPacket()

    data class RoundResult(
        val questionIndex: Int,
        val pointWinnerIsHost: Boolean?, // true=host +1, false=guest +1, null=nobody scored
        val penalizedIsHost: Boolean?,   // optional last player penalized -1
        val selectedOptionIndex: Int,
        val correctIndex: Int,
        val hostScore: Int,
        val guestScore: Int,
        val explanation: String,
        val customMessage: String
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
                json.put("domainId", packet.domainId)
                json.put("hostName", packet.hostName)
                json.put("guestName", packet.guestName)
                val qArr = JSONArray()
                packet.questions.forEach { q ->
                    val qObj = JSONObject().apply {
                        put("id", q.id)
                        put("domainId", q.domain.id)
                        put("difficulty", q.difficulty.name)
                        put("cat", q.categoryLabel)
                        put("prompt", q.prompt)
                        put("verse", q.verseSnippet ?: "")
                        put("correctIndex", q.correctIndex)
                        put("exp", q.explanation)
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
            is DuelPacket.StealBuzzerOpen -> {
                json.put("type", "STEAL_BUZZER_OPEN")
                json.put("qIndex", packet.questionIndex)
                json.put("wrongIsHost", packet.wrongPlayerIsHost)
                json.put("wrongOpt", packet.wrongOptionIndex)
                json.put("hostScore", packet.hostScore)
                json.put("guestScore", packet.guestScore)
            }
            is DuelPacket.StealBuzzerPress -> {
                json.put("type", "STEAL_BUZZER_PRESS")
                json.put("qIndex", packet.questionIndex)
            }
            is DuelPacket.StealAnswerLocked -> {
                json.put("type", "STEAL_LOCKED")
                json.put("qIndex", packet.questionIndex)
                json.put("stealerIsHost", packet.stealerIsHost)
            }
            is DuelPacket.RoundResult -> {
                json.put("type", "ROUND_RESULT")
                json.put("qIndex", packet.questionIndex)
                json.put("winner", when (packet.pointWinnerIsHost) {
                    true -> "HOST"
                    false -> "GUEST"
                    null -> "NONE"
                })
                json.put("penalized", when (packet.penalizedIsHost) {
                    true -> "HOST"
                    false -> "GUEST"
                    null -> "NONE"
                })
                json.put("selected", packet.selectedOptionIndex)
                json.put("correct", packet.correctIndex)
                json.put("hostScore", packet.hostScore)
                json.put("guestScore", packet.guestScore)
                json.put("exp", packet.explanation)
                json.put("msg", packet.customMessage)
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
                            val domain = QuizDomain.fromId(obj.optString("domainId", "quran"))
                            val diffName = obj.optString("difficulty", QuestionDifficulty.EASY.name)
                            val diff = QuestionDifficulty.entries.find { it.name == diffName }
                                ?: QuestionDifficulty.EASY
                            val verse = obj.optString("verse", "").ifEmpty { null }
                            add(
                                QuizQuestion(
                                    id = obj.getString("id"),
                                    domain = domain,
                                    difficulty = diff,
                                    categoryLabel = obj.optString("cat", domain.shortTitle),
                                    prompt = obj.getString("prompt"),
                                    verseSnippet = verse,
                                    options = opts,
                                    correctIndex = obj.getInt("correctIndex"),
                                    explanation = obj.optString("exp", "")
                                )
                            )
                        }
                    }
                    DuelPacket.StartMatch(
                        domainId = json.optString("domainId", "mixed"),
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
                "STEAL_BUZZER_OPEN" -> DuelPacket.StealBuzzerOpen(
                    questionIndex = json.getInt("qIndex"),
                    wrongPlayerIsHost = json.getBoolean("wrongIsHost"),
                    wrongOptionIndex = json.optInt("wrongOpt", -1),
                    hostScore = json.getInt("hostScore"),
                    guestScore = json.getInt("guestScore")
                )
                "STEAL_BUZZER_PRESS" -> DuelPacket.StealBuzzerPress(
                    questionIndex = json.getInt("qIndex")
                )
                "STEAL_LOCKED" -> DuelPacket.StealAnswerLocked(
                    questionIndex = json.getInt("qIndex"),
                    stealerIsHost = json.getBoolean("stealerIsHost")
                )
                "ROUND_RESULT" -> {
                    val wStr = json.getString("winner")
                    val pStr = json.optString("penalized", "NONE")
                    DuelPacket.RoundResult(
                        questionIndex = json.getInt("qIndex"),
                        pointWinnerIsHost = when (wStr) {
                            "HOST" -> true
                            "GUEST" -> false
                            else -> null
                        },
                        penalizedIsHost = when (pStr) {
                            "HOST" -> true
                            "GUEST" -> false
                            else -> null
                        },
                        selectedOptionIndex = json.getInt("selected"),
                        correctIndex = json.getInt("correct"),
                        hostScore = json.getInt("hostScore"),
                        guestScore = json.getInt("guestScore"),
                        explanation = json.optString("exp", ""),
                        customMessage = json.optString("msg", "")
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
