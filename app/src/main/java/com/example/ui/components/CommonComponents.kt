package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.QuestionDifficulty
import com.example.model.QuizDomain
import com.example.ui.theme.BuzzerGoldGlow
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.VividCoral
import com.example.ui.theme.WrongRed
import kotlin.math.cos
import kotlin.math.sin

fun domainIcon(domain: QuizDomain): ImageVector {
    return when (domain) {
        QuizDomain.ALL_MIXED -> Icons.Filled.AutoAwesome
        QuizDomain.QURAN -> Icons.Filled.MenuBook
        QuizDomain.TAFSIR -> Icons.Filled.Lightbulb
        QuizDomain.FIQH -> Icons.Filled.Balance
        QuizDomain.TAJWEED -> Icons.Filled.GraphicEq
        QuizDomain.SEERAH -> Icons.Filled.Mosque
        QuizDomain.HADITH -> Icons.AutoMirrored.Filled.Article
        QuizDomain.AQEEDAH -> Icons.Filled.Verified
        QuizDomain.PROPHETS -> Icons.Filled.AutoStories
        QuizDomain.HISTORY -> Icons.Filled.HistoryEdu
        QuizDomain.MANNERS_ADHKAR -> Icons.Filled.Favorite
    }
}

fun formatSignedScore(score: Int): String = if (score > 0) "+$score" else score.toString()

/**
 * Full-screen luminous aurora background with gently drifting radial glow orbs
 * and a delicate Islamic 8-point geometric star pattern.
 */
@Composable
fun AuroraAnimatedBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val bgColor = MaterialTheme.colorScheme.background
    val isDark = bgColor.luminance() < 0.3f

    val infinite = rememberInfiniteTransition(label = "aurora")
    val drift by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(9000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "auroraDrift"
    )

    val orbAlpha = if (isDark) 0.22f else 0.16f
    val starAlpha = if (isDark) 0.045f else 0.04f
    val starColor = if (isDark) Color.White else Color(0xFF3B82F6)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
            .drawBehind {
                // Base atmospheric gradient
                drawRect(
                    brush = Brush.verticalGradient(
                        if (isDark) {
                            listOf(Color(0xFF0A102B), Color(0xFF070B1E), Color(0xFF0D1838))
                        } else {
                            listOf(Color(0xFFEAF1FF), Color(0xFFF5F8FF), Color(0xFFECFDF5))
                        }
                    )
                )

                // Drifting radial glow orbs
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(NeonEmerald.copy(alpha = orbAlpha), Color.Transparent),
                        center = Offset(size.width * (0.15f + 0.12f * drift), size.height * 0.14f),
                        radius = size.width * 0.72f
                    ),
                    radius = size.width * 0.72f,
                    center = Offset(size.width * (0.15f + 0.12f * drift), size.height * 0.14f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ElectricViolet.copy(alpha = orbAlpha * 0.9f), Color.Transparent),
                        center = Offset(size.width * (0.88f - 0.14f * drift), size.height * 0.36f),
                        radius = size.width * 0.68f
                    ),
                    radius = size.width * 0.68f,
                    center = Offset(size.width * (0.88f - 0.14f * drift), size.height * 0.36f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(ElectricCyan.copy(alpha = orbAlpha * 0.75f), Color.Transparent),
                        center = Offset(size.width * (0.25f + 0.15f * drift), size.height * 0.82f),
                        radius = size.width * 0.65f
                    ),
                    radius = size.width * 0.65f,
                    center = Offset(size.width * (0.25f + 0.15f * drift), size.height * 0.82f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(VividCoral.copy(alpha = orbAlpha * 0.45f), Color.Transparent),
                        center = Offset(size.width * 0.82f, size.height * (0.78f - 0.08f * drift)),
                        radius = size.width * 0.55f
                    ),
                    radius = size.width * 0.55f,
                    center = Offset(size.width * 0.82f, size.height * (0.78f - 0.08f * drift))
                )

                // Subtle Islamic 8-point star motifs scattered delicately
                drawIslamicStarMotif(
                    center = Offset(size.width * 0.9f, size.height * 0.08f),
                    outerR = 64.dp.toPx(),
                    color = starColor.copy(alpha = starAlpha * 1.4f)
                )
                drawIslamicStarMotif(
                    center = Offset(size.width * 0.08f, size.height * 0.55f),
                    outerR = 54.dp.toPx(),
                    color = starColor.copy(alpha = starAlpha)
                )
                drawIslamicStarMotif(
                    center = Offset(size.width * 0.92f, size.height * 0.9f),
                    outerR = 72.dp.toPx(),
                    color = starColor.copy(alpha = starAlpha * 1.2f)
                )
            },
        content = content
    )
}

