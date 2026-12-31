package com.example.ui.screens

import android.bluetooth.BluetoothAdapter
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.BluetoothConnected
import androidx.compose.material.icons.filled.BluetoothSearching
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.bluetooth.BluetoothConnectionState
import com.example.bluetooth.BluetoothDuelManager
import com.example.bluetooth.DiscoveredDeviceItem
import com.example.model.QuizDomain
import com.example.ui.components.AuroraAnimatedBackground
import com.example.ui.components.ModernActionButton
import com.example.ui.components.domainIcon
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.RadiantGold
import com.example.ui.theme.VividCoral
import com.example.ui.theme.WrongRed
import com.example.ui.theme.domainGradient

@Composable
fun BluetoothLobbyScreen(
    bluetoothManager: BluetoothDuelManager,
    connectionState: BluetoothConnectionState,
    statusMessage: String,
    isHost: Boolean,
    remotePlayerName: String,
    pairedDevices: List<DiscoveredDeviceItem>,
    discoveredDevices: List<DiscoveredDeviceItem>,
    isScanning: Boolean,
    selectedDomain: QuizDomain,
    selectedQuestionCount: Int,
    onSelectDomain: (QuizDomain) -> Unit,
    onSelectQuestionCount: (Int) -> Unit,
    onStartHosting: () -> Unit,
    onConnectDevice: (DiscoveredDeviceItem) -> Unit,
    onStartBluetoothDuel: () -> Unit,
    onDisconnect: () -> Unit,
    onStartLocalTwoPlayerDuel: () -> Unit
) {
    var hasPermissions by remember { mutableStateOf(bluetoothManager.hasAllPermissions()) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { result ->
        hasPermissions = result.values.all { it }
        if (hasPermissions) {
            bluetoothManager.refreshPairedDevices()
        }
    }

    val discoverableLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { }

    LaunchedEffect(hasPermissions) {
        if (hasPermissions) {
            bluetoothManager.refreshPairedDevices()
        }
    }

    val requiredPermissions = remember { bluetoothManager.requiredPermissions() }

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
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "ساحة المنافسة الثنائية",
                            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "اختر المجال وعدد الأسئلة، ثم تنافس عبر البلوتوث أو نفس الجهاز",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Glowing rule banner
                item {
                    val shape = RoundedCornerShape(22.dp)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(RadiantGold.copy(alpha = 0.22f), VividCoral.copy(alpha = 0.18f))
                                )
                            )
                            .border(
                                1.4.dp,
                                Brush.horizontalGradient(listOf(RadiantGold, VividCoral)),
                                shape
                            )
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(listOf(RadiantGold, VividCoral))),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.Timer, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                        }
                        Text(
                            text = "الأسرع يضغط وتُقفل الإجابة عند الخصم • صح +1 • خطأ -1 • فرصة 5 ثوانٍ للثاني",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Match Setup Card
                item {
                    val shape = RoundedCornerShape(26.dp)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.88f))
                            .border(
                                1.5.dp,
                                Brush.linearGradient(listOf(NeonEmerald.copy(alpha = 0.6f), ElectricViolet.copy(alpha = 0.6f))),
                                shape
                            )
                            .padding(18.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Text(
                                text = "اختر مجال الأسئلة",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                QuizDomain.entries.forEach { domain ->
                                    val selected = domain == selectedDomain
                                    val grad = domainGradient(domain)
                                    FilterChip(
                                        selected = selected,
                                        onClick = { onSelectDomain(domain) },
                                        label = { Text(domain.shortTitle, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = domainIcon(domain),
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = grad.start.copy(alpha = 0.3f),
                                            selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                                            selectedLeadingIconColor = grad.start
                                        ),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("duel_domain_${domain.id}")
                                    )
                                }
                            }

                            Text(
                                text = "عدد الأسئلة (عشوائية بدون تكرار)",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(10, 15, 20, 30).forEach { count ->
                                    val selected = count == selectedQuestionCount
                                    FilterChip(
                                        selected = selected,
                                        onClick = { onSelectQuestionCount(count) },
                                        label = { Text("$count", fontWeight = FontWeight.Bold) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = ElectricCyan.copy(alpha = 0.28f),
                                            selectedLabelColor = MaterialTheme.colorScheme.onSurface
                                        ),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("duel_count_$count")
                                    )
                                }
                            }

                            ModernActionButton(
                                text = "ابدأ تحدي نفس الجهاز الآن",
                                subtitle = "${selectedDomain.arabicTitle} • $selectedQuestionCount سؤال",
                                leadingIcon = Icons.Filled.Groups,
                                containerColor = Color(0xFF00C896),
                                endColor = Color(0xFF0EA5E9),
                                glowColor = NeonEmerald,
                                height = 56.dp,
                                testTag = "start_local_duel_button",
                                onClick = onStartLocalTwoPlayerDuel,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                // Bluetooth Connection Card
                item {
                    val shape = RoundedCornerShape(26.dp)
                    val isConn = connectionState == BluetoothConnectionState.CONNECTED
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(shape)
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.88f))
                            .border(
                                width = if (isConn) 2.dp else 1.5.dp,
                                brush = Brush.linearGradient(
                                    if (isConn) listOf(CorrectGreen, ElectricCyan)
                                    else listOf(ElectricCyan.copy(alpha = 0.6f), Color(0xFF6366F1).copy(alpha = 0.6f))
                                ),
                                shape = shape
                            )
                            .padding(18.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(Brush.linearGradient(listOf(Color(0xFF0EA5E9), Color(0xFF6366F1)))),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = when (connectionState) {
                                            BluetoothConnectionState.CONNECTED -> Icons.Filled.BluetoothConnected
                                            BluetoothConnectionState.HOSTING_WAITING,
                                            BluetoothConnectionState.CONNECTING -> Icons.Filled.BluetoothSearching
                                            else -> Icons.Filled.Bluetooth
                                        },
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        text = "اللعب عبر البلوتوث (هاتفين)",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                    )
                                    Text(
                                        text = statusMessage.ifBlank { "اختر إنشاء غرفة أو ابحث عن هاتف منافس" },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (connectionState == BluetoothConnectionState.ERROR) WrongRed
                                        else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            if (!hasPermissions) {
                                ModernActionButton(
                                    text = "تفعيل صلاحيات البلوتوث",
                                    leadingIcon = Icons.Filled.Bluetooth,
                                    containerColor = Color(0xFF3B82F6),
                                    endColor = Color(0xFF8B5CF6),
                                    glowColor = ElectricViolet,
                                    testTag = "grant_bt_permission_button",
                                    onClick = { permissionLauncher.launch(requiredPermissions) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } else when (connectionState) {
                                BluetoothConnectionState.CONNECTED -> {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = CorrectGreen.copy(alpha = 0.16f),
                                        border = BorderStroke(1.dp, CorrectGreen),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "متصل مع: $remotePlayerName",
                                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                            color = CorrectGreen,
                                            modifier = Modifier.padding(12.dp)
                                        )
                                    }
                                    if (isHost) {
                                        ModernActionButton(
                                            text = "بدء المباراة الآن",
                                            leadingIcon = Icons.Filled.PlayArrow,
                                            containerColor = CorrectGreen,
                                            endColor = ElectricCyan,
                                            glowColor = CorrectGreen,
                                            testTag = "start_bt_match_button",
                                            onClick = onStartBluetoothDuel,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    } else {
                                        Text(
                                            text = "في انتظار المضيف لبدء المباراة...",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    TextButton(onClick = onDisconnect, modifier = Modifier.align(Alignment.End)) {
                                        Icon(Icons.Filled.Close, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("قطع الاتصال")
                                    }
                                }
                                BluetoothConnectionState.HOSTING_WAITING,
                                BluetoothConnectionState.CONNECTING -> {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(22.dp),
                                            strokeWidth = 2.5.dp,
                                            color = ElectricCyan
                                        )
                                        Text(
                                            text = if (connectionState == BluetoothConnectionState.HOSTING_WAITING) {
                                                "جهازك جاهز لاستقبال المنافس..."
                                            } else {
                                                "جارٍ الاتصال..."
                                            },
                                            style = MaterialTheme.typography.bodyMedium,
                                            modifier = Modifier.weight(1f)
                                        )
                                        OutlinedButton(onClick = onDisconnect) {
                                            Text("إلغاء")
                                        }
                                    }
                                }
                                else -> {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        ModernActionButton(
                                            text = "إنشاء غرفة",
                                            leadingIcon = Icons.Filled.Bluetooth,
                                            containerColor = Color(0xFF0EA5E9),
                                            endColor = Color(0xFF6366F1),
                                            glowColor = ElectricCyan,
                                            height = 50.dp,
                                            testTag = "bt_host_button",
                                            onClick = {
                                                if (bluetoothManager.isBluetoothSupported() && bluetoothManager.isBluetoothEnabled()) {
                                                    val intent = Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE).apply {
                                                        putExtra(BluetoothAdapter.EXTRA_DISCOVERABLE_DURATION, 180)
                                                    }
                                                    discoverableLauncher.launch(intent)
                                                }
                                                onStartHosting()
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                        ModernActionButton(
                                            text = if (isScanning) "جارٍ البحث" else "بحث عن أجهزة",
                                            leadingIcon = if (isScanning) Icons.Filled.BluetoothSearching else Icons.Filled.Refresh,
                                            containerColor = Color(0xFF7C3AED),
                                            endColor = Color(0xFFEC4899),
                                            glowColor = ElectricViolet,
                                            enableShimmer = isScanning,
                                            height = 50.dp,
                                            testTag = "bt_scan_button",
                                            onClick = {
                                                bluetoothManager.refreshPairedDevices()
                                                bluetoothManager.startDiscovery()
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }

                                    val allDevices = (pairedDevices + discoveredDevices).distinctBy { it.address }
                                    if (allDevices.isNotEmpty()) {
                                        Text(
                                            text = "الأجهزة المتاحة",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        allDevices.forEach { item ->
                                            DeviceRow(item = item, onConnect = { onConnectDevice(item) })
                                        }
                                    }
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
private fun DeviceRow(
    item: DiscoveredDeviceItem,
    onConnect: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onConnect),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.35f))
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
                    text = item.name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (item.isPaired) "مقترن • ${item.address}" else item.address,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "اتصال",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = ElectricCyan
            )
        }
    }
}
