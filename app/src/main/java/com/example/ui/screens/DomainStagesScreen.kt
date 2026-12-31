package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DomainStageSummary
import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.ui.components.AuroraAnimatedBackground
import com.example.ui.components.GlowingProgressRing
import com.example.ui.components.ModernActionButton
import com.example.ui.components.domainIcon
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.StarGold
import com.example.ui.theme.WrongRed
import com.example.ui.theme.domainGradient

private enum class StageFilter(val label: String) {
    ALL("الكل"),
    EASY("سهل"),
    MEDIUM("متوسط"),
    HARD("صعب")
}

@Composable
fun DomainStagesScreen(
    domain: QuizDomain,
    stages: List<DomainStageSummary>,
    totalQuestions: Int,
    unlockAllEnabled: Boolean,
    onToggleUnlockAll: (Boolean) -> Unit,
    onBack: () -> Unit,
    onStartStage: (Int) -> Unit
) {
    BackHandler { onBack() }

    val grad = domainGradient(domain)
    val completedCount = stages.count { it.isCompleted }
    val earnedStars = stages.sumOf { it.starsEarned }
    val maxStars = stages.size * 3
    val progress = if (stages.isNotEmpty()) completedCount.toFloat() / stages.size else 0f

    val nextStageNumber = remember(stages) {
        stages.firstOrNull { it.isUnlocked && !it.isCompleted }?.stageNumber
            ?: stages.firstOrNull()?.stageNumber
            ?: 1
    }

    var filter by remember { mutableStateOf(StageFilter.ALL) }
    val filteredStages = remember(stages, filter) {
        when (filter) {
            StageFilter.ALL -> stages
            StageFilter.EASY -> stages.filter { it.difficulty == QuestionDifficulty.EASY }
            StageFilter.MEDIUM -> stages.filter { it.difficulty == QuestionDifficulty.MEDIUM }
            StageFilter.HARD -> stages.filter { it.difficulty == QuestionDifficulty.HARD }
        }
    }

    AuroraAnimatedBackground {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 104.dp),
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Top navigation row
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.72f))
                                .testTag("stages_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "رجوع"
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.78f),
                            border = BorderStroke(1.dp, grad.start.copy(alpha = 0.5f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Filled.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(16.dp))
                                Text(
                                    text = "$earnedStars / $maxStars",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        IconButton(
                            onClick = { onToggleUnlockAll(!unlockAllEnabled) },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(
                                    if (unlockAllEnabled) grad.start.copy(alpha = 0.25f)
                                    else MaterialTheme.colorScheme.surface.copy(alpha = 0.72f)
                                )
                                .testTag("stages_toggle_unlock_all")
                        ) {
                            Icon(
                                imageVector = if (unlockAllEnabled) Icons.Filled.LockOpen else Icons.Filled.Lock,
                                contentDescription = if (unlockAllEnabled) "قفل المراحل المتقدمة" else "فتح كل المراحل",
                                tint = if (unlockAllEnabled) grad.start else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Vibrant Domain Hero Banner with Glowing Progress Ring
                item(span = { GridItemSpan(maxLineSpan) }) {
                    val shape = RoundedCornerShape(28.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(
                                Brush.linearGradient(
                                    listOf(grad.start, grad.end),
                                    start = Offset.Zero,
                                    end = Offset(1000f, 450f)
                                )
                            )
                            .border(
                                width = 1.5.dp,
                                brush = Brush.verticalGradient(
                                    listOf(Color.White.copy(alpha = 0.55f), Color.White.copy(alpha = 0.12f))
                                ),
                                shape = shape
                            )
                            .padding(18.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                GlowingProgressRing(
                                    progress = progress,
                                    startColor = Color.White,
                                    endColor = StarGold,
                                    centerLabel = "$completedCount/${stages.size}",
                                    centerSubLabel = "مرحلة",
                                    size = 82.dp,
                                    strokeWidth = 7.dp
                                )
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(34.dp)
                                                .clip(RoundedCornerShape(10.dp))
                                                .background(Color.White.copy(alpha = 0.22f)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = domainIcon(domain),
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                        Text(
                                            text = domain.arabicTitle,
                                            style = MaterialTheme.typography.headlineMedium.copy(fontSize = 22.sp),
                                            color = Color.White,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    Text(
                                        text = "${stages.size} مرحلة متدرجة • $totalQuestions سؤال بدون تكرار",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White.copy(alpha = 0.92f)
                                    )
                                    Text(
                                        text = if (unlockAllEnabled) "كل المراحل مفتوحة" else "أكمل المرحلة بنسبة 50% لفتح التالية",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White.copy(alpha = 0.8f)
                                    )
                                }
                            }

                            ModernActionButton(
                                text = if (completedCount == 0) {
                                    "ابدأ المرحلة 1 الآن"
                                } else {
                                    "أكمل المرحلة $nextStageNumber"
                                },
                                leadingIcon = Icons.Filled.PlayArrow,
                                containerColor = Color(0xFF141E3A),
                                endColor = Color(0xFF203263),
                                contentColor = Color.White,
                                glowColor = Color.White,
                                lipColor = Color(0xFF0A1024),
                                height = 50.dp,
                                testTag = "continue_next_stage_button",
                                onClick = { onStartStage(nextStageNumber) },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // Difficulty filter chips
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StageFilter.entries.forEach { sf ->
                            val selected = filter == sf
                            val chipCount = when (sf) {
                                StageFilter.ALL -> stages.size
                                StageFilter.EASY -> stages.count { it.difficulty == QuestionDifficulty.EASY }
                                StageFilter.MEDIUM -> stages.count { it.difficulty == QuestionDifficulty.MEDIUM }
                                StageFilter.HARD -> stages.count { it.difficulty == QuestionDifficulty.HARD }
                            }
                            FilterChip(
                                selected = selected,
                                onClick = { filter = sf },
                                label = {
                                    Text(
                                        text = "${sf.label} ($chipCount)",
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = grad.start.copy(alpha = 0.28f),
                                    selectedLabelColor = MaterialTheme.colorScheme.onSurface
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("stage_filter_${sf.name.lowercase()}")
                            )
                        }
                    }
                }

                // All colorful stage tiles!
                items(filteredStages, key = { it.stageNumber }) { stage ->
                    val isCurrent = stage.stageNumber == nextStageNumber && !stage.isCompleted
                    StageGridTile(
                        stage = stage,
                        isCurrent = isCurrent,
                        gradStart = grad.start,
                        gradEnd = grad.end,
                        glowColor = grad.glow,
                        onClick = { onStartStage(stage.stageNumber) }
                    )
                }

                item(span = { GridItemSpan(maxLineSpan) }) {
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

@Composable
private fun StageGridTile(
    stage: DomainStageSummary,
    isCurrent: Boolean,
    gradStart: Color,
    gradEnd: Color,
    glowColor: Color,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && stage.isUnlocked) 0.94f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "stageScale"
    )

    val infinite = rememberInfiniteTransition(label = "stageGlow")
    val pulse by infinite.animateFloat(
        initialValue = 0.28f,
        targetValue = 0.72f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "stagePulse"
    )

    val diffColor = when (stage.difficulty) {
        QuestionDifficulty.EASY -> CorrectGreen
        QuestionDifficulty.MEDIUM -> RadiantGold
        QuestionDifficulty.HARD -> WrongRed
    }
    val shape = RoundedCornerShape(22.dp)

    Box(
        modifier = Modifier
            .scale(scale)
            .height(114.dp)
            .drawBehind {
                if (isCurrent) {
                    val spread = 7.dp.toPx()
                    drawRoundRect(
                        brush = Brush.radialGradient(
                            colors = listOf(glowColor.copy(alpha = pulse), Color.Transparent),
                            center = Offset(size.width / 2f, size.height / 2f),
                            radius = size.width * 0.75f
                        ),
                        topLeft = Offset(-spread, -spread),
                        size = Size(size.width + spread * 2f, size.height + spread * 2f),
                        cornerRadius = CornerRadius(26.dp.toPx())
                    )
                }
            }
            .clip(shape)
            .background(
                when {
                    isCurrent -> Brush.linearGradient(listOf(gradStart, gradEnd))
                    stage.isCompleted -> Brush.linearGradient(
                        listOf(gradStart.copy(alpha = 0.28f), gradEnd.copy(alpha = 0.22f))
                    )
                    stage.isUnlocked -> Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                        )
                    )
                    else -> Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.38f),
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.28f)
                        )
                    )
                }
            )
            .border(
                width = if (isCurrent) 2.dp else if (stage.isCompleted) 1.5.dp else 1.dp,
                color = when {
                    isCurrent -> Color.White.copy(alpha = 0.85f)
                    stage.isCompleted -> gradStart.copy(alpha = 0.75f)
                    stage.isUnlocked -> gradStart.copy(alpha = 0.35f)
                    else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
                },
                shape = shape
            )
            .clickable(
                enabled = stage.isUnlocked,
                interactionSource = interactionSource,
                indication = ripple(color = Color.White.copy(alpha = 0.3f)),
                onClick = onClick
            )
            .testTag("stage_tile_${stage.stageNumber}")
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (isCurrent) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.25f))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "العب الآن",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                }
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(if (stage.isUnlocked) diffColor else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    )
                    Text(
                        text = stage.difficulty.arabicLabel,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                        color = if (stage.isUnlocked) MaterialTheme.colorScheme.onSurfaceVariant
                        else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                    )
                }
            }

            if (stage.isUnlocked) {
                Text(
                    text = "${stage.stageNumber}",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                    color = if (isCurrent) Color.White else MaterialTheme.colorScheme.onSurface
                )
            } else {
                Icon(
                    imageVector = Icons.Filled.Lock,
                    contentDescription = "مرحلة مقفلة ${stage.stageNumber}",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = "مرحلة ${stage.stageNumber}",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                )
            }

            if (stage.isUnlocked) {
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    for (s in 1..3) {
                        val earned = s <= stage.starsEarned
                        Icon(
                            imageVector = if (earned) Icons.Filled.Star else Icons.Outlined.StarOutline,
                            contentDescription = null,
                            tint = when {
                                earned -> StarGold
                                isCurrent -> Color.White.copy(alpha = 0.6f)
                                else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
                            },
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
