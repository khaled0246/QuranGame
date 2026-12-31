package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Filter2
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MoreTime
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DuelPhase
import com.example.model.GameMode
import com.example.model.LifelineType
import com.example.ui.components.AuroraAnimatedBackground
import com.example.ui.components.BuzzerActionButton
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.DuelScoreboardHeader
import com.example.ui.components.ModernActionButton
import com.example.ui.components.TopCountdownBar
import com.example.ui.components.formatSignedScore
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.StarGold
import com.example.ui.theme.VividCoral
import com.example.ui.theme.WrongRed
import com.example.ui.theme.domainGradient
import com.example.viewmodel.ActiveQuizState

@Composable
fun QuizArenaScreen(
    state: ActiveQuizState?,
    onBuzz: (Int) -> Unit,
    onSelectOption: (Int) -> Unit,
    onUseLifeline: (LifelineType) -> Unit,
    onNextStage: () -> Unit,
    onReplay: () -> Unit,
    onExit: () -> Unit
) {
    BackHandler { onExit() }

    if (state == null) {
        AuroraAnimatedBackground {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("لا توجد جولة نشطة حالياً", style = MaterialTheme.typography.titleLarge)
                    ModernActionButton(
                        text = "العودة للرئيسية",
                        onClick = onExit,
                        modifier = Modifier.width(200.dp)
                    )
                }
            }
        }
        return
    }

    if (state.isFinished || state.phase == DuelPhase.MATCH_FINISHED) {
        MatchSummaryView(
            state = state,
            onNextStage = onNextStage,
            onReplay = onReplay,
            onExit = onExit
        )
        return
    }

    val question = state.currentQuestion ?: return
    val grad = domainGradient(state.domain)
    val localPlayerNum = if (state.localIsPlayerOne) 1 else 2
    val isDuel = state.mode != GameMode.SOLO
    val isStealOpen = state.phase == DuelPhase.STEAL_BUZZER_OPEN
    val isStealLocked = state.phase == DuelPhase.STEAL_ANSWER_LOCKED
    val activePlayerName = when (state.activeBuzzerPlayer) {
        1 -> state.playerOneName
        2 -> state.playerTwoName
        else -> ""
    }
    val penalizedName = when (state.lastPenalizedPlayer) {
        1 -> state.playerOneName
        2 -> state.playerTwoName
        else -> ""
    }
    val eligibleStealer = when (state.lastPenalizedPlayer) {
        1 -> 2
        2 -> 1
        else -> null
    }
    val eligibleStealerName = when (eligibleStealer) {
        1 -> state.playerOneName
        2 -> state.playerTwoName
        else -> ""
    }

    val headerPillText = if (state.stageNumber != null) {
        "${state.domain.shortTitle} • م${state.stageNumber} • ${state.currentIndex + 1}/${state.questions.size}"
    } else {
        "${state.domain.shortTitle} • ${state.currentIndex + 1}/${state.questions.size}"
    }

    val phaseLabel = when (state.phase) {
        DuelPhase.BUZZER_OPEN -> "من الأسرع في الضغط؟"
        DuelPhase.BUZZER_LOCKED -> if (state.mode == GameMode.SOLO) {
            "السؤال ${state.currentIndex + 1} من ${state.questions.size}"
        } else {
            "إجابة: $activePlayerName"
        }
        DuelPhase.STEAL_BUZZER_OPEN -> "فرصة خطف خلال 5 ثوانٍ!"
        DuelPhase.STEAL_ANSWER_LOCKED -> "فرصة: $activePlayerName"
        DuelPhase.ROUND_FEEDBACK -> "نتيجة السؤال"
        DuelPhase.MATCH_FINISHED -> "انتهت الجولة"
    }

    AuroraAnimatedBackground {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 700.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = onExit,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.72f))
                                .testTag("arena_exit_button")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "خروج")
                        }
                        Surface(
                            shape = CircleShape,
                            color = grad.start.copy(alpha = 0.22f),
                            border = BorderStroke(1.2.dp, grad.start.copy(alpha = 0.65f))
                        ) {
                            Text(
                                text = headerPillText,
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                        DifficultyBadge(difficulty = question.difficulty)
                    }
                }

                // Scoreboard
                item {
                    if (isDuel) {
                        DuelScoreboardHeader(
                            playerOneName = state.playerOneName,
                            playerTwoName = state.playerTwoName,
                            playerOneScore = state.playerOneScore,
                            playerTwoScore = state.playerTwoScore,
                            playerOneStreak = state.playerOneStreak,
                            playerTwoStreak = state.playerTwoStreak,
                            activePlayer = state.activeBuzzerPlayer,
                            penalizedPlayer = if (isStealOpen) state.lastPenalizedPlayer else null
                        )
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(Brush.horizontalGradient(listOf(grad.start, grad.end)))
                                    .padding(horizontal = 14.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = "الإجابات الصحيحة: ${state.playerOneCorrectCount}/${state.questions.size}",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = Color.White
                                )
                            }
                            if (state.playerOneStreak >= 2) {
                                Box(
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .background(Brush.horizontalGradient(listOf(RadiantGold, VividCoral)))
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = "سلسلة ${state.playerOneStreak}",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = Color.White
                                    )
                                }
                            }
                        }
                    }
                }

                // Countdown
                item {
                    TopCountdownBar(
                        secondsRemaining = state.secondsRemaining,
                        maxSeconds = state.maxSecondsForPhase,
                        phaseLabel = phaseLabel,
                        isStealWindow = isStealOpen
                    )
                }

                // Steal penalty notice
                item {
                    AnimatedVisibility(visible = isStealOpen, enter = fadeIn(), exit = fadeOut()) {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = WrongRed.copy(alpha = 0.16f),
                            border = BorderStroke(1.8.dp, WrongRed),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(Icons.Filled.Warning, contentDescription = null, tint = WrongRed, modifier = Modifier.size(22.dp))
                                Text(
                                    text = "أخطأ $penalizedName وخُصمت نقطة (-1)! الفرصة الآن لـ $eligibleStealerName خلال ${state.secondsRemaining} ث.",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = WrongRed
                                )
                            }
                        }
                    }
                }

                // Question Card with radiant gradient border
                item {
                    val shape = RoundedCornerShape(26.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
                            .border(
                                width = 1.6.dp,
                                brush = Brush.linearGradient(listOf(grad.start.copy(alpha = 0.78f), grad.end.copy(alpha = 0.65f))),
                                shape = shape
                            )
                            .testTag("question_card")
                            .padding(20.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(grad.start.copy(alpha = 0.2f))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = question.categoryLabel,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = grad.start
                                )
                            }
                            if (!question.verseSnippet.isNullOrBlank()) {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = RadiantGold.copy(alpha = 0.14f),
                                    border = BorderStroke(1.2.dp, RadiantGold.copy(alpha = 0.45f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "﴿ ${question.verseSnippet} ﴾",
                                        style = MaterialTheme.typography.headlineSmall.copy(
                                            fontFamily = AmiriFontFamily,
                                            fontSize = 22.sp,
                                            lineHeight = 38.sp
                                        ),
                                        color = MaterialTheme.colorScheme.onSurface,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 12.dp)
                                    )
                                }
                            }
                            Text(
                                text = question.prompt,
                                style = MaterialTheme.typography.titleLarge.copy(lineHeight = 31.sp, fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Solo hint banner
                if (state.mode == GameMode.SOLO && !state.activeHintText.isNullOrBlank()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = ElectricCyan.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.6f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(20.dp))
                                Text(
                                    text = state.activeHintText,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                // Action area
                when (state.phase) {
                    DuelPhase.BUZZER_OPEN -> {
                        item {
                            if (state.mode == GameMode.LOCAL_TWO_PLAYER) {
                                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                                    BuzzerActionButton(
                                        label = "زر ${state.playerOneName}",
                                        subtitle = "اضغط أولاً للإجابة • صح +1 / خطأ -1",
                                        enabled = true,
                                        buttonColor = Color(0xFF00C896),
                                        endColor = Color(0xFF0EA5E9),
                                        tag = "buzzer_p1",
                                        onClick = { onBuzz(1) }
                                    )
                                    BuzzerActionButton(
                                        label = "زر ${state.playerTwoName}",
                                        subtitle = "اضغط أولاً للإجابة • صح +1 / خطأ -1",
                                        enabled = true,
                                        buttonColor = Color(0xFF6366F1),
                                        endColor = VividCoral,
                                        tag = "buzzer_p2",
                                        onClick = { onBuzz(2) }
                                    )
                                }
                            } else {
                                BuzzerActionButton(
                                    label = if (state.isWaitingBuzzerAck) "جارٍ التحقق من الأسبقية..." else "اضغط للإجابة أولاً!",
                                    subtitle = "الفوز بالزر يوقف الخصم • صح +1 • خطأ -1",
                                    enabled = !state.isWaitingBuzzerAck,
                                    buttonColor = grad.start,
                                    endColor = grad.end,
                                    tag = "buzzer_bt",
                                    onClick = { onBuzz(localPlayerNum) }
                                )
                            }
                        }
                    }

                    DuelPhase.STEAL_BUZZER_OPEN -> {
                        item {
                            val isLocalEligible = when (state.mode) {
                                GameMode.LOCAL_TWO_PLAYER -> true
                                GameMode.BLUETOOTH_DUEL -> localPlayerNum == eligibleStealer
                                GameMode.SOLO -> false
                            }

                            if (isLocalEligible && eligibleStealer != null) {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    BuzzerActionButton(
                                        label = "فرصة $eligibleStealerName! اضغط الآن",
                                        subtitle = "متبقٍ ${state.secondsRemaining} ث • صح +1 • خطأ -1",
                                        enabled = !state.isWaitingBuzzerAck,
                                        isUrgentSteal = true,
                                        buttonColor = WrongRed,
                                        endColor = Color(0xFFFF8F3F),
                                        tag = "steal_buzzer_button",
                                        onClick = { onBuzz(eligibleStealer) }
                                    )
                                    if (state.mode == GameMode.LOCAL_TWO_PLAYER) {
                                        LockedPlayerCard(
                                            title = "تم إيقاف $penalizedName لهذا السؤال",
                                            subtitle = "خُصمت نقطة واحدة (-1) بسبب الإجابة الخاطئة"
                                        )
                                    }
                                }
                            } else {
                                LockedPlayerCard(
                                    title = "توقفت محاولتك لهذا السؤال (-1)",
                                    subtitle = "أمام $eligibleStealerName الآن ${state.secondsRemaining} ثوانٍ للضغط على زر الفرصة"
                                )
                            }
                        }
                    }

                    DuelPhase.BUZZER_LOCKED,
                    DuelPhase.STEAL_ANSWER_LOCKED -> {
                        val canLocalAnswer = when (state.mode) {
                            GameMode.SOLO, GameMode.LOCAL_TWO_PLAYER -> true
                            GameMode.BLUETOOTH_DUEL -> state.activeBuzzerPlayer == localPlayerNum
                        }

                        if (!canLocalAnswer) {
                            item {
                                LockedPlayerCard(
                                    title = if (isStealLocked) "$activePlayerName اقتنص الفرصة!" else "$activePlayerName ضغط أولاً!",
                                    subtitle = "توقفت الإجابة لديك — انتظر نتيجة إجابته خلال ${state.secondsRemaining} ث"
                                )
                            }
                        } else {
                            if (isDuel) {
                                item {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = if (isStealLocked) WrongRed.copy(alpha = 0.16f) else grad.start.copy(alpha = 0.18f),
                                        border = BorderStroke(1.2.dp, if (isStealLocked) WrongRed else grad.start),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = if (isStealLocked) {
                                                "فرصة $activePlayerName — صح +1 • خطأ -1"
                                            } else {
                                                "دور $activePlayerName للإجابة — صح +1 • خطأ -1"
                                            },
                                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                            color = if (isStealLocked) WrongRed else MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 12.dp)
                                        )
                                    }
                                }
                            }

                            items(question.options.size) { index ->
                                val isDisabled = index in state.disabledOptionIndices
                                AnswerOptionButton(
                                    index = index,
                                    text = question.options[index],
                                    accentStart = grad.start,
                                    accentEnd = grad.end,
                                    enabled = !isDisabled,
                                    visualState = if (isDisabled) OptionVisualState.DISABLED else OptionVisualState.NORMAL,
                                    onClick = { onSelectOption(index) }
                                )
                            }

                            if (state.mode == GameMode.SOLO) {
                                item {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 6.dp),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        LifelinePill(
                                            label = "حذف 2",
                                            icon = Icons.Filled.Filter2,
                                            accent = VividCoral,
                                            enabled = LifelineType.FIFTY_FIFTY !in state.usedLifelines,
                                            tag = "lifeline_5050",
                                            onClick = { onUseLifeline(LifelineType.FIFTY_FIFTY) },
                                            modifier = Modifier.weight(1f)
                                        )
                                        LifelinePill(
                                            label = "تلميح",
                                            icon = Icons.Filled.Lightbulb,
                                            accent = RadiantGold,
                                            enabled = LifelineType.HINT !in state.usedLifelines,
                                            tag = "lifeline_hint",
                                            onClick = { onUseLifeline(LifelineType.HINT) },
                                            modifier = Modifier.weight(1f)
                                        )
                                        LifelinePill(
                                            label = "+10 ث",
                                            icon = Icons.Filled.MoreTime,
                                            accent = ElectricCyan,
                                            enabled = LifelineType.EXTRA_TIME !in state.usedLifelines,
                                            tag = "lifeline_time",
                                            onClick = { onUseLifeline(LifelineType.EXTRA_TIME) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    DuelPhase.ROUND_FEEDBACK -> {
                        item {
                            val isPositive = state.lastRoundWinnerPlayer != null
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = if (isPositive) CorrectGreen.copy(alpha = 0.16f) else WrongRed.copy(alpha = 0.14f),
                                border = BorderStroke(1.8.dp, if (isPositive) CorrectGreen else WrongRed),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = state.lastRoundMessage,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = if (isPositive) CorrectGreen else WrongRed
                                    )
                                    if (question.explanation.isNotBlank()) {
                                        Text(
                                            text = question.explanation,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }

                        items(question.options.size) { index ->
                            val vState = when {
                                index == question.correctIndex -> OptionVisualState.CORRECT
                                index == state.selectedOptionIndex && index != question.correctIndex -> OptionVisualState.WRONG
                                else -> OptionVisualState.DISABLED
                            }
                            AnswerOptionButton(
                                index = index,
                                text = question.options[index],
                                accentStart = grad.start,
                                accentEnd = grad.end,
                                enabled = false,
                                visualState = vState,
                                onClick = {}
                            )
                        }
                    }

                    DuelPhase.MATCH_FINISHED -> Unit
                }

                item { Spacer(modifier = Modifier.height(14.dp)) }
            }
        }
    }
}

