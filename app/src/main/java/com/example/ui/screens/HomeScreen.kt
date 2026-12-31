package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.QuizDomain
import com.example.ui.components.AuroraAnimatedBackground
import com.example.ui.components.GlowingProgressRing
import com.example.ui.components.ModernActionButton
import com.example.ui.components.domainIcon
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.StarGold
import com.example.ui.theme.VividCoral
import com.example.ui.theme.domainGradient
import com.example.viewmodel.HomeOverviewState

@Composable
fun HomeScreen(
    state: HomeOverviewState,
    onOpenDomainStages: (QuizDomain) -> Unit,
    onStartMixedChallenge: () -> Unit,
    onOpenDuelLobby: () -> Unit,
    onStartQuickLocalDuel: () -> Unit,
    onToggleSound: () -> Unit,
    onToggleDarkTheme: () -> Unit
) {
    val overallProgress = if (state.totalStagesAll > 0) {
        state.totalCompletedStagesAll.toFloat() / state.totalStagesAll
    } else 0f

    AuroraAnimatedBackground {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 700.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Radiant top bar
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "تحدي القرآن",
                                style = MaterialTheme.typography.headlineMedium.copy(
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(NeonEmerald)
                                )
                                Icon(
                                    imageVector = Icons.Filled.WifiOff,
                                    contentDescription = null,
                                    tint = RadiantGold,
                                    modifier = Modifier.size(14.dp)
                                )
                                Text(
                                    text = "${state.totalQuestionsCount} سؤال • ${state.totalStagesAll} مرحلة أوفلاين",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            IconButton(
                                onClick = onToggleSound,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.72f))
                                    .testTag("home_toggle_sound")
                            ) {
                                Icon(
                                    imageVector = if (state.settings.soundEnabled) {
                                        Icons.AutoMirrored.Filled.VolumeUp
                                    } else {
                                        Icons.AutoMirrored.Filled.VolumeOff
                                    },
                                    contentDescription = if (state.settings.soundEnabled) "كتم الصوت" else "تفعيل الصوت",
                                    tint = if (state.settings.soundEnabled) NeonEmerald else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            IconButton(
                                onClick = onToggleDarkTheme,
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.72f))
                                    .testTag("home_toggle_theme")
                            ) {
                                Icon(
                                    imageVector = if (state.settings.darkThemeEnabled) {
                                        Icons.Filled.LightMode
                                    } else {
                                        Icons.Filled.DarkMode
                                    },
                                    contentDescription = "تبديل المظهر",
                                    tint = RadiantGold
                                )
                            }
                        }
                    }
                }

                // Glowing Hero Duel + Overall Progress Card
                item {
                    val heroShape = RoundedCornerShape(28.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(heroShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        Color(0xFF1E3A8A),
                                        Color(0xFF6D28D9),
                                        Color(0xFF0F766E)
                                    ),
                                    start = Offset.Zero,
                                    end = Offset(1100f, 520f)
                                )
                            )
                            .border(
                                width = 1.6.dp,
                                brush = Brush.linearGradient(
                                    listOf(
                                        NeonEmerald.copy(alpha = 0.75f),
                                        RadiantGold.copy(alpha = 0.65f),
                                        ElectricCyan.copy(alpha = 0.75f)
                                    )
                                ),
                                shape = heroShape
                            )
                            .padding(18.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "ساحة التحدي الثنائي",
                                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                                            color = Color.White
                                        )
                                        Box(
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .background(
                                                    Brush.horizontalGradient(listOf(RadiantGold, VividCoral))
                                                )
                                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = "+1 / -1",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = Color.White
                                            )
                                        }
                                    }
                                    Text(
                                        text = "اضغط الزر أولاً لتُقفل الإجابة عند الخصم، والخطأ يخصم نقطة مع فرصة 5 ثوانٍ للثاني!",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                                        color = Color.White.copy(alpha = 0.9f)
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(Icons.Filled.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(16.dp))
                                        Text(
                                            text = "${state.totalEarnedStarsAll} نجمة • ${state.totalCompletedStagesAll}/${state.totalStagesAll} مرحلة",
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                            color = StarGold
                                        )
                                    }
                                }

                                GlowingProgressRing(
                                    progress = overallProgress,
                                    startColor = NeonEmerald,
                                    endColor = RadiantGold,
                                    centerLabel = "${(overallProgress * 100).toInt()}%",
                                    centerSubLabel = "إنجازك",
                                    size = 76.dp,
                                    strokeWidth = 7.dp
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                ModernActionButton(
                                    text = "بلوتوث",
                                    leadingIcon = Icons.Filled.Bluetooth,
                                    containerColor = Color(0xFF0EA5E9),
                                    endColor = Color(0xFF6366F1),
                                    glowColor = ElectricCyan,
                                    height = 50.dp,
                                    testTag = "home_bluetooth_button",
                                    onClick = onOpenDuelLobby,
                                    modifier = Modifier.weight(1f)
                                )
                                ModernActionButton(
                                    text = "نفس الجهاز",
                                    leadingIcon = Icons.Filled.Groups,
                                    containerColor = Color(0xFFF59E0B),
                                    endColor = Color(0xFFFF3E7F),
                                    glowColor = VividCoral,
                                    height = 50.dp,
                                    testTag = "home_local_duel_button",
                                    onClick = onStartQuickLocalDuel,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                // Radiant ALL_MIXED Quick Challenge Banner
                item {
                    val mixedGrad = domainGradient(QuizDomain.ALL_MIXED)
                    val mixedCount = state.domainCounts[QuizDomain.ALL_MIXED] ?: state.totalQuestionsCount
                    val shape = RoundedCornerShape(24.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(
                                Brush.linearGradient(
                                    listOf(mixedGrad.start.copy(alpha = 0.28f), mixedGrad.end.copy(alpha = 0.22f))
                                )
                            )
                            .border(
                                width = 1.6.dp,
                                brush = Brush.linearGradient(listOf(mixedGrad.start, mixedGrad.end)),
                                shape = shape
                            )
                            .clickable(
                                interactionSource = null,
                                indication = ripple(color = mixedGrad.start),
                                onClick = onStartMixedChallenge
                            )
                            .testTag("domain_card_mixed")
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(Brush.linearGradient(listOf(mixedGrad.start, mixedGrad.end))),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = domainIcon(QuizDomain.ALL_MIXED),
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "التحدي الشامل السريع",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "أسئلة عشوائية متدرجة من بنك $mixedCount سؤال",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(Brush.linearGradient(listOf(mixedGrad.start, mixedGrad.end))),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = "ابدأ",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }

                // Section header
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "الأقسام والمراحل (${QuizDomain.coreDomains.size})",
                            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Surface(
                            shape = CircleShape,
                            color = ElectricViolet.copy(alpha = 0.2f),
                            border = BorderStroke(1.dp, ElectricViolet.copy(alpha = 0.55f))
                        ) {
                            Text(
                                text = "اضغط لفتح المراحل",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Colorful 2-column grid of all 10 domains showing stage counts & glowing progress
                val pairs = QuizDomain.coreDomains.chunked(2)
                items(pairs.size) { rowIndex ->
                    val pair = pairs[rowIndex]
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        pair.forEach { domain ->
                            VibrantDomainCard(
                                domain = domain,
                                questionCount = state.domainCounts[domain] ?: 0,
                                totalStages = state.domainStageCounts[domain] ?: 0,
                                completedStages = state.completedStagesByDomain[domain] ?: 0,
                                earnedStars = state.earnedStarsByDomain[domain] ?: 0,
                                onClick = { onOpenDomainStages(domain) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(10.dp)) }
            }
        }
    }
}

@Composable
private fun VibrantDomainCard(
    domain: QuizDomain,
    questionCount: Int,
    totalStages: Int,
    completedStages: Int,
    earnedStars: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val grad = domainGradient(domain)
    val progress = if (totalStages > 0) (completedStages.toFloat() / totalStages).coerceIn(0f, 1f) else 0f
    val shape = RoundedCornerShape(24.dp)

    Box(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                        grad.start.copy(alpha = 0.14f)
                    )
                )
            )
            .border(
                width = 1.5.dp,
                brush = Brush.linearGradient(
                    listOf(grad.start.copy(alpha = 0.78f), grad.end.copy(alpha = 0.45f))
                ),
                shape = shape
            )
            .clickable(
                interactionSource = null,
                indication = ripple(color = grad.start),
                onClick = onClick
            )
            .testTag("domain_card_${domain.id}")
            .padding(14.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(15.dp))
                        .background(Brush.linearGradient(listOf(grad.start, grad.end)))
                        .border(1.dp, Color.White.copy(alpha = 0.45f), RoundedCornerShape(15.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = domainIcon(domain),
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(25.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(grad.start.copy(alpha = 0.2f))
                        .border(1.dp, grad.start.copy(alpha = 0.45f), CircleShape)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = if (totalStages > 0) "$totalStages مرحلة" else "...",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, fontSize = 10.sp),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = domain.arabicTitle,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "$questionCount سؤال متنوع",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }

            // Glowing gradient progress bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progress.coerceAtLeast(if (completedStages > 0) 0.06f else 0f))
                        .height(7.dp)
                        .clip(CircleShape)
                        .background(Brush.horizontalGradient(listOf(grad.start, grad.end)))
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$completedStages/$totalStages",
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = grad.start
                )
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    Icon(Icons.Filled.Star, contentDescription = null, tint = StarGold, modifier = Modifier.size(14.dp))
                    Text(
                        text = "$earnedStars",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