private fun DrawScope.drawIslamicStarMotif(center: Offset, outerR: Float, color: Color) {
    val innerR = outerR * 0.48f
    val path = Path()
    val points = 16
    for (i in 0 until points) {
        val angle = (i * 2.0 * Math.PI / points) - Math.PI / 2.0
        val r = if (i % 2 == 0) outerR else innerR
        val x = center.x + (r * cos(angle)).toFloat()
        val y = center.y + (r * sin(angle)).toFloat()
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    drawPath(path = path, color = color, style = Stroke(width = 1.6.dp.toPx()))
    drawCircle(color = color, radius = innerR * 0.52f, center = center, style = Stroke(width = 1.2.dp.toPx()))
}

/**
 * Radiant animated button with multi-stop gradient, pulsing outer glow aura,
 * sweeping diagonal shimmer highlight, subtle top gloss, and bouncy 3D press.
 */
@Composable
fun ModernActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    leadingIcon: ImageVector? = null,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    endColor: Color = blendVibrant(containerColor),
    contentColor: Color = Color.White,
    glowColor: Color = containerColor,
    lipColor: Color = darken(containerColor, 0.58f),
    height: Dp = 56.dp,
    enableGlow: Boolean = true,
    enableShimmer: Boolean = true,
    enabled: Boolean = true,
    testTag: String? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "btnScale"
    )
    val pressOffset by animateDpAsState(
        targetValue = if (pressed && enabled) 3.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "btnOffset"
    )

    val infinite = rememberInfiniteTransition(label = "btnFx")
    val glowPulse by infinite.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.55f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowPulse"
    )
    val shimmerX by infinite.animateFloat(
        initialValue = -0.6f,
        targetValue = 1.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, delayMillis = 600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmerX"
    )

    val shape = RoundedCornerShape(20.dp)
    val cornerRad = 20.dp
    val lipHeight = 4.dp

    val effectiveStart = if (enabled) containerColor else MaterialTheme.colorScheme.surfaceVariant
    val effectiveEnd = if (enabled) endColor else MaterialTheme.colorScheme.surfaceVariant
    val effectiveLip = if (enabled) lipColor else MaterialTheme.colorScheme.outlineVariant
    val effectiveContent = if (enabled) contentColor else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)

    Box(
        modifier = modifier
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
            .minimumInteractiveComponentSize()
            .scale(scale)
            .height(height + lipHeight)
            .drawBehind {
                if (enabled && enableGlow) {
                    val spread = 9.dp.toPx()
                    drawRoundRect(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                glowColor.copy(alpha = glowPulse),
                                Color.Transparent
                            ),
                            center = Offset(size.width / 2f, size.height / 2f),
                            radius = size.width * 0.65f
                        ),
                        topLeft = Offset(-spread, -spread / 2f),
                        size = Size(size.width + spread * 2f, size.height + spread * 1.4f),
                        cornerRadius = CornerRadius(cornerRad.toPx() + spread)
                    )
                }
            }
    ) {
        // 3D depth lip
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .align(Alignment.BottomCenter)
                .clip(shape)
                .background(effectiveLip)
        )
        // Raised glowing gradient face
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .offset(y = pressOffset)
                .clip(shape)
                .background(
                    Brush.linearGradient(
                        listOf(effectiveStart, effectiveEnd),
                        start = Offset.Zero,
                        end = Offset(900f, 180f)
                    )
                )
                .border(
                    width = 1.2.dp,
                    brush = Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = if (enabled) 0.55f else 0.1f),
                            Color.White.copy(alpha = if (enabled) 0.08f else 0.0f)
                        )
                    ),
                    shape = shape
                )
                .drawWithContent {
                    drawContent()
                    if (enabled && enableShimmer) {
                        val bandWidth = size.width * 0.34f
                        val startX = shimmerX * size.width
                        drawRect(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.White.copy(alpha = 0.28f),
                                    Color.Transparent
                                ),
                                start = Offset(startX - bandWidth, 0f),
                                end = Offset(startX + bandWidth, size.height)
                            )
                        )
                    }
                    if (enabled) {
                        // Subtle top gloss bar
                        drawRoundRect(
                            brush = Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = 0.24f), Color.Transparent)
                            ),
                            topLeft = Offset(2.dp.toPx(), 1.dp.toPx()),
                            size = Size(size.width - 4.dp.toPx(), size.height * 0.42f),
                            cornerRadius = CornerRadius(cornerRad.toPx())
                        )
                    }
                }
                .clickable(
                    enabled = enabled,
                    interactionSource = interactionSource,
                    indication = ripple(color = Color.White.copy(alpha = 0.35f)),
                    onClick = onClick
                )
                .padding(horizontal = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                if (leadingIcon != null) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = if (enabled) 0.18f else 0.05f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = leadingIcon,
                            contentDescription = null,
                            tint = effectiveContent,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = text,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = effectiveContent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (subtitle != null) {
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = effectiveContent.copy(alpha = 0.9f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

private fun blendVibrant(c: Color): Color {
    return Color(
        red = (c.red * 0.85f + 0.18f).coerceIn(0f, 1f),
        green = (c.green * 0.72f + 0.10f).coerceIn(0f, 1f),
        blue = (c.blue * 0.92f + 0.25f).coerceIn(0f, 1f),
        alpha = c.alpha
    )
}

private fun darken(c: Color, factor: Float): Color {
    return Color(
        red = (c.red * factor).coerceIn(0f, 1f),
        green = (c.green * factor).coerceIn(0f, 1f),
        blue = (c.blue * factor).coerceIn(0f, 1f),
        alpha = 1f
    )
}

/**
 * Glowing gradient circular progress ring for domain stage mastery.
 */
@Composable
fun GlowingProgressRing(
    progress: Float,
    startColor: Color,
    endColor: Color,
    centerLabel: String,
    centerSubLabel: String? = null,
    size: Dp = 78.dp,
    strokeWidth: Dp = 8.dp,
    modifier: Modifier = Modifier
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(750, easing = FastOutSlowInEasing),
        label = "ringProgress"
    )
    val trackColor = Color.White.copy(alpha = 0.18f)

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = strokeWidth.toPx()
            val inset = strokePx / 2f
            val arcSize = Size(this.size.width - strokePx, this.size.height - strokePx)
            // Soft track
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
            // Outer glow halo for active arc
            if (animatedProgress > 0.01f) {
                drawArc(
                    color = startColor.copy(alpha = 0.35f),
                    startAngle = -90f,
                    sweepAngle = 360f * animatedProgress,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = strokePx + 6.dp.toPx(), cap = StrokeCap.Round)
                )
                drawArc(
                    brush = Brush.sweepGradient(listOf(startColor, endColor, startColor)),
                    startAngle = -90f,
                    sweepAngle = 360f * animatedProgress,
                    useCenter = false,
                    topLeft = Offset(inset, inset),
                    size = arcSize,
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = centerLabel,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = Color.White
            )
            if (centerSubLabel != null) {
                Text(
                    text = centerSubLabel,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun DifficultyBadge(
    difficulty: QuestionDifficulty,
    modifier: Modifier = Modifier
) {
    val badgeColor = when (difficulty) {
        QuestionDifficulty.EASY -> CorrectGreen
        QuestionDifficulty.MEDIUM -> RadiantGold
        QuestionDifficulty.HARD -> WrongRed
    }
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = badgeColor.copy(alpha = 0.18f),
        border = BorderStroke(1.dp, badgeColor.copy(alpha = 0.65f))
    ) {
        Text(
            text = difficulty.arabicLabel,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = badgeColor,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun TopCountdownBar(
    secondsRemaining: Int,
    maxSeconds: Int,
    phaseLabel: String,
    isStealWindow: Boolean = false,
    modifier: Modifier = Modifier
) {
    val fraction by animateFloatAsState(
        targetValue = if (maxSeconds > 0) (secondsRemaining.toFloat() / maxSeconds).coerceIn(0f, 1f) else 0f,
        animationSpec = tween(durationMillis = 320),
        label = "timerFraction"
    )
    val isUrgent = isStealWindow || secondsRemaining <= 5
    val barStart by animateColorAsState(
        targetValue = when {
            isStealWindow || secondsRemaining <= 4 -> WrongRed
            secondsRemaining <= (maxSeconds / 2) -> RadiantGold
            else -> NeonEmerald
        },
        label = "timerStart"
    )
    val barEnd by animateColorAsState(
        targetValue = when {
            isStealWindow || secondsRemaining <= 4 -> Color(0xFFFF8A4C)
            secondsRemaining <= (maxSeconds / 2) -> Color(0xFFFF8F3F)
            else -> ElectricCyan
        },
        label = "timerEnd"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("top_countdown_bar"),
        shape = RoundedCornerShape(20.dp),
        color = if (isStealWindow) WrongRed.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
        border = BorderStroke(
            width = if (isUrgent) 1.8.dp else 1.dp,
            color = if (isUrgent) barStart.copy(alpha = 0.78f) else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Timer,
                        contentDescription = "العداد التنازلي",
                        tint = barStart,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = phaseLabel,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(barStart, barEnd)))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "$secondsRemaining ث",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.75f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction)
                        .height(10.dp)
                        .clip(CircleShape)
                        .background(Brush.horizontalGradient(listOf(barStart, barEnd)))
                )
            }
        }
    }
}

@Composable
fun DuelScoreboardHeader(
    playerOneName: String,
    playerTwoName: String,
    playerOneScore: Int,
    playerTwoScore: Int,
    playerOneStreak: Int,
    playerTwoStreak: Int,
    activePlayer: Int?,
    penalizedPlayer: Int? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        PlayerScorePill(
            name = playerOneName,
            score = playerOneScore,
            streak = playerOneStreak,
            isActive = activePlayer == 1,
            isPenalized = penalizedPlayer == 1,
            gradStart = NeonEmerald,
            gradEnd = ElectricCyan,
            modifier = Modifier.weight(1f)
        )
        PlayerScorePill(
            name = playerTwoName,
            score = playerTwoScore,
            streak = playerTwoStreak,
            isActive = activePlayer == 2,
            isPenalized = penalizedPlayer == 2,
            gradStart = Color(0xFF6366F1),
            gradEnd = VividCoral,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun PlayerScorePill(
    name: String,
    score: Int,
    streak: Int,
    isActive: Boolean,
    isPenalized: Boolean,
    gradStart: Color,
    gradEnd: Color,
    modifier: Modifier = Modifier
) {
    val borderBrush = when {
        isPenalized -> Brush.linearGradient(listOf(WrongRed, Color(0xFFFF8A4C)))
        isActive -> Brush.linearGradient(listOf(gradStart, gradEnd))
        else -> Brush.linearGradient(
            listOf(
                MaterialTheme.colorScheme.outlineVariant,
                MaterialTheme.colorScheme.outlineVariant
            )
        )
    }
    val bgColor = when {
        isPenalized -> WrongRed.copy(alpha = 0.14f)
        isActive -> gradStart.copy(alpha = 0.18f)
        else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.85f)
    }
    val scoreColor = if (score < 0) WrongRed else gradStart

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .border(width = if (isActive || isPenalized) 2.2.dp else 1.dp, brush = borderBrush, shape = RoundedCornerShape(20.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                when {
                    isPenalized -> Text(
                        text = "-1 موقوف",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = WrongRed
                    )
                    streak >= 2 -> Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = "سلسلة إجابات",
                            tint = RadiantGold,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "سلسلة $streak",
                            style = MaterialTheme.typography.labelSmall,
                            color = RadiantGold
                        )
                    }
                    isActive -> Text(
                        text = "يجيب الآن",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = gradStart
                    )
                }
            }
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = formatSignedScore(score),
                style = MaterialTheme.typography.headlineMedium,
                color = scoreColor
            )
        }
    }
}

