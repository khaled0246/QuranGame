package com.example.viewmodel

import android.app.Application
import android.bluetooth.BluetoothDevice
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bluetooth.BluetoothConnectionState
import com.example.bluetooth.BluetoothDuelManager
import com.example.bluetooth.DuelPacket
import com.example.data.QuizGenerator
import com.example.data.SurahCatalog
import com.example.data.local.AppDatabase
import com.example.data.local.MatchHistoryEntity
import com.example.data.local.QuizRepository
import com.example.data.local.StageProgressEntity
import com.example.model.DuelPhase
import com.example.model.GameMode
import com.example.model.LifelineType
import com.example.model.QuizQuestion
import com.example.model.QuizStage
import com.example.model.RevelationType
import com.example.ui.util.FeedbackHelper
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getInstance(application)
    private val repository = QuizRepository(application, database.quizDao())
    val bluetoothManager = BluetoothDuelManager(application)
    private val feedbackHelper = FeedbackHelper(application)

    private val _encyclopediaQuery = MutableStateFlow("")
    private val _encyclopediaFilter = MutableStateFlow(EncyclopediaFilter.ALL)

    private val _activeQuiz = MutableStateFlow<ActiveQuizState?>(null)
    val activeQuiz: StateFlow<ActiveQuizState?> = _activeQuiz.asStateFlow()

    // Duel configuration selected by Host before starting a Bluetooth or Local 2P match
    private val _duelConfigLevel = MutableStateFlow(1)
    val duelConfigLevel: StateFlow<Int> = _duelConfigLevel.asStateFlow()

    private val _duelConfigStage = MutableStateFlow(1)
    val duelConfigStage: StateFlow<Int> = _duelConfigStage.asStateFlow()

    private val _duelConfigQuestionCount = MutableStateFlow(10)
    val duelConfigQuestionCount: StateFlow<Int> = _duelConfigQuestionCount.asStateFlow()

    private val _navigateToDuelArena = MutableStateFlow(false)
    val navigateToDuelArena: StateFlow<Boolean> = _navigateToDuelArena.asStateFlow()

    private var timerJob: Job? = null
    private var roundTransitionJob: Job? = null
    private var buzzOpenedAtMs: Long = 0L

    val homeState: StateFlow<HomeOverviewState> = combine(
        repository.stageProgressFlow,
        repository.userSettingsFlow,
        repository.matchHistoryFlow,
        _encyclopediaQuery,
        _encyclopediaFilter
    ) { progressList, settings, history, query, filter ->
        val progressMap = progressList.associateBy { it.stageKey }
        val stagesByLevel = buildStagesMap(progressMap, settings.unlockAllStages)
        val totalStars = stagesByLevel.values.flatten().sumOf { it.starsEarned }
        val completedCount = stagesByLevel.values.flatten().count { it.isCompleted }
        val surahs = SurahCatalog.allSurahs.filter { surah ->
            val matchesFilter = when (filter) {
                EncyclopediaFilter.ALL -> true
                EncyclopediaFilter.MAKKI -> surah.revelationType == RevelationType.MAKKI
                EncyclopediaFilter.MADANI -> surah.revelationType == RevelationType.MADANI
            }
            val cleanQuery = query.trim()
            val matchesQuery = cleanQuery.isEmpty() ||
                surah.arabicName.contains(cleanQuery) ||
                surah.themeSummary.contains(cleanQuery) ||
                surah.number.toString() == cleanQuery
            matchesFilter && matchesQuery
        }
        HomeOverviewState(
            levels = QuizGenerator.levels,
            stagesByLevel = stagesByLevel,
            totalStars = totalStars,
            completedStagesCount = completedCount,
            settings = settings,
            matchHistory = history,
            filteredSurahs = surahs,
            encyclopediaQuery = query,
            encyclopediaFilter = filter
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeOverviewState(
            stagesByLevel = buildStagesMap(emptyMap(), false),
            filteredSurahs = SurahCatalog.allSurahs
        )
    )

    init {
        viewModelScope.launch {
            repository.ensureInitialStageUnlocked()
        }
        observeBluetoothPackets()
    }

    private fun buildStagesMap(
        progressMap: Map<String, StageProgressEntity>,
        unlockAll: Boolean
    ): Map<Int, List<QuizStage>> {
        return QuizGenerator.levels.associate { level ->
            val stages = (1..QuizGenerator.STAGES_PER_LEVEL).map { stageNum ->
                val key = "${level.id}_${stageNum}"
                val saved = progressMap[key]
                val isFirstStage = (level.id == 1 && stageNum == 1)
                QuizStage(
                    levelId = level.id,
                    stageNumber = stageNum,
                    title = QuizGenerator.getStageTitle(stageNum),
                    questionCount = QuizGenerator.QUESTIONS_PER_STAGE,
                    starsEarned = saved?.starsEarned ?: 0,
                    bestScore = saved?.bestScore ?: 0,
                    isUnlocked = unlockAll || isFirstStage || (saved?.isUnlocked == true),
                    isCompleted = saved?.isCompleted == true
                )
            }
            level.id to stages
        }
    }

    // ==================== Settings & Encyclopedia ====================
    fun updateEncyclopediaQuery(query: String) {
        _encyclopediaQuery.value = query
    }

    fun updateEncyclopediaFilter(filter: EncyclopediaFilter) {
        _encyclopediaFilter.value = filter
    }

    fun updatePlayerName(name: String) = viewModelScope.launch {
        repository.updatePlayerName(name)
    }

    fun setSoundEnabled(enabled: Boolean) = viewModelScope.launch {
        repository.setSoundEnabled(enabled)
    }

    fun setVibrationEnabled(enabled: Boolean) = viewModelScope.launch {
        repository.setVibrationEnabled(enabled)
    }

    fun setDarkThemeEnabled(enabled: Boolean) = viewModelScope.launch {
        repository.setDarkThemeEnabled(enabled)
    }

    fun setUnlockAllStages(enabled: Boolean) = viewModelScope.launch {
        repository.setUnlockAllStages(enabled)
    }

    fun clearMatchHistory() = viewModelScope.launch {
        repository.clearMatchHistory()
    }

    fun setDuelConfigLevel(levelId: Int) {
        _duelConfigLevel.value = levelId.coerceIn(1, QuizGenerator.TOTAL_LEVELS)
    }

    fun setDuelConfigStage(stageNum: Int) {
        _duelConfigStage.value = stageNum.coerceIn(1, QuizGenerator.STAGES_PER_LEVEL)
    }

    fun setDuelConfigQuestionCount(count: Int) {
        _duelConfigQuestionCount.value = count.coerceIn(10, 20)
    }

    fun consumeDuelNavigation() {
        _navigateToDuelArena.value = false
    }

    // ==================== Solo Mode ====================
    fun startSoloQuiz(levelId: Int, stageNumber: Int) {
        cancelTimers()
        val questions = QuizGenerator.generateStageQuestions(levelId, stageNumber, QuizGenerator.QUESTIONS_PER_STAGE)
        val settings = homeState.value.settings
        _activeQuiz.value = ActiveQuizState(
            mode = GameMode.SOLO,
            levelId = levelId,
            stageNumber = stageNumber,
            questions = questions,
            currentIndex = 0,
            phase = DuelPhase.BUZZER_LOCKED, // Solo reveals options immediately
            secondsRemaining = 20,
            maxSecondsForPhase = 20,
            playerOneName = settings.playerName,
            localIsPlayerOne = true,
            activeBuzzerPlayer = 1
        )
        startPhaseTimer(20) {
            onSoloAnswerSelected(-1) // Time out
        }
    }

    fun useLifeline(lifeline: LifelineType) {
        val state = _activeQuiz.value ?: return
        if (state.mode != GameMode.SOLO || state.phase != DuelPhase.BUZZER_LOCKED) return
        if (lifeline in state.usedLifelines) return
        val q = state.currentQuestion ?: return

        when (lifeline) {
            LifelineType.FIFTY_FIFTY -> {
                val wrongIndices = (q.options.indices)
                    .filter { it != q.correctIndex && it !in state.disabledOptionIndices }
                    .shuffled()
                    .take(2)
                _activeQuiz.update {
                    it?.copy(
                        usedLifelines = it.usedLifelines + lifeline,
                        disabledOptionIndices = it.disabledOptionIndices + wrongIndices
                    )
                }
            }
            LifelineType.HINT -> {
                _activeQuiz.update {
                    it?.copy(
                        usedLifelines = it.usedLifelines + lifeline,
                        activeHintText = q.hint
                    )
                }
            }
            LifelineType.EXTRA_TIME -> {
                val updatedSec = state.secondsRemaining + 10
                val updatedMax = maxOf(state.maxSecondsForPhase, updatedSec)
                _activeQuiz.update {
                    it?.copy(
                        usedLifelines = it.usedLifelines + lifeline,
                        secondsRemaining = updatedSec,
                        maxSecondsForPhase = updatedMax
                    )
                }
                startPhaseTimer(updatedSec) { onSoloAnswerSelected(-1) }
            }
        }
    }

    fun onSoloAnswerSelected(optionIndex: Int) {
        val state = _activeQuiz.value ?: return
        if (state.mode != GameMode.SOLO || state.phase != DuelPhase.BUZZER_LOCKED) return
        val q = state.currentQuestion ?: return
        cancelTimers()

        val settings = homeState.value.settings
        val isCorrect = optionIndex == q.correctIndex
        val newStreak = if (isCorrect) state.playerOneStreak + 1 else 0
        val points = if (isCorrect) 10 + (state.secondsRemaining / 4) + (newStreak.coerceAtMost(5) * 2) else 0
        val newScore = state.playerOneScore + points
        val newCorrect = state.playerOneCorrectCount + if (isCorrect) 1 else 0

        if (isCorrect) {
            feedbackHelper.playCorrect(settings.soundEnabled, settings.vibrationEnabled)
        } else {
            feedbackHelper.playWrong(settings.soundEnabled, settings.vibrationEnabled)
        }

        _activeQuiz.update {
            it?.copy(
                phase = DuelPhase.ROUND_FEEDBACK,
                selectedOptionIndex = optionIndex,
                playerOneScore = newScore,
                playerOneStreak = newStreak,
                playerOneCorrectCount = newCorrect,
                lastRoundWinnerPlayer = if (isCorrect) 1 else null,
                lastRoundMessage = if (isCorrect) {
                    "أحسنت! +$points نقطة"
                } else if (optionIndex == -1) {
                    "انتهى الوقت! الإجابة الصحيحة موضحة بالأسفل"
                } else {
                    "إجابة غير موفقة! راجع الإجابة الصحيحة"
                }
            )
        }

        roundTransitionJob = viewModelScope.launch {
            delay(1800)
            advanceSoloOrFinish()
        }
    }

    private fun advanceSoloOrFinish() {
        val state = _activeQuiz.value ?: return
        val nextIdx = state.currentIndex + 1
        if (nextIdx >= state.questions.size) {
            _activeQuiz.update { it?.copy(phase = DuelPhase.MATCH_FINISHED, isFinished = true) }
            viewModelScope.launch {
                repository.recordSoloStageResult(
                    levelId = state.levelId,
                    stageNumber = state.stageNumber,
                    correctCount = state.playerOneCorrectCount,
                    totalQuestions = state.questions.size,
                    score = state.playerOneScore
                )
                repository.saveMatchHistory(
                    MatchHistoryEntity(
                        modeLabel = "فردي",
                        levelId = state.levelId,
                        stageNumber = state.stageNumber,
                        playerOneName = state.playerOneName,
                        playerTwoName = "تحدي المراحل",
                        playerOneScore = state.playerOneScore,
                        playerTwoScore = state.playerOneCorrectCount,
                        totalQuestions = state.questions.size
                    )
                )
            }
        } else {
            _activeQuiz.update {
                it?.copy(
                    currentIndex = nextIdx,
                    phase = DuelPhase.BUZZER_LOCKED,
                    secondsRemaining = 20,
                    maxSecondsForPhase = 20,
                    disabledOptionIndices = emptySet(),
                    selectedOptionIndex = null,
                    lastRoundWinnerPlayer = null,
                    lastRoundMessage = "",
                    activeHintText = null
                )
            }
            startPhaseTimer(20) { onSoloAnswerSelected(-1) }
        }
    }

    // ==================== Local Two-Player Buzzer Mode ====================
    fun startLocalTwoPlayerDuel(levelId: Int, stageNumber: Int, questionCount: Int) {
        cancelTimers()
        val questions = QuizGenerator.generateStageQuestions(levelId, stageNumber, questionCount)
        val playerName = homeState.value.settings.playerName
        _activeQuiz.value = ActiveQuizState(
            mode = GameMode.LOCAL_TWO_PLAYER,
            levelId = levelId,
            stageNumber = stageNumber,
            questions = questions,
            currentIndex = 0,
            phase = DuelPhase.BUZZER_OPEN,
            secondsRemaining = 15,
            maxSecondsForPhase = 15,
            playerOneName = playerName,
            playerTwoName = "اللاعب الثاني",
            localIsPlayerOne = true
        )
        openLocalBuzzerPhase()
    }

    private fun openLocalBuzzerPhase() {
        buzzOpenedAtMs = System.currentTimeMillis()
        startPhaseTimer(15) {
            // Nobody buzzed in time
            val q = _activeQuiz.value?.currentQuestion ?: return@startPhaseTimer
            _activeQuiz.update {
                it?.copy(
                    phase = DuelPhase.ROUND_FEEDBACK,
                    lastRoundWinnerPlayer = null,
                    lastRoundMessage = "انتهى وقت الجرس! المرجع: ${q.reference}"
                )
            }
            scheduleNextLocalDuelQuestion()
        }
    }

    // ==================== Bluetooth Two-Player Buzzer Mode ====================
    fun startBluetoothHosting() {
        bluetoothManager.startHosting(homeState.value.settings.playerName)
    }

    fun connectBluetoothDevice(device: BluetoothDevice) {
        bluetoothManager.connectToDevice(device, homeState.value.settings.playerName)
    }

    fun startBluetoothDuelAsHost() {
        if (bluetoothManager.connectionState.value != BluetoothConnectionState.CONNECTED ||
            !bluetoothManager.isHost.value
        ) return

        val levelId = _duelConfigLevel.value
        val stageNum = _duelConfigStage.value
        val qCount = _duelConfigQuestionCount.value
        val questions = QuizGenerator.generateStageQuestions(levelId, stageNum, qCount)
        val hostName = homeState.value.settings.playerName
        val guestName = bluetoothManager.remotePlayerName.value

        bluetoothManager.sendPacket(
            DuelPacket.StartMatch(
                levelId = levelId,
                stageNumber = stageNum,
                hostName = hostName,
                guestName = guestName,
                questions = questions
            )
        )

        initBluetoothMatchState(
            levelId = levelId,
            stageNumber = stageNum,
            hostName = hostName,
            guestName = guestName,
            questions = questions,
            isHost = true
        )
        _navigateToDuelArena.value = true
    }

    private fun initBluetoothMatchState(
        levelId: Int,
        stageNumber: Int,
        hostName: String,
        guestName: String,
        questions: List<QuizQuestion>,
        isHost: Boolean
    ) {
        cancelTimers()
        _activeQuiz.value = ActiveQuizState(
            mode = GameMode.BLUETOOTH_DUEL,
            levelId = levelId,
            stageNumber = stageNumber,
            questions = questions,
            currentIndex = 0,
            phase = DuelPhase.BUZZER_OPEN,
            secondsRemaining = 15,
            maxSecondsForPhase = 15,
            playerOneName = hostName,
            playerTwoName = guestName,
            localIsPlayerOne = isHost
        )
        startBluetoothBuzzerCountdown()
    }

    private fun startBluetoothBuzzerCountdown() {
        buzzOpenedAtMs = System.currentTimeMillis()
        startPhaseTimer(15) {
            val state = _activeQuiz.value ?: return@startPhaseTimer
            if (state.mode == GameMode.BLUETOOTH_DUEL && state.localIsPlayerOne) {
                // Host resolves no-buzz timeout
                val q = state.currentQuestion ?: return@startPhaseTimer
                val result = DuelPacket.RoundResult(
                    questionIndex = state.currentIndex,
                    pointWinnerIsHost = null,
                    selectedOptionIndex = -1,
                    correctIndex = q.correctIndex,
                    hostScore = state.playerOneScore,
                    guestScore = state.playerTwoScore,
                    hostStreak = 0,
                    guestStreak = 0,
                    pointsAwarded = 0,
                    reference = q.reference
                )
                bluetoothManager.sendPacket(result)
                applyBluetoothRoundResult(result)
            }
        }
    }

    /**
     * Triggered when a player presses the Buzzer button ("اضغط للإجابة أولاً!").
     * playerNumber is 1 or 2 in LOCAL_TWO_PLAYER, or ignored (derived from localIsPlayerOne) in BLUETOOTH_DUEL.
     */
    fun onBuzzerPressed(playerNumber: Int = 1) {
        val state = _activeQuiz.value ?: return
        if (state.phase != DuelPhase.BUZZER_OPEN) return
        val settings = homeState.value.settings
        feedbackHelper.playBuzzerSoundAndHaptic(settings.soundEnabled, settings.vibrationEnabled)

        if (state.mode == GameMode.LOCAL_TWO_PLAYER) {
            cancelTimers()
            _activeQuiz.update {
                it?.copy(
                    phase = DuelPhase.BUZZER_LOCKED,
                    activeBuzzerPlayer = playerNumber,
                    secondsRemaining = 10,
                    maxSecondsForPhase = 10
                )
            }
            startPhaseTimer(10) {
                onDuelAnswerSelected(-1)
            }
            return
        }

        if (state.mode == GameMode.BLUETOOTH_DUEL) {
            if (state.localIsPlayerOne) {
                // Host wins buzzer immediately and broadcasts lock to Guest
                cancelTimers()
                bluetoothManager.sendPacket(
                    DuelPacket.BuzzerLocked(
                        questionIndex = state.currentIndex,
                        winnerIsHost = true
                    )
                )
                applyBuzzerLocked(winnerIsHost = true)
            } else {
                // Guest requests buzzer lock from Host referee
                if (state.isWaitingBuzzerAck) return
                val elapsed = System.currentTimeMillis() - buzzOpenedAtMs
                _activeQuiz.update { it?.copy(isWaitingBuzzerAck = true) }
                bluetoothManager.sendPacket(
                    DuelPacket.BuzzerPress(
                        questionIndex = state.currentIndex,
                        clientElapsedMs = elapsed
                    )
                )
            }
        }
    }

    private fun applyBuzzerLocked(winnerIsHost: Boolean) {
        cancelTimers()
        val settings = homeState.value.settings
        feedbackHelper.playBuzzerSoundAndHaptic(settings.soundEnabled, settings.vibrationEnabled)
        _activeQuiz.update {
            it?.copy(
                phase = DuelPhase.BUZZER_LOCKED,
                activeBuzzerPlayer = if (winnerIsHost) 1 else 2,
                isWaitingBuzzerAck = false,
                secondsRemaining = 10,
                maxSecondsForPhase = 10
            )
        }
        startPhaseTimer(10) {
            val current = _activeQuiz.value ?: return@startPhaseTimer
            // Host enforces answer timeout
            if (current.mode == GameMode.BLUETOOTH_DUEL && current.localIsPlayerOne) {
                evaluateBluetoothAnswer(optionIndex = -1, remainingSec = 0)
            }
        }
    }

    fun onDuelAnswerSelected(optionIndex: Int) {
        val state = _activeQuiz.value ?: return
        if (state.phase != DuelPhase.BUZZER_LOCKED && state.phase != DuelPhase.STEAL_OPPORTUNITY) return
        val activePlayer = state.activeBuzzerPlayer ?: return

        if (state.mode == GameMode.LOCAL_TWO_PLAYER) {
            evaluateLocalTwoPlayerAnswer(optionIndex, activePlayer)
            return
        }

        if (state.mode == GameMode.BLUETOOTH_DUEL) {
            val localPlayerNum = if (state.localIsPlayerOne) 1 else 2
            if (activePlayer != localPlayerNum) return // Only buzzer holder can answer
            if (state.localIsPlayerOne) {
                evaluateBluetoothAnswer(optionIndex, state.secondsRemaining)
            } else {
                cancelTimers()
                bluetoothManager.sendPacket(
                    DuelPacket.AnswerSubmit(
                        questionIndex = state.currentIndex,
                        optionIndex = optionIndex,
                        remainingSeconds = state.secondsRemaining
                    )
                )
            }
        }
    }

    private fun evaluateLocalTwoPlayerAnswer(optionIndex: Int, activePlayer: Int) {
        val state = _activeQuiz.value ?: return
        val q = state.currentQuestion ?: return
        cancelTimers()
        val settings = homeState.value.settings
        val isCorrect = optionIndex == q.correctIndex

        if (isCorrect) {
            feedbackHelper.playCorrect(settings.soundEnabled, settings.vibrationEnabled)
            val bonus = (state.secondsRemaining / 3)
            val pts = 10 + bonus
            val p1Score = if (activePlayer == 1) state.playerOneScore + pts else state.playerOneScore
            val p2Score = if (activePlayer == 2) state.playerTwoScore + pts else state.playerTwoScore
            val p1Streak = if (activePlayer == 1) state.playerOneStreak + 1 else 0
            val p2Streak = if (activePlayer == 2) state.playerTwoStreak + 1 else 0
            val p1Correct = if (activePlayer == 1) state.playerOneCorrectCount + 1 else state.playerOneCorrectCount
            val p2Correct = if (activePlayer == 2) state.playerTwoCorrectCount + 1 else state.playerTwoCorrectCount
            val winnerName = if (activePlayer == 1) state.playerOneName else state.playerTwoName

            _activeQuiz.update {
                it?.copy(
                    phase = DuelPhase.ROUND_FEEDBACK,
                    selectedOptionIndex = optionIndex,
                    playerOneScore = p1Score,
                    playerTwoScore = p2Score,
                    playerOneStreak = p1Streak,
                    playerTwoStreak = p2Streak,
                    playerOneCorrectCount = p1Correct,
                    playerTwoCorrectCount = p2Correct,
                    lastRoundWinnerPlayer = activePlayer,
                    lastRoundMessage = "أصاب $winnerName! (+$pts نقطة)"
                )
            }
            scheduleNextLocalDuelQuestion()
        } else {
            feedbackHelper.playWrong(settings.soundEnabled, settings.vibrationEnabled)
            if (state.phase == DuelPhase.BUZZER_LOCKED) {
                // Give opponent steal chance!
                val otherPlayer = if (activePlayer == 1) 2 else 1
                val updatedDisabled = if (optionIndex in q.options.indices) {
                    state.disabledOptionIndices + optionIndex
                } else state.disabledOptionIndices
                _activeQuiz.update {
                    it?.copy(
                        phase = DuelPhase.STEAL_OPPORTUNITY,
                        activeBuzzerPlayer = otherPlayer,
                        disabledOptionIndices = updatedDisabled,
                        selectedOptionIndex = null,
                        secondsRemaining = 7,
                        maxSecondsForPhase = 7
                    )
                }
                startPhaseTimer(7) { onDuelAnswerSelected(-1) }
            } else {
                // Both failed
                _activeQuiz.update {
                    it?.copy(
                        phase = DuelPhase.ROUND_FEEDBACK,
                        selectedOptionIndex = optionIndex,
                        playerOneStreak = 0,
                        playerTwoStreak = 0,
                        lastRoundWinnerPlayer = null,
                        lastRoundMessage = "لم يُصب أي لاعب! راجع الإجابة الصحيحة"
                    )
                }
                scheduleNextLocalDuelQuestion()
            }
        }
    }

    private fun scheduleNextLocalDuelQuestion() {
        roundTransitionJob = viewModelScope.launch {
            delay(2000)
            val state = _activeQuiz.value ?: return@launch
            val nextIdx = state.currentIndex + 1
            if (nextIdx >= state.questions.size) {
                _activeQuiz.update { it?.copy(phase = DuelPhase.MATCH_FINISHED, isFinished = true) }
                repository.saveMatchHistory(
                    MatchHistoryEntity(
                        modeLabel = "ثنائي محلي",
                        levelId = state.levelId,
                        stageNumber = state.stageNumber,
                        playerOneName = state.playerOneName,
                        playerTwoName = state.playerTwoName,
                        playerOneScore = state.playerOneScore,
                        playerTwoScore = state.playerTwoScore,
                        totalQuestions = state.questions.size
                    )
                )
            } else {
                _activeQuiz.update {
                    it?.copy(
                        currentIndex = nextIdx,
                        phase = DuelPhase.BUZZER_OPEN,
                        activeBuzzerPlayer = null,
                        disabledOptionIndices = emptySet(),
                        selectedOptionIndex = null,
                        lastRoundWinnerPlayer = null,
                        lastRoundMessage = "",
                        secondsRemaining = 15,
                        maxSecondsForPhase = 15
                    )
                }
                openLocalBuzzerPhase()
            }
        }
    }

    // Host-authoritative Bluetooth evaluation
    private fun evaluateBluetoothAnswer(optionIndex: Int, remainingSec: Int) {
        val state = _activeQuiz.value ?: return
        if (!state.localIsPlayerOne) return
        val q = state.currentQuestion ?: return
        val activePlayer = state.activeBuzzerPlayer ?: return
        cancelTimers()

        val isCorrect = optionIndex == q.correctIndex
        if (isCorrect) {
            val pts = 10 + (remainingSec / 3)
            val p1Score = if (activePlayer == 1) state.playerOneScore + pts else state.playerOneScore
            val p2Score = if (activePlayer == 2) state.playerTwoScore + pts else state.playerTwoScore
            val p1Streak = if (activePlayer == 1) state.playerOneStreak + 1 else 0
            val p2Streak = if (activePlayer == 2) state.playerTwoStreak + 1 else 0
            val packet = DuelPacket.RoundResult(
                questionIndex = state.currentIndex,
                pointWinnerIsHost = (activePlayer == 1),
                selectedOptionIndex = optionIndex,
                correctIndex = q.correctIndex,
                hostScore = p1Score,
                guestScore = p2Score,
                hostStreak = p1Streak,
                guestStreak = p2Streak,
                pointsAwarded = pts,
                reference = q.reference
            )
            bluetoothManager.sendPacket(packet)
            applyBluetoothRoundResult(packet)
        } else if (state.phase == DuelPhase.BUZZER_LOCKED) {
            // Transition to STEAL_OPPORTUNITY for the opponent
            val stealerIsHost = (activePlayer == 2)
            val stealPacket = DuelPacket.StealStart(
                questionIndex = state.currentIndex,
                stealerIsHost = stealerIsHost,
                wrongOptionIndex = optionIndex
            )
            bluetoothManager.sendPacket(stealPacket)
            applyStealStart(stealPacket)
        } else {
            // Steal also failed
            val packet = DuelPacket.RoundResult(
                questionIndex = state.currentIndex,
                pointWinnerIsHost = null,
                selectedOptionIndex = optionIndex,
                correctIndex = q.correctIndex,
                hostScore = state.playerOneScore,
                guestScore = state.playerTwoScore,
                hostStreak = 0,
                guestStreak = 0,
                pointsAwarded = 0,
                reference = q.reference
            )
            bluetoothManager.sendPacket(packet)
            applyBluetoothRoundResult(packet)
        }
    }

    private fun applyStealStart(packet: DuelPacket.StealStart) {
        cancelTimers()
        val settings = homeState.value.settings
        feedbackHelper.playWrong(settings.soundEnabled, settings.vibrationEnabled)
        _activeQuiz.update { state ->
            if (state == null) return@update null
            val disabled = if (packet.wrongOptionIndex in 0..3) {
                state.disabledOptionIndices + packet.wrongOptionIndex
            } else state.disabledOptionIndices
            state.copy(
                phase = DuelPhase.STEAL_OPPORTUNITY,
                activeBuzzerPlayer = if (packet.stealerIsHost) 1 else 2,
                disabledOptionIndices = disabled,
                selectedOptionIndex = null,
                secondsRemaining = 7,
                maxSecondsForPhase = 7
            )
        }
        startPhaseTimer(7) {
            val cur = _activeQuiz.value ?: return@startPhaseTimer
            if (cur.localIsPlayerOne) {
                evaluateBluetoothAnswer(optionIndex = -1, remainingSec = 0)
            }
        }
    }

    private fun applyBluetoothRoundResult(packet: DuelPacket.RoundResult) {
        cancelTimers()
        val state = _activeQuiz.value ?: return
        val settings = homeState.value.settings
        val winnerNum = when (packet.pointWinnerIsHost) {
            true -> 1
            false -> 2
            null -> null
        }
        val localPlayerNum = if (state.localIsPlayerOne) 1 else 2
        if (winnerNum == localPlayerNum) {
            feedbackHelper.playCorrect(settings.soundEnabled, settings.vibrationEnabled)
        } else {
            feedbackHelper.playWrong(settings.soundEnabled, settings.vibrationEnabled)
        }

        val winnerName = when (winnerNum) {
            1 -> state.playerOneName
            2 -> state.playerTwoName
            else -> null
        }

        _activeQuiz.update {
            it?.copy(
                phase = DuelPhase.ROUND_FEEDBACK,
                selectedOptionIndex = packet.selectedOptionIndex,
                playerOneScore = packet.hostScore,
                playerTwoScore = packet.guestScore,
                playerOneStreak = packet.hostStreak,
                playerTwoStreak = packet.guestStreak,
                playerOneCorrectCount = it.playerOneCorrectCount + if (winnerNum == 1) 1 else 0,
                playerTwoCorrectCount = it.playerTwoCorrectCount + if (winnerNum == 2) 1 else 0,
                lastRoundWinnerPlayer = winnerNum,
                lastRoundMessage = if (winnerName != null) {
                    "نقطة لـ $winnerName! (+${packet.pointsAwarded} نقطة)"
                } else {
                    "لم يُحرز أحد النقطة — راجع الإجابة"
                }
            )
        }

        if (state.localIsPlayerOne) {
            roundTransitionJob = viewModelScope.launch {
                delay(2100)
                val cur = _activeQuiz.value ?: return@launch
                val nextIdx = cur.currentIndex + 1
                if (nextIdx >= cur.questions.size) {
                    val over = DuelPacket.MatchOver(cur.playerOneScore, cur.playerTwoScore)
                    bluetoothManager.sendPacket(over)
                    finishBluetoothMatch(over.hostScore, over.guestScore)
                } else {
                    bluetoothManager.sendPacket(DuelPacket.AdvanceQuestion(nextIdx))
                    advanceBluetoothQuestion(nextIdx)
                }
            }
        }
    }

    private fun advanceBluetoothQuestion(nextIdx: Int) {
        cancelTimers()
        _activeQuiz.update {
            it?.copy(
                currentIndex = nextIdx,
                phase = DuelPhase.BUZZER_OPEN,
                activeBuzzerPlayer = null,
                isWaitingBuzzerAck = false,
                disabledOptionIndices = emptySet(),
                selectedOptionIndex = null,
                lastRoundWinnerPlayer = null,
                lastRoundMessage = "",
                secondsRemaining = 15,
                maxSecondsForPhase = 15
            )
        }
        startBluetoothBuzzerCountdown()
    }

    private fun finishBluetoothMatch(hostScore: Int, guestScore: Int) {
        cancelTimers()
        val state = _activeQuiz.value ?: return
        _activeQuiz.update {
            it?.copy(
                playerOneScore = hostScore,
                playerTwoScore = guestScore,
                phase = DuelPhase.MATCH_FINISHED,
                isFinished = true
            )
        }
        viewModelScope.launch {
            repository.saveMatchHistory(
                MatchHistoryEntity(
                    modeLabel = "بلوتوث",
                    levelId = state.levelId,
                    stageNumber = state.stageNumber,
                    playerOneName = state.playerOneName,
                    playerTwoName = state.playerTwoName,
                    playerOneScore = hostScore,
                    playerTwoScore = guestScore,
                    totalQuestions = state.questions.size
                )
            )
        }
    }

    private fun observeBluetoothPackets() {
        viewModelScope.launch {
            bluetoothManager.incomingPackets.collect { packet ->
                when (packet) {
                    is DuelPacket.StartMatch -> {
                        initBluetoothMatchState(
                            levelId = packet.levelId,
                            stageNumber = packet.stageNumber,
                            hostName = packet.hostName,
                            guestName = packet.guestName,
                            questions = packet.questions,
                            isHost = false
                        )
                        _navigateToDuelArena.value = true
                    }
                    is DuelPacket.BuzzerPress -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (cur.localIsPlayerOne &&
                            cur.phase == DuelPhase.BUZZER_OPEN &&
                            cur.currentIndex == packet.questionIndex
                        ) {
                            bluetoothManager.sendPacket(
                                DuelPacket.BuzzerLocked(
                                    questionIndex = cur.currentIndex,
                                    winnerIsHost = false
                                )
                            )
                            applyBuzzerLocked(winnerIsHost = false)
                        }
                    }
                    is DuelPacket.BuzzerLocked -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (!cur.localIsPlayerOne && cur.currentIndex == packet.questionIndex) {
                            applyBuzzerLocked(winnerIsHost = packet.winnerIsHost)
                        }
                    }
                    is DuelPacket.AnswerSubmit -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (cur.localIsPlayerOne && cur.currentIndex == packet.questionIndex) {
                            evaluateBluetoothAnswer(packet.optionIndex, packet.remainingSeconds)
                        }
                    }
                    is DuelPacket.StealStart -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (!cur.localIsPlayerOne && cur.currentIndex == packet.questionIndex) {
                            applyStealStart(packet)
                        }
                    }
                    is DuelPacket.RoundResult -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (!cur.localIsPlayerOne && cur.currentIndex == packet.questionIndex) {
                            applyBluetoothRoundResult(packet)
                        }
                    }
                    is DuelPacket.AdvanceQuestion -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (!cur.localIsPlayerOne) {
                            advanceBluetoothQuestion(packet.nextIndex)
                        }
                    }
                    is DuelPacket.MatchOver -> {
                        finishBluetoothMatch(packet.hostScore, packet.guestScore)
                    }
                    is DuelPacket.LeaveMatch -> {
                        cancelTimers()
                        _activeQuiz.update { it?.copy(phase = DuelPhase.MATCH_FINISHED, isFinished = true) }
                    }
                    is DuelPacket.Hello -> Unit
                }
            }
        }
    }

    private fun startPhaseTimer(seconds: Int, onExpire: () -> Unit) {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            var remaining = seconds
            _activeQuiz.update { it?.copy(secondsRemaining = remaining) }
            while (remaining > 0) {
                delay(1000)
                remaining--
                _activeQuiz.update { it?.copy(secondsRemaining = remaining) }
            }
            onExpire()
        }
    }

    fun exitActiveQuiz() {
        cancelTimers()
        if (_activeQuiz.value?.mode == GameMode.BLUETOOTH_DUEL) {
            bluetoothManager.sendPacket(DuelPacket.LeaveMatch)
        }
        _activeQuiz.value = null
    }

    private fun cancelTimers() {
        timerJob?.cancel()
        timerJob = null
        roundTransitionJob?.cancel()
        roundTransitionJob = null
    }

    override fun onCleared() {
        super.onCleared()
        cancelTimers()
        bluetoothManager.release()
        feedbackHelper.release()
    }
}