private enum class OptionVisualState { NORMAL, CORRECT, WRONG, DISABLED }

@Composable
private fun AnswerOptionButton(
    index: Int,
    text: String,
    accentStart: Color,
    accentEnd: Color,
    enabled: Boolean,
    visualState: OptionVisualState,
    onClick: () -> Unit
) {
    val letters = listOf("أ", "ب", "ج", "د")
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.97f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "optScale"
    )

    val shape = RoundedCornerShape(20.dp)
    val bgBrush = when (visualState) {
        OptionVisualState.CORRECT -> Brush.horizontalGradient(listOf(CorrectGreen.copy(alpha = 0.25f), ElectricCyan.copy(alpha = 0.18f)))
        OptionVisualState.WRONG -> Brush.horizontalGradient(listOf(WrongRed.copy(alpha = 0.25f), Color(0xFFFF8F3F).copy(alpha = 0.16f)))
        OptionVisualState.DISABLED -> Brush.horizontalGradient(listOf(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f), MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)))
        OptionVisualState.NORMAL -> Brush.horizontalGradient(listOf(MaterialTheme.colorScheme.surface.copy(alpha = 0.92f), accentStart.copy(alpha = 0.08f)))
    }
    val borderBrush = when (visualState) {
        OptionVisualState.CORRECT -> Brush.linearGradient(listOf(CorrectGreen, ElectricCyan))
        OptionVisualState.WRONG -> Brush.linearGradient(listOf(WrongRed, Color(0xFFFF8F3F)))
        OptionVisualState.DISABLED -> Brush.linearGradient(listOf(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f), MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)))
        OptionVisualState.NORMAL -> Brush.linearGradient(listOf(accentStart.copy(alpha = 0.55f), accentEnd.copy(alpha = 0.38f)))
    }
    val badgeBrush = when (visualState) {
        OptionVisualState.CORRECT -> Brush.linearGradient(listOf(CorrectGreen, ElectricCyan))
        OptionVisualState.WRONG -> Brush.linearGradient(listOf(WrongRed, Color(0xFFFF8F3F)))
        OptionVisualState.DISABLED -> Brush.linearGradient(listOf(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.surfaceVariant))
        OptionVisualState.NORMAL -> Brush.linearGradient(listOf(accentStart, accentEnd))
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .clip(shape)
            .background(bgBrush)
            .border(
                width = if (visualState == OptionVisualState.CORRECT || visualState == OptionVisualState.WRONG) 2.2.dp else 1.3.dp,
                brush = borderBrush,
                shape = shape
            )
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = ripple(color = accentStart.copy(alpha = 0.35f)),
                onClick = onClick
            )
            .testTag("option_button_$index")
            .padding(horizontal = 14.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(badgeBrush),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = letters.getOrElse(index) { "${index + 1}" },
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (visualState == OptionVisualState.DISABLED) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f) else Color.White
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                color = if (visualState == OptionVisualState.DISABLED) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f) else MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
            when (visualState) {
                OptionVisualState.CORRECT -> Icon(Icons.Filled.CheckCircle, contentDescription = "صحيح", tint = CorrectGreen)
                OptionVisualState.WRONG -> Icon(Icons.Filled.Close, contentDescription = "خطأ", tint = WrongRed)
                OptionVisualState.DISABLED -> Icon(Icons.Filled.Block, contentDescription = "معطّل", tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f), modifier = Modifier.size(18.dp))
                OptionVisualState.NORMAL -> Unit
            }
        }
    }
}