/**
 * High-energy glowing game-show buzzer button with concentric expanding aura,
 * diagonal shimmer sheen, golden bolt orb, and bouncy spring feedback.
 */
@Composable
fun BuzzerActionButton(
    label: String,
    subtitle: String,
    enabled: Boolean,
    isUrgentSteal: Boolean = false,
    buttonColor: Color = NeonEmerald,
    endColor: Color = if (isUrgentSteal) Color(0xFFFF8A4C) else ElectricCyan,
    tag: String = "buzzer_button",
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "buzzerGlow")
    val pulse by infinite.animateFloat(
        initialValue = 1f,
        targetValue = if (enabled) (if (isUrgentSteal) 1.055f else 1.032f) else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(if (isUrgentSteal) 360 else 720, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )
    val halo by infinite.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(if (isUrgentSteal) 420 else 950, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "halo"
    )
    val shimmer by infinite.animateFloat(
        initialValue = -0.5f,
        targetValue = 1.6f,
        animationSpec = infiniteRepeatable(
            animation = tween(1700, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "buzzerShimmer"
    )

    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.94f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "buzzerPress"
    )

    val shape = RoundedCornerShape(28.dp)
    val effectiveStart = if (enabled) buttonColor else MaterialTheme.colorScheme.surfaceVariant
    val effectiveEnd = if (enabled) endColor else MaterialTheme.colorScheme.surfaceVariant
    val lipColor = if (enabled) darken(buttonColor, 0.52f) else MaterialTheme.colorScheme.outlineVariant

    Box(
        modifier = modifier
            .fillMaxWidth()
            .scale(pulse * pressScale)
            .height(98.dp)
            .drawBehind {
                if (enabled) {
                    val spread = 14.dp.toPx()
                    drawRoundRect(
                        brush = Brush.radialGradient(
                            colors = listOf(buttonColor.copy(alpha = halo), Color.Transparent),
                            center = Offset(size.width / 2f, size.height / 2f),
                            radius = size.width * 0.62f
                        ),
                        topLeft = Offset(-spread, -spread * 0.6f),
                        size = Size(size.width + spread * 2f, size.height + spread * 1.3f),
                        cornerRadius = CornerRadius(38.dp.toPx())
                    )
                }
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .align(Alignment.BottomCenter)
                .clip(shape)
                .background(lipColor)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(90.dp)
                .offset(y = if (pressed && enabled) 5.dp else 0.dp)
                .clip(shape)
                .background(
                    Brush.linearGradient(
                        listOf(effectiveStart, effectiveEnd),
                        start = Offset.Zero,
                        end = Offset(1000f, 220f)
                    )
                )
                .border(
                    width = 2.dp,
                    brush = Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = if (enabled) 0.72f else 0.15f),
                            Color.White.copy(alpha = if (enabled) 0.15f else 0.0f)
                        )
                    ),
                    shape = shape
                )
                .drawWithContent {
                    drawContent()
                    if (enabled) {
                        val band = size.width * 0.3f
                        val x = shimmer * size.width
                        drawRect(
                            brush = Brush.linearGradient(
                                colors = listOf(Color.Transparent, Color.White.copy(alpha = 0.32f), Color.Transparent),
                                start = Offset(x - band, 0f),
                                end = Offset(x + band, size.height)
                            )
                        )
                    }
                }
                .clickable(
                    enabled = enabled,
                    interactionSource = interactionSource,
                    indication = ripple(color = Color.White.copy(alpha = 0.4f)),
                    onClick = onClick
                )
                .testTag(tag)
                .padding(horizontal = 18.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(listOf(BuzzerGoldGlow, Color(0xFFFF9500)))
                        )
                        .border(2.dp, Color.White.copy(alpha = 0.85f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Bolt,
                        contentDescription = null,
                        tint = Color(0xFF1F1600),
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(horizontalAlignment = Alignment.Start) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = if (enabled) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Start,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (enabled) Color.White.copy(alpha = 0.94f) else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
