package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.QuizDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "quran_duel_prefs")

data class UserSettings(
    val playerName: String = "اللاعب الأول",
    val playerTwoDefaultName: String = "اللاعب الثاني",
    val soundEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true,
    val darkThemeEnabled: Boolean = true,
    val unlockAllStages: Boolean = false
)

class QuizRepository(
    private val context: Context,
    private val dao: QuizDao
) {
    private object PrefKeys {
        val PLAYER_NAME = stringPreferencesKey("player_name")
        val PLAYER_TWO_NAME = stringPreferencesKey("player_two_name")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val UNLOCK_ALL_STAGES = booleanPreferencesKey("unlock_all_stages")
    }

    val domainStatsFlow: Flow<List<DomainStatsEntity>> = dao.observeAllDomainStats()
    val stageProgressFlow: Flow<List<DomainStageProgressEntity>> = dao.observeAllStageProgress()
    val matchHistoryFlow: Flow<List<MatchHistoryEntity>> = dao.observeMatchHistory()

    val userSettingsFlow: Flow<UserSettings> = context.userPrefsDataStore.data.map { prefs ->
        UserSettings(
            playerName = prefs[PrefKeys.PLAYER_NAME] ?: "اللاعب الأول",
            playerTwoDefaultName = prefs[PrefKeys.PLAYER_TWO_NAME] ?: "اللاعب الثاني",
            soundEnabled = prefs[PrefKeys.SOUND_ENABLED] ?: true,
            vibrationEnabled = prefs[PrefKeys.VIBRATION_ENABLED] ?: true,
            darkThemeEnabled = prefs[PrefKeys.DARK_THEME] ?: true,
            unlockAllStages = prefs[PrefKeys.UNLOCK_ALL_STAGES] ?: false
        )
    }

    suspend fun recordSoloRoundResult(
        domain: QuizDomain,
        score: Int,
        correctCount: Int,
        totalQuestions: Int,
        maxStreak: Int
    ) {
        val existing = dao.getDomainStats(domain.id)
        dao.upsertDomainStats(
            DomainStatsEntity(
                domainId = domain.id,
                bestScore = maxOf(existing?.bestScore ?: 0, score),
                totalAnswered = (existing?.totalAnswered ?: 0) + totalQuestions,
                totalCorrect = (existing?.totalCorrect ?: 0) + correctCount,
                roundsPlayed = (existing?.roundsPlayed ?: 0) + 1,
                bestStreak = maxOf(existing?.bestStreak ?: 0, maxStreak),
                updatedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun recordStageResult(
        domain: QuizDomain,
        stageNumber: Int,
        correctCount: Int,
        totalQuestions: Int
    ): Int {
        val pct = if (totalQuestions > 0) (correctCount * 100) / totalQuestions else 0
        val stars = when {
            pct >= 90 -> 3
            pct >= 70 -> 2
            pct >= 50 -> 1
            else -> 0
        }
        val key = "${domain.id}_$stageNumber"
        val existing = dao.getStageProgress(key)
        val completed = (existing?.isCompleted == true) || stars >= 1
        dao.upsertStageProgress(
            DomainStageProgressEntity(
                stageKey = key,
                domainId = domain.id,
                stageNumber = stageNumber,
                starsEarned = maxOf(existing?.starsEarned ?: 0, stars),
                bestCorrect = maxOf(existing?.bestCorrect ?: 0, correctCount),
                totalQuestions = totalQuestions,
                isCompleted = completed,
                updatedAtMillis = System.currentTimeMillis()
            )
        )
        return stars
    }

    suspend fun saveMatchHistory(match: MatchHistoryEntity) {
        dao.insertMatchHistory(match)
    }

    suspend fun clearMatchHistory() {
        dao.clearMatchHistory()
    }

    suspend fun updatePlayerName(name: String) {
        val clean = name.trim().ifEmpty { "اللاعب الأول" }
        context.userPrefsDataStore.edit { it[PrefKeys.PLAYER_NAME] = clean }
    }

    suspend fun updatePlayerTwoName(name: String) {
        val clean = name.trim().ifEmpty { "اللاعب الثاني" }
        context.userPrefsDataStore.edit { it[PrefKeys.PLAYER_TWO_NAME] = clean }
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
        context.userPrefsDataStore.edit { it[PrefKeys.UNLOCK_ALL_STAGES] = enabled }
    }
}
