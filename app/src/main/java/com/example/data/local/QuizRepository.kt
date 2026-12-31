package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.QuizGenerator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "quran_duel_prefs")

data class UserSettings(
    val playerName: String = "المتسابق",
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val darkThemeEnabled: Boolean = false,
    val unlockAllStages: Boolean = false
)

class QuizRepository(
    private val context: Context,
    private val dao: QuizDao
) {
    private object PrefKeys {
        val PLAYER_NAME = stringPreferencesKey("player_name")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val UNLOCK_ALL = booleanPreferencesKey("unlock_all")
    }

    val stageProgressFlow: Flow<List<StageProgressEntity>> = dao.observeAllStageProgress()
    val matchHistoryFlow: Flow<List<MatchHistoryEntity>> = dao.observeMatchHistory()

    val userSettingsFlow: Flow<UserSettings> = context.userPrefsDataStore.data.map { prefs ->
        UserSettings(
            playerName = prefs[PrefKeys.PLAYER_NAME] ?: "المتسابق",
            soundEnabled = prefs[PrefKeys.SOUND_ENABLED] ?: true,
            vibrationEnabled = prefs[PrefKeys.VIBRATION_ENABLED] ?: true,
            darkThemeEnabled = prefs[PrefKeys.DARK_THEME] ?: false,
            unlockAllStages = prefs[PrefKeys.UNLOCK_ALL] ?: false
        )
    }

    suspend fun ensureInitialStageUnlocked() {
        val firstKey = "1_1"
        if (dao.getStageProgress(firstKey) == null) {
            dao.upsertStageProgress(
                StageProgressEntity(
                    stageKey = firstKey,
                    levelId = 1,
                    stageNumber = 1,
                    bestScore = 0,
                    starsEarned = 0,
                    isCompleted = false,
                    isUnlocked = true
                )
            )
        }
    }

    suspend fun recordSoloStageResult(
        levelId: Int,
        stageNumber: Int,
        correctCount: Int,
        totalQuestions: Int,
        score: Int
    ) {
        val ratio = if (totalQuestions > 0) correctCount.toFloat() / totalQuestions else 0f
        val stars = when {
            ratio >= 0.9f -> 3
            ratio >= 0.7f -> 2
            ratio >= 0.5f -> 1
            else -> 0
        }
        val passed = stars >= 1
        val key = "${levelId}_${stageNumber}"
        val existing = dao.getStageProgress(key)
        dao.upsertStageProgress(
            StageProgressEntity(
                stageKey = key,
                levelId = levelId,
                stageNumber = stageNumber,
                bestScore = maxOf(existing?.bestScore ?: 0, score),
                starsEarned = maxOf(existing?.starsEarned ?: 0, stars),
                isCompleted = (existing?.isCompleted == true) || passed,
                isUnlocked = true
            )
        )

        if (passed) {
            val nextLevel: Int
            val nextStage: Int
            if (stageNumber < QuizGenerator.STAGES_PER_LEVEL) {
                nextLevel = levelId
                nextStage = stageNumber + 1
            } else if (levelId < QuizGenerator.TOTAL_LEVELS) {
                nextLevel = levelId + 1
                nextStage = 1
            } else {
                return
            }
            val nextKey = "${nextLevel}_${nextStage}"
            val nextExisting = dao.getStageProgress(nextKey)
            if (nextExisting == null || !nextExisting.isUnlocked) {
                dao.upsertStageProgress(
                    StageProgressEntity(
                        stageKey = nextKey,
                        levelId = nextLevel,
                        stageNumber = nextStage,
                        bestScore = nextExisting?.bestScore ?: 0,
                        starsEarned = nextExisting?.starsEarned ?: 0,
                        isCompleted = nextExisting?.isCompleted ?: false,
                        isUnlocked = true
                    )
                )
            }
        }
    }

    suspend fun saveMatchHistory(match: MatchHistoryEntity) {
        dao.insertMatchHistory(match)
    }

    suspend fun clearMatchHistory() {
        dao.clearMatchHistory()
    }

    suspend fun updatePlayerName(name: String) {
        val clean = name.trim().ifEmpty { "المتسابق" }
        context.userPrefsDataStore.edit { it[PrefKeys.PLAYER_NAME] = clean }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.userPrefsDataStore.edit { it[PrefKeys.SOUND_ENABLED] = enabled }
    }

    suspend fun setVibrationEnabled(enabled: Boolean) {
        context.userPrefsDataStore.edit { it[PrefKeys.VIBRATION_ENABLED] = enabled }
    }

    suspend fun setDarkThemeEnabled(enabled: Boolean) {
        context.userPrefsDataStore.edit { it[PrefKeys.DARK_THEME] = enabled }
    }

    suspend fun setUnlockAllStages(enabled: Boolean) {
        context.userPrefsDataStore.edit { it[PrefKeys.UNLOCK_ALL] = enabled }
    }
}
