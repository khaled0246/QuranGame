package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Filter2
import androidx.compose.material.icons.filled.HourglassTop
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DuelPhase
import com.example.model.GameMode
import com.example.model.LifelineType
import com.example.ui.components.BuzzerActionButton
import com.example.ui.components.DuelScoreboardHeader
import com.example.ui.components.TopCountdownBar
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.WrongRed
import com.example.viewmodel.ActiveQuizState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizArenaScreen(
    state: ActiveQuizState?,
    onBuzz: (Int) -> Unit,
    onSelectOption: (Int) -> Unit,
    onUseLifeline: (LifelineType) -> Unit,
    onReplay: () -> Unit,
    onExit: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler {
        onExit()
    }

    if (state == null) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Button(onClick = onExit) { Text("العودة") }
        }
        return
    }

    if (state.isFinished || state.phase == DuelPhase.MATCH_FINISHED) {
        MatchResultView(
            state = state,
            onReplay = onReplay,
            onExit = onExit,
            modifier = modifier
        )
        return
    }

    val question = state.currentQuestion
    val localPlayerNumber = if (state.localIsPlayerOne) 1 else 2
    val isLocalTurnToAnswer = when (state.mode) {
        GameMode.SOLO -> true
        GameMode.LOCAL_TWO_PLAYER -> state.phase == DuelPhase.BUZZER_LOCKED || state.phase == DuelPhase.STEAL_OPPORTUNITY
        GameMode.BLUETOOTH_DUEL -> {
            (state.phase == DuelPhase.BUZZER_LOCKED || state.phase == DuelPhase.STEAL_OPPORTUNITY) &&
                state.activeBuzzerPlayer == localPlayerNumber
        }
    }

    val phaseLabel = when (state.phase) {
        DuelPhase.BUZZER_OPEN -> "سباق الضغط أولاً!"
        DuelPhase.BUZZER_LOCKED -> {
            if (state.mode == GameMode.SOLO) "وقت الإجابة"
            else if (isLocalTurnToAnswer) "دورك! اختر الإجابة الآن"
            else "بانتظار إجابة ${if (state.activeBuzzerPlayer == 1) state.playerOneName else state.playerTwoName}"
        }
        DuelPhase.STEAL_OPPORTUNITY -> "فرصة الرد السريع!"
        DuelPhase.ROUND_FEEDBACK -> "نتيجة السؤال"
        else -> "تحدي القرآن"
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "المستوى ${state.levelId} • المرحلة ${state.stageNumber}",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "سؤال ${state.currentIndex + 1} / ${state.questions.size}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onExit,
                        modifier = Modifier.testTag("arena_exit_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "خروج من التحدي"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // 1. TOP COUNTDOWN BAR (Always prominent at the top)
                item {
                    TopCountdownBar(
                        secondsRemaining = state.secondsRemaining,
                        maxSeconds = state.maxSecondsForPhase,
                        phaseLabel = phaseLabel
                    )
                }

                // 2. SCOREBOARD (2-Player Duel vs Solo)
                item {
                    if (state.mode == GameMode.SOLO) {
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "النقاط: ${state.playerOneScore}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "صحيح: ${state.playerOneCorrectCount}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CorrectGreen
                                )
                                Text(
                                    text = "سلسلة: ${state.playerOneStreak} 🔥",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    } else {
                        DuelScoreboardHeader(
                            playerOneName = state.playerOneName,
                            playerTwoName = state.playerTwoName,
                            playerOneScore = state.playerOneScore,
                            playerTwoScore = state.playerTwoScore,
                            playerOneStreak = state.playerOneStreak,
                            playerTwoStreak = state.playerTwoStreak,
                            activePlayer = state.activeBuzzerPlayer
                        )
                    }
                }

                // 3. QUESTION & QURAN VERSE CARD
                if (question != null) {
                    item {
                        Card(
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.secondaryContainer
                                ) {
                                    Text(
                                        text = question.category.arabicLabel,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = question.prompt,
                                    style = MaterialTheme.typography.titleLarge,
                                    textAlign = TextAlign.Center,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                if (!question.verseSnippet.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(14.dp))
                                    Surface(
                                        shape = RoundedCornerShape(18.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "﴿ ${question.verseSnippet} ﴾",
                                            style = MaterialTheme.typography.headlineSmall.copy(
                                                fontFamily = AmiriFontFamily,
                                                fontSize = 24.sp,
                                                lineHeight = 38.sp
                                            ),
                                            textAlign = TextAlign.Center,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                                        )
                                    }
                                }
                                if (state.activeHintText != null) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.secondaryContainer
                                    ) {
                                        Text(
                                            text = "تلميح: ${state.activeHintText}",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // 4. SOLO LIFELINES BAR
                    if (state.mode == GameMode.SOLO && state.phase == DuelPhase.BUZZER_LOCKED) {
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                LifelineButton(
                                    label = "حذف 2",
                                    icon = Icons.Filled.Filter2,
                                    used = LifelineType.FIFTY_FIFTY in state.usedLifelines,
                                    onClick = { onUseLifeline(LifelineType.FIFTY_FIFTY) },
                                    modifier = Modifier.weight(1f)
                                )
                                LifelineButton(
                                    label = "تلميح",
                                    icon = Icons.Filled.Lightbulb,
                                    used = LifelineType.HINT in state.usedLifelines,
                                    onClick = { onUseLifeline(LifelineType.HINT) },
                                    modifier = Modifier.weight(1f)
                                )
                                LifelineButton(
                                    label = "+10 ث",
                                    icon = Icons.Filled.AccessTime,
                                    used = LifelineType.EXTRA_TIME in state.usedLifelines,
                                    onClick = { onUseLifeline(LifelineType.EXTRA_TIME) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }

                    // 5. BUZZER BUTTON(S) WHEN BUZZER IS OPEN (Options hidden until pressed!)
                    if (state.phase == DuelPhase.BUZZER_OPEN) {
                        item {
                            if (state.mode == GameMode.BLUETOOTH_DUEL) {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    BuzzerActionButton(
                                        label = if (state.isWaitingBuzzerAck) "جاري تثبيت الأسبقية..." else "اضغط للإجابة أولاً!",
                                        subtitle = "ستظهر لك الاختيارات فور ضغطك قبل منافسك",
                                        enabled = !state.isWaitingBuzzerAck,
                                        buttonColor = MaterialTheme.colorScheme.primary,
                                        tag = "bluetooth_buzzer_button",
                                        onClick = { onBuzz(localPlayerNumber) }
                                    )
                                }
                            } else if (state.mode == GameMode.LOCAL_TWO_PLAYER) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    BuzzerActionButton(
                                        label = "زر ${state.playerOneName}",
                                        subtitle = "اضغط هنا أولاً لكشف الاختيارات",
                                        enabled = true,
                                        buttonColor = MaterialTheme.colorScheme.primary,
                                        tag = "p1_buzzer_button",
                                        onClick = { onBuzz(1) }
                                    )
                                    BuzzerActionButton(
                                        label = "زر ${state.playerTwoName}",
                                        subtitle = "اضغط هنا أولاً لكشف الاختيارات",
                                        enabled = true,
                                        buttonColor = MaterialTheme.colorScheme.tertiary,
                                        tag = "p2_buzzer_button",
                                        onClick = { onBuzz(2) }
                                    )
                                }
                            }
                        }
                    }

                    // 6. OPPONENT WAITING BANNER (when opponent pressed buzzer first in Bluetooth Duel)
                    if (state.mode == GameMode.BLUETOOTH_DUEL &&
                        (state.phase == DuelPhase.BUZZER_LOCKED || state.phase == DuelPhase.STEAL_OPPORTUNITY) &&
                        !isLocalTurnToAnswer
                    ) {
                        item {
                            val holderName = if (state.activeBuzzerPlayer == 1) state.playerOneName else state.playerTwoName
                            Card(
                                shape = RoundedCornerShape(22.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
                                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.tertiary)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.HourglassTop,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(40.dp)
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = "سبقك $holderName بالضغط!",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold,
                                        textAlign = TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "تظهر الاختيارات الآن على شاشته. إذا أخطأ فستحصل على فرصة الرد السريع!",
                                        style = MaterialTheme.typography.bodyMedium,
                                        textAlign = TextAlign.Center,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                            }
                        }
                    }

                    // 7. OPTIONS LIST (Revealed ONLY to buzzer winner, steal player, or Solo)
                    val showOptions = isLocalTurnToAnswer || state.phase == DuelPhase.ROUND_FEEDBACK
                    if (showOptions) {
                        item {
                            AnimatedVisibility(
                                visible = true,
                                enter = fadeIn() + scaleIn(initialScale = 0.96f),
                                exit = fadeOut()
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    if (state.mode != GameMode.SOLO && state.phase != DuelPhase.ROUND_FEEDBACK) {
                                        val activeName = if (state.activeBuzzerPlayer == 1) state.playerOneName else state.playerTwoName
                                        Text(
                                            text = if (state.phase == DuelPhase.STEAL_OPPORTUNITY) {
                                                "فرصة الرد لـ $activeName — اختر الإجابة الصحيحة:"
                                            } else {
                                                "دور $activeName — اختر الإجابة الصحيحة:"
                                            },
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }

                                    val arabicLetters = listOf("أ", "ب", "ج", "د")
                                    question.options.forEachIndexed { idx, optionText ->
                                        val isDisabled = idx in state.disabledOptionIndices
                                        val isFeedback = state.phase == DuelPhase.ROUND_FEEDBACK
                                        val isCorrectOption = idx == question.correctIndex
                                        val isSelected = idx == state.selectedOptionIndex

                                        val bgColor = when {
                                            isFeedback && isCorrectOption -> CorrectGreen.copy(alpha = 0.16f)
                                            isFeedback && isSelected && !isCorrectOption -> WrongRed.copy(alpha = 0.16f)
                                            isDisabled -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                                            else -> MaterialTheme.colorScheme.surface
                                        }
                                        val borderColor = when {
                                            isFeedback && isCorrectOption -> CorrectGreen
                                            isFeedback && isSelected && !isCorrectOption -> WrongRed
                                            else -> MaterialTheme.colorScheme.outlineVariant
                                        }

                                        Card(
                                            shape = RoundedCornerShape(16.dp),
                                            colors = CardDefaults.cardColors(containerColor = bgColor),
                                            border = BorderStroke(
                                                width = if (isFeedback && (isCorrectOption || isSelected)) 2.dp else 1.dp,
                                                color = borderColor
                                            ),
                                            onClick = {
                                                if (!isFeedback && !isDisabled && isLocalTurnToAnswer) {
                                                    onSelectOption(idx)
                                                }
                                            },
                                            enabled = !isFeedback && !isDisabled && isLocalTurnToAnswer,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .minimumInteractiveComponentSize()
                                                .testTag("option_button_$idx")
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = 14.dp, vertical = 14.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(34.dp)
                                                        .clip(CircleShape)
                                                        .background(
                                                            if (isFeedback && isCorrectOption) CorrectGreen
                                                            else MaterialTheme.colorScheme.primaryContainer
                                                        ),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(
                                                        text = arabicLetters.getOrElse(idx) { "${idx + 1}" },
                                                        style = MaterialTheme.typography.titleMedium,
                                                        fontWeight = FontWeight.Bold,
                                                        color = if (isFeedback && isCorrectOption) Color.White else MaterialTheme.colorScheme.primary
                                                    )
                                                }
                                                Spacer(modifier = Modifier.width(12.dp))
                                                Text(
                                                    text = optionText,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    color = if (isDisabled) MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f)
                                                    else MaterialTheme.colorScheme.onSurface,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                if (isFeedback && isCorrectOption) {
                                                    Icon(
                                                        imageVector = Icons.Filled.CheckCircle,
                                                        contentDescription = "الإجابة الصحيحة",
                                                        tint = CorrectGreen
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // 8. ROUND FEEDBACK BANNER
                    if (state.phase == DuelPhase.ROUND_FEEDBACK) {
                        item {
                            val hasWinner = state.lastRoundWinnerPlayer != null
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (hasWinner) {
                                        CorrectGreen.copy(alpha = 0.14f)
                                    } else {
                                        MaterialTheme.colorScheme.secondaryContainer
                                    }
                                ),
                                border = BorderStroke(
                                    1.dp,
                                    if (hasWinner) CorrectGreen else MaterialTheme.colorScheme.secondary
                                )
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp)
                                ) {
                                    Text(
                                        text = state.lastRoundMessage,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (hasWinner) CorrectGreen else MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "المرجع: ${question.reference}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LifelineButton(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    used: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilledTonalButton(
        onClick = onClick,
        enabled = !used,
        modifier = modifier.minimumInteractiveComponentSize(),
        shape = RoundedCornerShape(12.dp),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = label, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
private fun MatchResultView(
    state: ActiveQuizState,
    onReplay: () -> Unit,
    onExit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 520.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                if (state.mode == GameMode.SOLO) {
                    val ratio = if (state.questions.isNotEmpty()) {
                        state.playerOneCorrectCount.toFloat() / state.questions.size
                    } else 0f
                    val stars = when {
                        ratio >= 0.9f -> 3
                        ratio >= 0.7f -> 2
                        ratio >= 0.5f -> 1
                        else -> 0
                    }

                    Text(
                        text = if (stars >= 1) "أتممت المرحلة بنجاح!" else "حاول مرة أخرى",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (s in 1..3) {
                            Icon(
                                imageVector = if (s <= stars) Icons.Filled.Star else Icons.Outlined.StarBorder,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(36.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "الإجابات الصحيحة: ${state.playerOneCorrectCount} من ${state.questions.size}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "مجموع النقاط: ${state.playerOneScore}",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    val title = when {
                        state.playerOneScore > state.playerTwoScore -> "الفائز: ${state.playerOneName}!"
                        state.playerTwoScore > state.playerOneScore -> "الفائز: ${state.playerTwoName}!"
                        else -> "تعادل رائع بينكما!"
                    }
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    DuelScoreboardHeader(
                        playerOneName = state.playerOneName,
                        playerTwoName = state.playerTwoName,
                        playerOneScore = state.playerOneScore,
                        playerTwoScore = state.playerTwoScore,
                        playerOneStreak = state.playerOneStreak,
                        playerTwoStreak = state.playerTwoStreak,
                        activePlayer = when {
                            state.playerOneScore > state.playerTwoScore -> 1
                            state.playerTwoScore > state.playerOneScore -> 2
                            else -> null
                        }
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onExit,
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("result_exit_button")
                    ) {
                        Text("العودة")
                    }
                    if (state.mode != GameMode.BLUETOOTH_DUEL || state.localIsPlayerOne) {
                        Button(
                            onClick = onReplay,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("result_replay_button"),
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                        ) {
                            Text("العب مجدداً")
                        }
                    }
                }
            }
        }
    }
}
