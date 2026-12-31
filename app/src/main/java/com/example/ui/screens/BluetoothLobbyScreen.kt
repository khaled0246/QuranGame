package com.example.ui.screens

import android.bluetooth.BluetoothAdapter
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.BluetoothConnected
import androidx.compose.material.icons.filled.BluetoothSearching
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WifiTethering
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bluetooth.BluetoothConnectionState
import com.example.bluetooth.BluetoothDuelManager
import com.example.bluetooth.DiscoveredDeviceItem
import com.example.data.QuizGenerator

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
    selectedLevel: Int,
    selectedStage: Int,
    selectedQuestionCount: Int,
    onSelectLevel: (Int) -> Unit,
    onSelectStage: (Int) -> Unit,
    onSelectQuestionCount: (Int) -> Unit,
    onStartHosting: () -> Unit,
    onConnectDevice: (DiscoveredDeviceItem) -> Unit,
    onStartBluetoothDuel: () -> Unit,
    onDisconnect: () -> Unit,
    onStartLocalTwoPlayerDuel: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Host, 1 = Join
    var hasPermissions by remember { mutableStateOf(bluetoothManager.hasAllPermissions()) }
    var isBtEnabled by remember { mutableStateOf(bluetoothManager.isBluetoothEnabled()) }
    val btSupported = remember { bluetoothManager.isBluetoothSupported() }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        hasPermissions = results.values.all { it } || bluetoothManager.hasAllPermissions()
        isBtEnabled = bluetoothManager.isBluetoothEnabled()
        if (hasPermissions && isBtEnabled) {
            bluetoothManager.refreshPairedDevices()
        }
    }

    val enableBtLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) {
        isBtEnabled = bluetoothManager.isBluetoothEnabled()
        if (hasPermissions && isBtEnabled) {
            bluetoothManager.refreshPairedDevices()
        }
    }

    val discoverableLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { }

    LaunchedEffect(hasPermissions, isBtEnabled) {
        if (hasPermissions && isBtEnabled) {
            bluetoothManager.refreshPairedDevices()
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column {
                    Text(
                        text = "تحدي البلوتوث الثنائي",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "اربط جهازين عبر البلوتوث، واضغط زر الأسبقية أولاً لتظهر لك الاختيارات!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Bluetooth Support / Permissions / Enable Gate
            if (!btSupported) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "محوّل البلوتوث غير متاح على هذا الجهاز",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "يمكنك استخدام «تحدي الجهاز الواحد» بالأسفل لتجربة نفس نظام زر الأسبقية بين لاعبين على شاشة واحدة.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            } else if (!hasPermissions || !isBtEnabled) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Bluetooth,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "تجهيز اتصال البلوتوث",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (!hasPermissions) {
                                    "يحتاج التطبيق إلى أذونات الأجهزة القريبة (البلوتوث) لاكتشاف جهاز صديقك والاتصال به."
                                } else {
                                    "البلوتوث مطفأ حالياً. قم بتشغيله لإنشاء غرفة أو الانضمام لمنافس."
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = {
                                    if (!hasPermissions) {
                                        permissionLauncher.launch(bluetoothManager.requiredPermissions())
                                    } else {
                                        enableBtLauncher.launch(Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE))
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("bt_setup_button")
                            ) {
                                Text(if (!hasPermissions) "منح أذونات البلوتوث" else "تشغيل البلوتوث")
                            }
                        }
                    }
                }
            }

            // Connection Status Card when Hosting, Connecting, Connected, or Error
            if (connectionState != BluetoothConnectionState.IDLE) {
                item {
                    val isConnected = connectionState == BluetoothConnectionState.CONNECTED
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isConnected) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.surface
                            }
                        ),
                        border = BorderStroke(
                            1.5.dp,
                            if (isConnected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (isConnected) {
                                        Icon(
                                            imageVector = Icons.Filled.BluetoothConnected,
                                            contentDescription = "متصل",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    } else {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(22.dp),
                                            strokeWidth = 2.5.dp
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column {
                                        Text(
                                            text = if (isConnected) "تم الاتصال بنجاح!" else "حالة الاتصال",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = statusMessage.ifEmpty { "جاري التجهيز..." },
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                }
                                OutlinedButton(
                                    onClick = onDisconnect,
                                    modifier = Modifier.testTag("bt_disconnect_button")
                                ) {
                                    Text("إلغاء")
                                }
                            }

                            if (isConnected && isHost) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Button(
                                    onClick = onStartBluetoothDuel,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .testTag("bt_start_match_button"),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Icon(Icons.Filled.PlayArrow, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("ابدأ التحدي مع $remotePlayerName الآن!")
                                }
                            } else if (isConnected && !isHost) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "بانتظار المضيف لاختيار المستوى والمرحلة وبدء المسابقة...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }

            // Host vs Join Segmented Switcher
            if (btSupported && hasPermissions && isBtEnabled && connectionState != BluetoothConnectionState.CONNECTED) {
                item {
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        SegmentedButton(
                            selected = selectedTab == 0,
                            onClick = { selectedTab = 0 },
                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                            modifier = Modifier.testTag("bt_tab_host")
                        ) {
                            Text("استضافة تحدي (المضيف)")
                        }
                        SegmentedButton(
                            selected = selectedTab == 1,
                            onClick = { selectedTab = 1 },
                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                            modifier = Modifier.testTag("bt_tab_join")
                        ) {
                            Text("انضمام لمضيف (الضيف)")
                        }
                    }
                }
            }

            // Round Configuration (Level 1..12, Stage 1..10, Questions 10/15/20)
            if (selectedTab == 0 || (connectionState == BluetoothConnectionState.CONNECTED && isHost)) {
                item {
                    Card(
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "إعدادات جولة التحدي",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "اختر المستوى (1 إلى 12):",
                                style = MaterialTheme.typography.labelLarge
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(QuizGenerator.levels) { lvl ->
                                    FilterChip(
                                        selected = selectedLevel == lvl.id,
                                        onClick = { onSelectLevel(lvl.id) },
                                        label = { Text("${lvl.id}. ${lvl.title}") }
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "اختر المرحلة (1 إلى 10):",
                                style = MaterialTheme.typography.labelLarge
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items((1..QuizGenerator.STAGES_PER_LEVEL).toList()) { stg ->
                                    FilterChip(
                                        selected = selectedStage == stg,
                                        onClick = { onSelectStage(stg) },
                                        label = { Text("المرحلة $stg") }
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "عدد الأسئلة:",
                                style = MaterialTheme.typography.labelLarge
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf(10, 15, 20).forEach { qCount ->
                                    FilterChip(
                                        selected = selectedQuestionCount == qCount,
                                        onClick = { onSelectQuestionCount(qCount) },
                                        label = { Text("$qCount سؤال") }
                                    )
                                }
                            }

                            if (btSupported && hasPermissions && isBtEnabled && connectionState == BluetoothConnectionState.IDLE) {
                                Spacer(modifier = Modifier.height(14.dp))
                                Button(
                                    onClick = {
                                        onStartHosting()
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(52.dp)
                                        .testTag("bt_host_open_button"),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Filled.WifiTethering, contentDescription = null)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("فتح غرفة البلوتوث وانتظار المنافس")
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedButton(
                                    onClick = {
                                        val discIntent = Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE).apply {
                                            putExtra(BluetoothAdapter.EXTRA_DISCOVERABLE_DURATION, 180)
                                        }
                                        discoverableLauncher.launch(discIntent)
                                    },
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("اجعل جهازي مرئياً لمدة 3 دقائق")
                                }
                            }
                        }
                    }
                }
            }

            // Join Tab: Paired & Discovered Bluetooth Devices
            if (selectedTab == 1 && btSupported && hasPermissions && isBtEnabled && connectionState != BluetoothConnectionState.CONNECTED) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "الأجهزة المقترنة والقريبة",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        OutlinedButton(
                            onClick = {
                                if (isScanning) bluetoothManager.stopDiscovery()
                                else bluetoothManager.startDiscovery()
                            },
                            modifier = Modifier.testTag("bt_scan_button")
                        ) {
                            Icon(
                                imageVector = if (isScanning) Icons.Filled.BluetoothSearching else Icons.Filled.Refresh,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isScanning) "إيقاف البحث" else "بحث عن أجهزة")
                        }
                    }
                }

                val combined = (pairedDevices + discoveredDevices).distinctBy { it.address }
                if (combined.isEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.BluetoothSearching,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(36.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "لا توجد أجهزة ظاهرة حالياً",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "تأكد من تفعيل البلوتوث في الجهازين وفتح الغرفة لدى المضيف، ثم اضغط «بحث عن أجهزة».",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(combined, key = { it.address }) { dev ->
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onConnectDevice(dev) }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Bluetooth,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = dev.name,
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                        Text(
                                            text = if (dev.isPaired) "مقترن • ${dev.address}" else dev.address,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = MaterialTheme.colorScheme.primary
                                ) {
                                    Text(
                                        text = "اتصال",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bonus: Same-device 2-player Buzzer Duel (great for instant testing or face-to-face play!)
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.weight(1f),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Groups,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(30.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "تحدي سريع على نفس الجهاز",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "جرّب سباق زر الأسبقية بين لاعبين على شاشة واحدة فوراً",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Button(
                            onClick = onStartLocalTwoPlayerDuel,
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                            modifier = Modifier.testTag("start_local_two_player_button")
                        ) {
                            Text("العب الآن")
                        }
                    }
                }
            }
        }
    }
}
