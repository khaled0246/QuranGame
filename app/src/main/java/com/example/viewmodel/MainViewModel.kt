package com.example.viewmodel

import android.app.Application
import android.bluetooth.BluetoothDevice
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.SoundEffectsEngine
import com.example.audio.SoundEvent
import com.example.bluetooth.BluetoothConnectionState
import com.example.bluetooth.BluetoothDuelManager
import com.example.bluetooth.DuelPacket
import com.example.data.IslamicQuestionRepository
import com.example.data.local.AppDatabase
import com.example.data.local.DomainStageProgressEntity
import com.example.data.local.MatchHistoryEntity
import com.example.data.local.QuizRepository
import com.example.model.DomainStageSummary
import com.example.model.DuelPhase
import com.example.model.GameMode
import com.example.model.LifelineType
import com.example.model.QuizDomain
import com.example.model.QuizQuestion
import kotlinx.coroutines.Dispatchers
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

private data class DomainStaticMeta(
    val counts: Map<QuizDomain, Int> = emptyMap(),
    val stageCounts: Map<QuizDomain, Int> = emptyMap(),
    val stageTemplates: Map<QuizDomain, List<DomainStageSummary>> = emptyMap(),
    val totalQuestions: Int = 0,
    val totalStages: Int = 0
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getInstance(application)
    private val repository = QuizRepository(application, database.quizDao())
    val bluetoothManager = BluetoothDuelManager(application)
    private val soundEngine = SoundEffectsEngine(application)

    // Tracks played question IDs per domain in memory for duels & ALL_MIXED
    private val usedIdsByDomain = mutableMapOf<QuizDomain, MutableSet<String>>()

    private val _staticMeta = MutableStateFlow(DomainStaticMeta())

    private val _activeQuiz = MutableStateFlow<ActiveQuizState?>(null)
    val activeQuiz: StateFlow<ActiveQuizState?> = _activeQuiz.asStateFlow()

    // Shared duel setup (Bluetooth & Same-device 2P)
    private val _duelConfigDomain = MutableStateFlow(QuizDomain.ALL_MIXED)
    val duelConfigDomain: StateFlow<QuizDomain> = _duelConfigDomain.asStateFlow()

    private val _duelConfigQuestionCount = MutableStateFlow(15)
    val duelConfigQuestionCount: StateFlow<Int> = _duelConfigQuestionCount.asStateFlow()

    private val _navigateToDuelArena = MutableStateFlow(false)
    val navigateToDuelArena: StateFlow<Boolean> = _navigateToDuelArena.asStateFlow()

    private var timerJob: Job? = null
    private var roundTransitionJob: Job? = null
    private var buzzOpenedAtMs: Long = 0L

    val homeState: StateFlow<HomeOverviewState> = combine(
        repository.domainStatsFlow,
        repository.stageProgressFlow,
        repository.userSettingsFlow,
        repository.matchHistoryFlow,
        _staticMeta
    ) { statsList, stageProgressList, settings, history, meta ->
        val statsMap = statsList.associateBy { it.domainId }
        val progressMap = stageProgressList.associateBy { it.stageKey }

        val stagesByDomain = mutableMapOf<QuizDomain, List<DomainStageSummary>>()
        val completedByDomain = mutableMapOf<QuizDomain, Int>()
        val starsByDomain = mutableMapOf<QuizDomain, Int>()

        QuizDomain.coreDomains.forEach { domain ->
            val templates = meta.stageTemplates[domain].orEmpty()
            val built = buildDomainStages(domain, templates, progressMap, settings.unlockAllStages)
            stagesByDomain[domain] = built
            completedByDomain[domain] = built.count { it.isCompleted }
            starsByDomain[domain] = built.sumOf { it.starsEarned }
        }

        HomeOverviewState(
            domainCounts = meta.counts,
            domainStageCounts = meta.stageCounts,
            stagesByDomain = stagesByDomain,
            completedStagesByDomain = completedByDomain,
            earnedStarsByDomain = starsByDomain,
            totalQuestionsCount = meta.totalQuestions,
            totalStagesAll = meta.totalStages,
            totalCompletedStagesAll = completedByDomain.values.sum(),
            totalEarnedStarsAll = starsByDomain.values.sum(),
            domainStatsById = statsMap,
            totalRoundsPlayed = statsList.sumOf { it.roundsPlayed },
            totalAnsweredAll = statsList.sumOf { it.totalAnswered },
            totalCorrectAll = statsList.sumOf { it.totalCorrect },
            settings = settings,
            matchHistory = history
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeOverviewState()
    )

    init {
        viewModelScope.launch(Dispatchers.Default) {
            val counts = mutableMapOf<QuizDomain, Int>()
            val stageCounts = mutableMapOf<QuizDomain, Int>()
            val templates = mutableMapOf<QuizDomain, List<DomainStageSummary>>()
            var totalQ = 0
            var totalS = 0

            QuizDomain.coreDomains.forEach { domain ->
                val c = IslamicQuestionRepository.questionCountForDomain(domain)
                val metaList = IslamicQuestionRepository.getStageMetadata(domain)
                counts[domain] = c
                stageCounts[domain] = metaList.size
                templates[domain] = metaList
                totalQ += c
                totalS += metaList.size
            }
            counts[QuizDomain.ALL_MIXED] = totalQ
            stageCounts[QuizDomain.ALL_MIXED] = totalS

            _staticMeta.value = DomainStaticMeta(
                counts = counts,
                stageCounts = stageCounts,
                stageTemplates = templates,
                totalQuestions = totalQ,
                totalStages = totalS
            )
        }
        observeBluetoothPackets()
    }

    private fun buildDomainStages(
        domain: QuizDomain,
        templates: List<DomainStageSummary>,
        progressMap: Map<String, DomainStageProgressEntity>,
        unlockAll: Boolean
    ): List<DomainStageSummary> {
        var highestCompleted = 0
        templates.forEach { tpl ->
            if (progressMap["${domain.id}_${tpl.stageNumber}"]?.isCompleted == true) {
                if (tpl.stageNumber > highestCompleted) highestCompleted = tpl.stageNumber
            }
        }
        return templates.map { tpl ->
            val saved = progressMap["${domain.id}_${tpl.stageNumber}"]
            val unlocked = unlockAll || tpl.stageNumber == 1 || tpl.stageNumber <= highestCompleted + 1 || (saved?.isCompleted == true)
            tpl.copy(
                starsEarned = saved?.starsEarned ?: 0,
                bestCorrect = saved?.bestCorrect ?: 0,
                isCompleted = saved?.isCompleted == true,
                isUnlocked = unlocked
            )
        }
    }

    // ==================== Sound & Settings ====================
    fun playTap() {
        val s = homeState.value.settings
        soundEngine.play(SoundEvent.TAP, s.soundEnabled, s.vibrationEnabled)
    }

    private fun playSound(event: SoundEvent) {
        val s = homeState.value.settings
        soundEngine.play(event, s.soundEnabled, s.vibrationEnabled)
    }

    fun updatePlayerName(name: String) = viewModelScope.launch {
        repository.updatePlayerName(name)
    }

    fun updatePlayerTwoName(name: String) = viewModelScope.launch {
        repository.updatePlayerTwoName(name)
    }

    fun setSoundEnabled(enabled: Boolean) = viewModelScope.launch {
        repository.setSoundEnabled(enabled)
        if (enabled) {
            soundEngine.play(SoundEvent.TAP, soundEnabled = true, vibrationEnabled = homeState.value.settings.vibrationEnabled)
        }
    }

    fun setVibrationEnabled(enabled: Boolean) = viewModelScope.launch {
        repository.setVibrationEnabled(enabled)
        if (enabled) {
            soundEngine.play(SoundEvent.TAP, soundEnabled = false, vibrationEnabled = true)
        }
    }

    fun setDarkThemeEnabled(enabled: Boolean) = viewModelScope.launch {
        playTap()
        repository.setDarkThemeEnabled(enabled)
    }

    fun setUnlockAllStages(enabled: Boolean) = viewModelScope.launch {
        playTap()
        repository.setUnlockAllStages(enabled)
    }

    fun clearMatchHistory() = viewModelScope.launch {
        playTap()
        repository.clearMatchHistory()
    }

    fun setDuelConfigDomain(domain: QuizDomain) {
        playTap()
        _duelConfigDomain.value = domain
    }

    fun setDuelConfigQuestionCount(count: Int) {
        playTap()
        _duelConfigQuestionCount.value = count.coerceIn(10, 30)
    }

    fun consumeDuelNavigation() {
        _navigateToDuelArena.value = false
    }

    // ==================== Non-Repeating Randomized Round Builder (Duels & ALL_MIXED) ====================
    private fun drawFreshRound(domain: QuizDomain, count: Int): List<QuizQuestion> {
        val seen = usedIdsByDomain.getOrPut(domain) { mutableSetOf() }
        val poolSize = IslamicQuestionRepository.questionCountForDomain(domain)
        if (poolSize - seen.size < count) {
            seen.clear()
        }
        val questions = IslamicQuestionRepository.generateProgressiveRound(
            domain = domain,
            count = count,
            excludedIds = seen,
            seed = System.nanoTime() xor System.currentTimeMillis()
        )
        questions.forEach { seen.add(it.id) }
        return questions
    }

    // ==================== Solo Stage Mode (Sequential Stages covering 100% of every domain) ====================
    fun startDomainStage(domain: QuizDomain, stageNumber: Int) {
        if (domain == QuizDomain.ALL_MIXED) {
            startSoloQuiz(domain, 15)
            return
        }
        playTap()
        cancelTimers()
        val questions = IslamicQuestionRepository.getQuestionsForStage(domain, stageNumber)
        if (questions.isEmpty()) return
        val totalStages = IslamicQuestionRepository.stageCountForDomain(domain)
        val settings = homeState.value.settings
        _activeQuiz.value = ActiveQuizState(
            mode = GameMode.SOLO,
            domain = domain,
            stageNumber = stageNumber,
            totalStagesInDomain = totalStages,
            questions = questions,
            currentIndex = 0,
            phase = DuelPhase.BUZZER_LOCKED,
            secondsRemaining = 20,
            maxSecondsForPhase = 20,
            playerOneName = settings.playerName,
            localIsPlayerOne = true,
            activeBuzzerPlayer = 1
        )
        startPhaseTimer(20) {
            onSoloAnswerSelected(-1)
        }
    }

    fun startSoloQuiz(domain: QuizDomain, questionCount: Int = 15) {
        playTap()
        cancelTimers()
        val questions = drawFreshRound(domain, questionCount)
        val settings = homeState.value.settings
        _activeQuiz.value = ActiveQuizState(
            mode = GameMode.SOLO,
            domain = domain,
            stageNumber = null,
            totalStagesInDomain = 0,
            questions = questions,
            currentIndex = 0,
            phase = DuelPhase.BUZZER_LOCKED,
            secondsRemaining = 20,
            maxSecondsForPhase = 20,
            playerOneName = settings.playerName,
            localIsPlayerOne = true,
            activeBuzzerPlayer = 1
        )
        startPhaseTimer(20) {
            onSoloAnswerSelected(-1)
        }
    }

    fun useLifeline(lifeline: LifelineType) {
        val state = _activeQuiz.value ?: return
        if (state.mode != GameMode.SOLO || state.phase != DuelPhase.BUZZER_LOCKED) return
        if (lifeline in state.usedLifelines) return
        val q = state.currentQuestion ?: return
        playTap()

        when (lifeline) {
            LifelineType.FIFTY_FIFTY -> {
                val wrongIndices = q.options.indices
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
                        activeHintText = buildSmartHint(q)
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

    private fun buildSmartHint(q: QuizQuestion): String {
        val answer = q.options.getOrNull(q.correctIndex).orEmpty()
        val sanitized = if (answer.length >= 2) {
            q.explanation.replace(answer, "•••")
        } else {
            q.explanation
        }
        return "تصنيف: ${q.categoryLabel} (${q.difficulty.arabicLabel}) — $sanitized"
    }

    fun onSoloAnswerSelected(optionIndex: Int) {
        val state = _activeQuiz.value ?: return
        if (state.mode != GameMode.SOLO || state.phase != DuelPhase.BUZZER_LOCKED) return
        val q = state.currentQuestion ?: return
        cancelTimers()

        val isCorrect = optionIndex == q.correctIndex
        val newStreak = if (isCorrect) state.playerOneStreak + 1 else 0
        val newMaxStreak = maxOf(state.playerOneMaxStreak, newStreak)
        val delta = if (isCorrect) 1 else 0
        val newScore = state.playerOneScore + delta
        val newCorrect = state.playerOneCorrectCount + if (isCorrect) 1 else 0

        playSound(if (isCorrect) SoundEvent.CORRECT else SoundEvent.WRONG)

        _activeQuiz.update {
            it?.copy(
                phase = DuelPhase.ROUND_FEEDBACK,
                selectedOptionIndex = optionIndex,
                playerOneScore = newScore,
                playerOneStreak = newStreak,
                playerOneMaxStreak = newMaxStreak,
                playerOneCorrectCount = newCorrect,
                lastRoundWinnerPlayer = if (isCorrect) 1 else null,
                lastRoundMessage = when {
                    isCorrect -> "إجابة صحيحة! (+1 نقطة)"
                    optionIndex == -1 -> "انتهى الوقت! راجع الإجابة الصحيحة"
                    else -> "إجابة غير صحيحة — راجع الإجابة الصحيحة"
                }
            )
        }

        roundTransitionJob = viewModelScope.launch {
            delay(1750)
            advanceSoloOrFinish()
        }
    }

    private fun advanceSoloOrFinish() {
        val state = _activeQuiz.value ?: return
        val nextIdx = state.currentIndex + 1
        if (nextIdx >= state.questions.size) {
            val pct = if (state.questions.isNotEmpty()) {
                (state.playerOneCorrectCount * 100) / state.questions.size
            } else 0
            val stars = when {
                pct >= 90 -> 3
                pct >= 70 -> 2
                pct >= 50 -> 1
                else -> 0
            }
            playSound(SoundEvent.VICTORY)
            _activeQuiz.update {
                it?.copy(
                    phase = DuelPhase.MATCH_FINISHED,
                    isFinished = true,
                    earnedStars = stars
                )
            }
            viewModelScope.launch {
                repository.recordSoloRoundResult(
                    domain = state.domain,
                    score = state.playerOneScore,
                    correctCount = state.playerOneCorrectCount,
                    totalQuestions = state.questions.size,
                    maxStreak = state.playerOneMaxStreak
                )
                if (state.stageNumber != null) {
                    repository.recordStageResult(
                        domain = state.domain,
                        stageNumber = state.stageNumber,
                        correctCount = state.playerOneCorrectCount,
                        totalQuestions = state.questions.size
                    )
                }
                repository.saveMatchHistory(
                    MatchHistoryEntity(
                        modeLabel = if (state.stageNumber != null) "مرحلة ${state.stageNumber}" else "فردي",
                        domainId = state.domain.id,
                        domainTitle = state.domain.shortTitle,
                        playerOneName = state.playerOneName,
                        playerTwoName = state.domain.arabicTitle,
                        playerOneScore = state.playerOneScore,
                        playerTwoScore = state.questions.size,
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

    // ==================== Same-Device Local Two-Player Buzzer Mode ====================
    fun startLocalTwoPlayerDuel(
        domain: QuizDomain = _duelConfigDomain.value,
        questionCount: Int = _duelConfigQuestionCount.value
    ) {
        playTap()
        cancelTimers()
        val questions = drawFreshRound(domain, questionCount)
        val settings = homeState.value.settings
        _activeQuiz.value = ActiveQuizState(
            mode = GameMode.LOCAL_TWO_PLAYER,
            domain = domain,
            questions = questions,
            currentIndex = 0,
            phase = DuelPhase.BUZZER_OPEN,
            secondsRemaining = 15,
            maxSecondsForPhase = 15,
            playerOneName = settings.playerName,
            playerTwoName = settings.playerTwoDefaultName,
            localIsPlayerOne = true
        )
        openLocalBuzzerPhase()
    }

    private fun openLocalBuzzerPhase() {
        buzzOpenedAtMs = System.currentTimeMillis()
        startPhaseTimer(15) {
            _activeQuiz.update {
                it?.copy(
                    phase = DuelPhase.ROUND_FEEDBACK,
                    lastRoundWinnerPlayer = null,
                    lastPenalizedPlayer = null,
                    lastRoundMessage = "انتهى الوقت ولم يضغط أحد على الزر"
                )
            }
            scheduleNextLocalDuelQuestion()
        }
    }

    // ==================== Bluetooth Two-Player Buzzer Mode ====================
    fun startBluetoothHosting() {
        playTap()
        bluetoothManager.startHosting(homeState.value.settings.playerName)
    }

    fun connectBluetoothDevice(device: BluetoothDevice) {
        playTap()
        bluetoothManager.connectToDevice(device, homeState.value.settings.playerName)
    }

    fun startBluetoothDuelAsHost() {
        if (bluetoothManager.connectionState.value != BluetoothConnectionState.CONNECTED ||
            !bluetoothManager.isHost.value
        ) return

        playTap()
        val domain = _duelConfigDomain.value
        val qCount = _duelConfigQuestionCount.value
        val questions = drawFreshRound(domain, qCount)
        val hostName = homeState.value.settings.playerName
        val guestName = bluetoothManager.remotePlayerName.value

        bluetoothManager.sendPacket(
            DuelPacket.StartMatch(
                domainId = domain.id,
                hostName = hostName,
                guestName = guestName,
                questions = questions
            )
        )

        initBluetoothMatchState(
            domain = domain,
            hostName = hostName,
            guestName = guestName,
            questions = questions,
            isHost = true
        )
        _navigateToDuelArena.value = true
    }

    private fun initBluetoothMatchState(
        domain: QuizDomain,
        hostName: String,
        guestName: String,
        questions: List<QuizQuestion>,
        isHost: Boolean
    ) {
        cancelTimers()
        _activeQuiz.value = ActiveQuizState(
            mode = GameMode.BLUETOOTH_DUEL,
            domain = domain,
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
                val q = state.currentQuestion ?: return@startPhaseTimer
                val result = DuelPacket.RoundResult(
                    questionIndex = state.currentIndex,
                    pointWinnerIsHost = null,
                    penalizedIsHost = null,
                    selectedOptionIndex = -1,
                    correctIndex = q.correctIndex,
                    hostScore = state.playerOneScore,
                    guestScore = state.playerTwoScore,
                    explanation = q.explanation,
                    customMessage = "انتهى الوقت ولم يضغط أحد على الزر"
                )
                bluetoothManager.sendPacket(result)
                applyBluetoothRoundResult(result)
            }
        }
    }

    // ==================== Buzzer & 5-Second Steal Handling ====================
    fun onBuzzerPressed(playerNumber: Int = 1) {
        val state = _activeQuiz.value ?: return
        when (state.phase) {
            DuelPhase.BUZZER_OPEN -> handleInitialBuzzerPress(state, playerNumber)
            DuelPhase.STEAL_BUZZER_OPEN -> handleStealBuzzerPress(state, playerNumber)
            else -> Unit
        }
    }

    private fun handleInitialBuzzerPress(state: ActiveQuizState, playerNumber: Int) {
        if (state.mode == GameMode.LOCAL_TWO_PLAYER) {
            playSound(SoundEvent.BUZZER)
            cancelTimers()
            _activeQuiz.update {
                it?.copy(
                    phase = DuelPhase.BUZZER_LOCKED,
                    activeBuzzerPlayer = playerNumber,
                    lastPenalizedPlayer = null,
                    secondsRemaining = 10,
                    maxSecondsForPhase = 10
                )
            }
            startPhaseTimer(10) { onDuelAnswerSelected(-1) }
            return
        }

        if (state.mode == GameMode.BLUETOOTH_DUEL) {
            if (state.localIsPlayerOne) {
                cancelTimers()
                bluetoothManager.sendPacket(
                    DuelPacket.BuzzerLocked(
                        questionIndex = state.currentIndex,
                        winnerIsHost = true
                    )
                )
                applyBuzzerLocked(winnerIsHost = true)
            } else {
                if (state.isWaitingBuzzerAck) return
                playSound(SoundEvent.BUZZER)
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

    private fun handleStealBuzzerPress(state: ActiveQuizState, playerNumber: Int) {
        val penalized = state.lastPenalizedPlayer ?: return
        val eligibleStealer = if (penalized == 1) 2 else 1

        if (state.mode == GameMode.LOCAL_TWO_PLAYER) {
            if (playerNumber != eligibleStealer) return
            playSound(SoundEvent.BUZZER)
            cancelTimers()
            _activeQuiz.update {
                it?.copy(
                    phase = DuelPhase.STEAL_ANSWER_LOCKED,
                    activeBuzzerPlayer = eligibleStealer,
                    secondsRemaining = 8,
                    maxSecondsForPhase = 8
                )
            }
            startPhaseTimer(8) { onDuelAnswerSelected(-1) }
            return
        }

        if (state.mode == GameMode.BLUETOOTH_DUEL) {
            val localPlayer = if (state.localIsPlayerOne) 1 else 2
            if (localPlayer != eligibleStealer) return

            if (state.localIsPlayerOne) {
                cancelTimers()
                bluetoothManager.sendPacket(
                    DuelPacket.StealAnswerLocked(
                        questionIndex = state.currentIndex,
                        stealerIsHost = true
                    )
                )
                applyStealAnswerLocked(stealerIsHost = true)
            } else {
                if (state.isWaitingBuzzerAck) return
                playSound(SoundEvent.BUZZER)
                _activeQuiz.update { it?.copy(isWaitingBuzzerAck = true) }
                bluetoothManager.sendPacket(
                    DuelPacket.StealBuzzerPress(questionIndex = state.currentIndex)
                )
            }
        }
    }

    private fun applyBuzzerLocked(winnerIsHost: Boolean) {
        cancelTimers()
        playSound(SoundEvent.BUZZER)
        _activeQuiz.update {
            it?.copy(
                phase = DuelPhase.BUZZER_LOCKED,
                activeBuzzerPlayer = if (winnerIsHost) 1 else 2,
                lastPenalizedPlayer = null,
                isWaitingBuzzerAck = false,
                secondsRemaining = 10,
                maxSecondsForPhase = 10
            )
        }
        startPhaseTimer(10) {
            val current = _activeQuiz.value ?: return@startPhaseTimer
            if (current.mode == GameMode.BLUETOOTH_DUEL && current.localIsPlayerOne) {
                evaluateBluetoothAnswer(optionIndex = -1)
            }
        }
    }

    private fun applyStealBuzzerOpen(packet: DuelPacket.StealBuzzerOpen) {
        cancelTimers()
        playSound(SoundEvent.STEAL_ALERT)
        val wrongPlayerNum = if (packet.wrongPlayerIsHost) 1 else 2
        _activeQuiz.update { state ->
            if (state == null) return@update null
            val disabled = if (packet.wrongOptionIndex in 0..3) {
                state.disabledOptionIndices + packet.wrongOptionIndex
            } else state.disabledOptionIndices
            state.copy(
                phase = DuelPhase.STEAL_BUZZER_OPEN,
                activeBuzzerPlayer = null,
                lastPenalizedPlayer = wrongPlayerNum,
                isWaitingBuzzerAck = false,
                disabledOptionIndices = disabled,
                selectedOptionIndex = null,
                playerOneScore = packet.hostScore,
                playerTwoScore = packet.guestScore,
                playerOneStreak = if (wrongPlayerNum == 1) 0 else state.playerOneStreak,
                playerTwoStreak = if (wrongPlayerNum == 2) 0 else state.playerTwoStreak,
                secondsRemaining = 5,
                maxSecondsForPhase = 5
            )
        }
        startPhaseTimer(5) {
            val cur = _activeQuiz.value ?: return@startPhaseTimer
            if (cur.mode == GameMode.BLUETOOTH_DUEL && cur.localIsPlayerOne) {
                val q = cur.currentQuestion ?: return@startPhaseTimer
                val wrongName = if (cur.lastPenalizedPlayer == 1) cur.playerOneName else cur.playerTwoName
                val result = DuelPacket.RoundResult(
                    questionIndex = cur.currentIndex,
                    pointWinnerIsHost = null,
                    penalizedIsHost = cur.lastPenalizedPlayer == 1,
                    selectedOptionIndex = -1,
                    correctIndex = q.correctIndex,
                    hostScore = cur.playerOneScore,
                    guestScore = cur.playerTwoScore,
                    explanation = q.explanation,
                    customMessage = "خُصمت نقطة من $wrongName وانتهت فرصة الـ 5 ثوانٍ"
                )
                bluetoothManager.sendPacket(result)
                applyBluetoothRoundResult(result)
            }
        }
    }

    private fun applyStealAnswerLocked(stealerIsHost: Boolean) {
        cancelTimers()
        playSound(SoundEvent.BUZZER)
        _activeQuiz.update {
            it?.copy(
                phase = DuelPhase.STEAL_ANSWER_LOCKED,
                activeBuzzerPlayer = if (stealerIsHost) 1 else 2,
                isWaitingBuzzerAck = false,
                secondsRemaining = 8,
                maxSecondsForPhase = 8
            )
        }
        startPhaseTimer(8) {
            val cur = _activeQuiz.value ?: return@startPhaseTimer
            if (cur.mode == GameMode.BLUETOOTH_DUEL && cur.localIsPlayerOne) {
                evaluateBluetoothAnswer(optionIndex = -1)
            }
        }
    }

    // ==================== Duel Answer Evaluation (+1 / -1) ====================
    fun onDuelAnswerSelected(optionIndex: Int) {
        val state = _activeQuiz.value ?: return
        if (state.phase != DuelPhase.BUZZER_LOCKED && state.phase != DuelPhase.STEAL_ANSWER_LOCKED) return
        val activePlayer = state.activeBuzzerPlayer ?: return

        if (state.mode == GameMode.LOCAL_TWO_PLAYER) {
            evaluateLocalTwoPlayerAnswer(optionIndex, activePlayer)
            return
        }

        if (state.mode == GameMode.BLUETOOTH_DUEL) {
            val localPlayerNum = if (state.localIsPlayerOne) 1 else 2
            if (activePlayer != localPlayerNum) return
            if (state.localIsPlayerOne) {
                evaluateBluetoothAnswer(optionIndex)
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
        val isCorrect = optionIndex == q.correctIndex

        if (isCorrect) {
            playSound(SoundEvent.CORRECT)
            val p1Score = if (activePlayer == 1) state.playerOneScore + 1 else state.playerOneScore
            val p2Score = if (activePlayer == 2) state.playerTwoScore + 1 else state.playerTwoScore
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
                    lastRoundMessage = "أصاب $winnerName! (+1 نقطة)"
                )
            }
            scheduleNextLocalDuelQuestion()
        } else {
            val p1Score = if (activePlayer == 1) state.playerOneScore - 1 else state.playerOneScore
            val p2Score = if (activePlayer == 2) state.playerTwoScore - 1 else state.playerTwoScore
            val wrongName = if (activePlayer == 1) state.playerOneName else state.playerTwoName

            if (state.phase == DuelPhase.BUZZER_LOCKED) {
                playSound(SoundEvent.WRONG)
                val updatedDisabled = if (optionIndex in q.options.indices) {
                    state.disabledOptionIndices + optionIndex
                } else state.disabledOptionIndices

                _activeQuiz.update {
                    it?.copy(
                        phase = DuelPhase.STEAL_BUZZER_OPEN,
                        activeBuzzerPlayer = null,
                        lastPenalizedPlayer = activePlayer,
                        playerOneScore = p1Score,
                        playerTwoScore = p2Score,
                        playerOneStreak = if (activePlayer == 1) 0 else it.playerOneStreak,
                        playerTwoStreak = if (activePlayer == 2) 0 else it.playerTwoStreak,
                        disabledOptionIndices = updatedDisabled,
                        selectedOptionIndex = null,
                        secondsRemaining = 5,
                        maxSecondsForPhase = 5
                    )
                }
                viewModelScope.launch {
                    delay(260)
                    if (_activeQuiz.value?.phase == DuelPhase.STEAL_BUZZER_OPEN) {
                        playSound(SoundEvent.STEAL_ALERT)
                    }
                }
                startPhaseTimer(5) {
                    _activeQuiz.update {
                        it?.copy(
                            phase = DuelPhase.ROUND_FEEDBACK,
                            lastRoundWinnerPlayer = null,
                            lastRoundMessage = "خُصمت نقطة من $wrongName (-1) ولم يُضغط زر الفرصة"
                        )
                    }
                    scheduleNextLocalDuelQuestion()
                }
            } else {
                playSound(SoundEvent.WRONG)
                _activeQuiz.update {
                    it?.copy(
                        phase = DuelPhase.ROUND_FEEDBACK,
                        selectedOptionIndex = optionIndex,
                        playerOneScore = p1Score,
                        playerTwoScore = p2Score,
                        playerOneStreak = 0,
                        playerTwoStreak = 0,
                        lastRoundWinnerPlayer = null,
                        lastRoundMessage = "خُصمت نقطة من $wrongName (-1) أيضًا! راجع الإجابة الصحيحة"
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
                playSound(SoundEvent.VICTORY)
                _activeQuiz.update { it?.copy(phase = DuelPhase.MATCH_FINISHED, isFinished = true) }
                repository.saveMatchHistory(
                    MatchHistoryEntity(
                        modeLabel = "ثنائي",
                        domainId = state.domain.id,
                        domainTitle = state.domain.shortTitle,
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
                        lastPenalizedPlayer = null,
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

    private fun evaluateBluetoothAnswer(optionIndex: Int) {
        val state = _activeQuiz.value ?: return
        if (!state.localIsPlayerOne) return
        val q = state.currentQuestion ?: return
        val activePlayer = state.activeBuzzerPlayer ?: return
        cancelTimers()

        val isCorrect = optionIndex == q.correctIndex
        if (isCorrect) {
            val p1Score = if (activePlayer == 1) state.playerOneScore + 1 else state.playerOneScore
            val p2Score = if (activePlayer == 2) state.playerTwoScore + 1 else state.playerTwoScore
            val winnerName = if (activePlayer == 1) state.playerOneName else state.playerTwoName
            val packet = DuelPacket.RoundResult(
                questionIndex = state.currentIndex,
                pointWinnerIsHost = (activePlayer == 1),
                penalizedIsHost = null,
                selectedOptionIndex = optionIndex,
                correctIndex = q.correctIndex,
                hostScore = p1Score,
                guestScore = p2Score,
                explanation = q.explanation,
                customMessage = "أصاب $winnerName! (+1 نقطة)"
            )
            bluetoothManager.sendPacket(packet)
            applyBluetoothRoundResult(packet)
        } else {
            val p1Score = if (activePlayer == 1) state.playerOneScore - 1 else state.playerOneScore
            val p2Score = if (activePlayer == 2) state.playerTwoScore - 1 else state.playerTwoScore

            if (state.phase == DuelPhase.BUZZER_LOCKED) {
                val stealPacket = DuelPacket.StealBuzzerOpen(
                    questionIndex = state.currentIndex,
                    wrongPlayerIsHost = (activePlayer == 1),
                    wrongOptionIndex = optionIndex,
                    hostScore = p1Score,
                    guestScore = p2Score
                )
                bluetoothManager.sendPacket(stealPacket)
                applyStealBuzzerOpen(stealPacket)
            } else {
                val wrongName = if (activePlayer == 1) state.playerOneName else state.playerTwoName
                val packet = DuelPacket.RoundResult(
                    questionIndex = state.currentIndex,
                    pointWinnerIsHost = null,
                    penalizedIsHost = (activePlayer == 1),
                    selectedOptionIndex = optionIndex,
                    correctIndex = q.correctIndex,
                    hostScore = p1Score,
                    guestScore = p2Score,
                    explanation = q.explanation,
                    customMessage = "خُصمت نقطة من $wrongName (-1) أيضًا!"
                )
                bluetoothManager.sendPacket(packet)
                applyBluetoothRoundResult(packet)
            }
        }
    }

    private fun applyBluetoothRoundResult(packet: DuelPacket.RoundResult) {
        cancelTimers()
        val state = _activeQuiz.value ?: return
        val winnerNum = when (packet.pointWinnerIsHost) {
            true -> 1
            false -> 2
            null -> null
        }
        val penalizedNum = when (packet.penalizedIsHost) {
            true -> 1
            false -> 2
            null -> null
        }
        val localPlayerNum = if (state.localIsPlayerOne) 1 else 2
        if (winnerNum == localPlayerNum) {
            playSound(SoundEvent.CORRECT)
        } else {
            playSound(SoundEvent.WRONG)
        }

        _activeQuiz.update {
            it?.copy(
                phase = DuelPhase.ROUND_FEEDBACK,
                selectedOptionIndex = packet.selectedOptionIndex,
                playerOneScore = packet.hostScore,
                playerTwoScore = packet.guestScore,
                playerOneStreak = if (winnerNum == 1) it.playerOneStreak + 1 else 0,
                playerTwoStreak = if (winnerNum == 2) it.playerTwoStreak + 1 else 0,
                playerOneCorrectCount = it.playerOneCorrectCount + if (winnerNum == 1) 1 else 0,
                playerTwoCorrectCount = it.playerTwoCorrectCount + if (winnerNum == 2) 1 else 0,
                lastRoundWinnerPlayer = winnerNum,
                lastPenalizedPlayer = penalizedNum,
                lastRoundMessage = packet.customMessage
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
                lastPenalizedPlayer = null,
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
        playSound(SoundEvent.VICTORY)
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
                    domainId = state.domain.id,
                    domainTitle = state.domain.shortTitle,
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
                        val domain = QuizDomain.fromId(packet.domainId)
                        initBluetoothMatchState(
                            domain = domain,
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
                            evaluateBluetoothAnswer(packet.optionIndex)
                        }
                    }
                    is DuelPacket.StealBuzzerOpen -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (!cur.localIsPlayerOne && cur.currentIndex == packet.questionIndex) {
                            applyStealBuzzerOpen(packet)
                        }
                    }
                    is DuelPacket.StealBuzzerPress -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (cur.localIsPlayerOne &&
                            cur.phase == DuelPhase.STEAL_BUZZER_OPEN &&
                            cur.lastPenalizedPlayer == 1 &&
                            cur.currentIndex == packet.questionIndex
                        ) {
                            bluetoothManager.sendPacket(
                                DuelPacket.StealAnswerLocked(
                                    questionIndex = cur.currentIndex,
                                    stealerIsHost = false
                                )
                            )
                            applyStealAnswerLocked(stealerIsHost = false)
                        }
                    }
                    is DuelPacket.StealAnswerLocked -> {
                        val cur = _activeQuiz.value ?: return@collect
                        if (!cur.localIsPlayerOne && cur.currentIndex == packet.questionIndex) {
                            applyStealAnswerLocked(stealerIsHost = packet.stealerIsHost)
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
                if (remaining in 1..5) {
                    playSound(SoundEvent.TICK)
                }
                _activeQuiz.update { it?.copy(secondsRemaining = remaining) }
            }
            onExpire()
        }
    }

    fun exitActiveQuiz() {
        playTap()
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
        soundEngine.release()
    }
}
