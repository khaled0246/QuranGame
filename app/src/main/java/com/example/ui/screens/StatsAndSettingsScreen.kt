package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.MatchHistoryEntity
import com.example.model.QuizDomain
import com.example.ui.components.AuroraAnimatedBackground
import com.example.ui.components.ModernActionButton
import com.example.ui.components.domainIcon
import com.example.ui.components.formatSignedScore
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.StarGold
import com.example.ui.theme.VividCoral
import com.example.ui.theme.WrongRed
import com.example.ui.theme.domainGradient
import com.example.viewmodel.HomeOverviewState

@Composable
fun StatsAndSettingsScreen(
    state: HomeOverviewState,
    onUpdatePlayerName: (String) -> Unit,
    onUpdatePlayerTwoName: (String) -> Unit,
    onSetSoundEnabled: (Boolean) -> Unit,
    onSetVibrationEnabled: (Boolean) -> Unit,
    onSetDarkTheme: (Boolean) -> Unit,
    onSetUnlockAllStages: (Boolean) -> Unit,
    onClearHistory: () -> Unit
) {
    var p1Draft by remember { mutableStateOf(state.settings.playerName) }
    var p2Draft by remember { mutableStateOf(state.settings.playerTwoDefaultName) }

    LaunchedEffect(state.settings.playerName) { p1Draft = state.settings.playerName }
    LaunchedEffect(state.settings.playerTwoDefaultName) { p2Draft = state.settings.playerTwoDefaultName }

    val overallAccuracy = if (state.totalAnsweredAll > 0) {
        (state.totalCorrectAll * 100) / state.totalAnsweredAll
    } else 0

    AuroraAnimatedBackground {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 700.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text(
                        text = "الإعدادات والإحصائيات",
                        style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                // Players Card
                item {
                    val shape = RoundedCornerShape(24.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.88f))
                            .border(1.4.dp, Brush.linearGradient(listOf(NeonEmerald.copy(alpha = 0.55f), ElectricCyan.copy(alpha = 0.5f))), shape)
                            .padding(16.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Filled.Person, contentDescription = null, tint = NeonEmerald)
                                Text("أسماء اللاعبين", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                            }
                            OutlinedTextField(
                                value = p1Draft,
                                onValueChange = { p1Draft = it },
                                label = { Text("اللاعب الأول (أو اسمك بالبلوتوث)") },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth().testTag("settings_p1_input")
                            )
                            OutlinedTextField(
                                value = p2Draft,
                                onValueChange = { p2Draft = it },
                                label = { Text("اللاعب الثاني (على نفس الجهاز)") },
                                singleLine = true,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.fillMaxWidth().testTag("settings_p2_input")
                            )
                            ModernActionButton(
                                text = "حفظ الأسماء",
                                leadingIcon = Icons.Filled.Save,
                                containerColor = Color(0xFF00C896),
                                endColor = Color(0xFF0EA5E9),
                                glowColor = NeonEmerald,
                                height = 48.dp,
                                testTag = "settings_save_names",
                                onClick = {
                                    onUpdatePlayerName(p1Draft)
                                    onUpdatePlayerTwoName(p2Draft)
                                },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // Switches Card
                item {
                    val shape = RoundedCornerShape(24.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.88f))
                            .border(1.4.dp, Brush.linearGradient(listOf(ElectricViolet.copy(alpha = 0.55f), VividCoral.copy(alpha = 0.45f))), shape)
                    ) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            SettingSwitchRow(
                                icon = Icons.AutoMirrored.Filled.VolumeUp,
                                tint = NeonEmerald,
                                title = "المؤثرات الصوتية",
                                subtitle = "أصوات الجرس والضغط والإجابات والفوز",
                                checked = state.settings.soundEnabled,
                                onCheckedChange = onSetSoundEnabled,
                                tag = "switch_sound"
                            )
                            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            SettingSwitchRow(
                                icon = Icons.Filled.Vibration,
                                tint = ElectricCyan,
                                title = "الاهتزاز التفاعلي",
                                subtitle = "استجابة لمسية عند الضغط والإجابة",
                                checked = state.settings.vibrationEnabled,
                                onCheckedChange = onSetVibrationEnabled,
                                tag = "switch_vibration"
                            )
                            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            SettingSwitchRow(
                                icon = Icons.Filled.DarkMode,
                                tint = RadiantGold,
                                title = "مظهر الأضواء الليلي",
                                subtitle = "ألوان مضيئة وتباين قوي (أو المظهر اللؤلؤي الفاتح)",
                                checked = state.settings.darkThemeEnabled,
                                onCheckedChange = onSetDarkTheme,
                                tag = "switch_dark"
                            )
                            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                            SettingSwitchRow(
                                icon = Icons.Filled.LockOpen,
                                tint = VividCoral,
                                title = "فتح جميع المراحل",
                                subtitle = "العب أي مرحلة من الـ ${state.totalStagesAll} مرحلة فوراً",
                                checked = state.settings.unlockAllStages,
                                onCheckedChange = onSetUnlockAllStages,
                                tag = "switch_unlock_all"
                            )
                        }
                    }
                }

                // Stats Overview Card
                item {
                    val shape = RoundedCornerShape(24.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.88f))
                            .border(1.4.dp, Brush.linearGradient(listOf(StarGold.copy(alpha = 0.55f), ElectricCyan.copy(alpha = 0.45f))), shape)
                            .padding(16.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Filled.BarChart, contentDescription = null, tint = StarGold)
                                Text(
                                    text = "إنجازاتك (${state.totalStagesAll} مرحلة • ${state.totalQuestionsCount} سؤال)",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                )
                            }

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                MiniStatTile("المكتمل", "${state.totalCompletedStagesAll}", NeonEmerald, Modifier.weight(1f))
                                MiniStatTile("النجوم", "${state.totalEarnedStarsAll}", StarGold, Modifier.weight(1f))
                                MiniStatTile("الدقة", "$overallAccuracy%", ElectricCyan, Modifier.weight(1f))
                            }

                            QuizDomain.coreDomains.forEach { domain ->
                                val completed = state.completedStagesByDomain[domain] ?: 0
                                val total = state.domainStageCounts[domain] ?: 0
                                if (completed > 0 && total > 0) {
                                    val frac = (completed.toFloat() / total).coerceIn(0f, 1f)
                                    val grad = domainGradient(domain)
                                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Icon(domainIcon(domain), contentDescription = null, tint = grad.start, modifier = Modifier.size(16.dp))
                                                Text(domain.shortTitle, style = MaterialTheme.typography.labelLarge)
                                            }
                                            Text("$completed / $total مرحلة", style = MaterialTheme.typography.labelSmall, color = grad.start)
                                        }
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(7.dp)
                                                .clip(CircleShape)
                                                .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f))
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth(frac.coerceAtLeast(0.06f))
                                                    .height(7.dp)
                                                    .clip(CircleShape)
                                                    .background(Brush.horizontalGradient(listOf(grad.start, grad.end)))
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Recent Match History
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.History, contentDescription = null, tint = NeonEmerald)
                            Text("آخر المباريات", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        }
                        if (state.matchHistory.isNotEmpty()) {
                            TextButton(onClick = onClearHistory, modifier = Modifier.testTag("clear_history_button")) {
                                Icon(Icons.Filled.DeleteOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("مسح السجل")
                            }
                        }
                    }
                }

                if (state.matchHistory.isEmpty()) {
                    item {
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "لا توجد مباريات مسجلة بعد — ابدأ مرحلة من الرئيسية أو منافسة ثنائية!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(18.dp)
                            )
                        }
                    }
                } else {
                    items(state.matchHistory.take(15), key = { it.id }) { match ->
                        MatchHistoryRow(match)
                    }
                }

                item { Spacer(modifier = Modifier.height(10.dp)) }
            }
        }
    }
}

@Composable
private fun SettingSwitchRow(
    icon: ImageVector,
    tint: Color,
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(tint.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold))
            Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(tag)
        )
    }
}

@Composable
private fun MiniStatTile(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = color.copy(alpha = 0.15f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = color)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun MatchHistoryRow(match: MatchHistoryEntity) {
    val isSolo = match.modeLabel == "فردي" || match.modeLabel.startsWith("مرحلة")
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isSolo) "${match.domainTitle} • ${match.modeLabel}" else "${match.playerOneName} ضد ${match.playerTwoName}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${match.modeLabel} • ${match.domainTitle} • ${match.totalQuestions} سؤال",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = if (isSolo) {
                    "${match.playerOneScore}/${match.playerTwoScore}"
                } else {
                    "${formatSignedScore(match.playerOneScore)} : ${formatSignedScore(match.playerTwoScore)}"
                },
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = if (!isSolo && (match.playerOneScore < 0 || match.playerTwoScore < 0)) {
                    WrongRed
                } else {
                    NeonEmerald
                }
            )
        }
    }
}