@Composable
private fun LockedPlayerCard(
    title: String,
    subtitle: String
) {
    val shape = RoundedCornerShape(22.dp)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.7f))
            .border(1.5.dp, Brush.linearGradient(listOf(ElectricViolet.copy(alpha = 0.55f), WrongRed.copy(alpha = 0.45f))), shape)
            .padding(horizontal = 20.dp, vertical = 22.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(ElectricViolet.copy(alpha = 0.3f), WrongRed.copy(alpha = 0.25f)))),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.onSurface, modifier = Modifier.size(26.dp))
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun LifelinePill(
    label: String,
    icon: ImageVector,
    accent: Color,
    enabled: Boolean,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    Surface(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(shape)
            .clickable(enabled = enabled, onClick = onClick)
            .testTag(tag),
        shape = shape,
        color = if (enabled) accent.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
        border = BorderStroke(1.2.dp, if (enabled) accent.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (enabled) accent else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = if (enabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun MatchSummaryView(
    state: ActiveQuizState,
    onNextStage: () -> Unit,
    onReplay: () -> Unit,
    onExit: () -> Unit
) {
    val grad = domainGradient(state.domain)
    val isDuel = state.mode != GameMode.SOLO
    val accuracy = if (state.questions.isNotEmpty()) {
        (state.playerOneCorrectCount * 100) / state.questions.size
    } else 0
    val winnerText = when {
        state.stageNumber != null && state.earnedStars >= 1 -> "أحسنت! أتممت المرحلة ${state.stageNumber}"
        state.stageNumber != null -> "حاول مرة أخرى لفتح التالية"
        !isDuel -> "انتهت الجولة!"
        state.playerOneScore > state.playerTwoScore -> "فاز ${state.playerOneName}!"
        state.playerTwoScore > state.playerOneScore -> "فاز ${state.playerTwoName}!"
        else -> "تعادل رائع!"
    }

    AuroraAnimatedBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            val shape = RoundedCornerShape(30.dp)
            Box(
                modifier = Modifier
                    .widthIn(max = 480.dp)
                    .fillMaxWidth()
                    .clip(shape)
                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.92f))
                    .border(
                        width = 2.dp,
                        brush = Brush.linearGradient(listOf(grad.start, StarGold, grad.end)),
                        shape = shape
                    )
                    .padding(24.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(CircleShape)
                            .background(Brush.radialGradient(listOf(StarGold, Color(0xFFFF8C00)))),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EmojiEvents,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(46.dp)
                        )
                    }

                    if (state.stageNumber != null) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            for (s in 1..3) {
                                val earned = s <= state.earnedStars
                                Icon(
                                    imageVector = if (earned) Icons.Filled.Star else Icons.Outlined.StarOutline,
                                    contentDescription = null,
                                    tint = if (earned) StarGold else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f),
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                    }

                    Text(
                        text = winnerText,
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "${state.domain.arabicTitle} • ${state.questions.size} سؤال",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (isDuel) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            SummaryScoreTile(
                                title = state.playerOneName,
                                value = formatSignedScore(state.playerOneScore),
                                accent = if (state.playerOneScore < 0) WrongRed else NeonEmerald,
                                modifier = Modifier.weight(1f)
                            )
                            SummaryScoreTile(
                                title = state.playerTwoName,
                                value = formatSignedScore(state.playerTwoScore),
                                accent = if (state.playerTwoScore < 0) WrongRed else ElectricCyan,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            SummaryScoreTile(
                                title = "الإجابات الصحيحة",
                                value = "${state.playerOneCorrectCount}/${state.questions.size}",
                                accent = CorrectGreen,
                                modifier = Modifier.weight(1f)
                            )
                            SummaryScoreTile(
                                title = "نسبة الدقة",
                                value = "$accuracy%",
                                accent = StarGold,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    if (state.hasNextStage && state.earnedStars >= 1) {
                        ModernActionButton(
                            text = "المرحلة التالية (${(state.stageNumber ?: 0) + 1})",
                            leadingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                            containerColor = grad.start,
                            endColor = grad.end,
                            glowColor = grad.glow,
                            testTag = "summary_next_stage_button",
                            onClick = onNextStage,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    ModernActionButton(
                        text = if (state.stageNumber != null) "إعادة المرحلة" else "جولة جديدة عشوائية",
                        leadingIcon = Icons.Filled.Replay,
                        containerColor = if (state.hasNextStage && state.earnedStars >= 1) Color(0xFF4F46E5) else grad.start,
                        endColor = if (state.hasNextStage && state.earnedStars >= 1) Color(0xFF9333EA) else grad.end,
                        glowColor = if (state.hasNextStage && state.earnedStars >= 1) ElectricViolet else grad.glow,
                        testTag = "summary_replay_button",
                        onClick = onReplay,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedButton(
                        onClick = onExit,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("summary_home_button")
                    ) {
                        Text(
                            text = if (state.stageNumber != null) "العودة لخريطة المراحل" else "العودة للرئيسية",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryScoreTile(
    title: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = accent.copy(alpha = 0.14f),
        border = BorderStroke(1.2.dp, accent.copy(alpha = 0.55f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                color = accent
            )
        }
    }
}
