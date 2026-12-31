package com.example.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.GameMode
import com.example.model.QuizDomain
import com.example.ui.screens.BluetoothLobbyScreen
import com.example.ui.screens.DomainStagesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuizArenaScreen
import com.example.ui.screens.StatsAndSettingsScreen
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.NeonEmerald
import com.example.viewmodel.MainViewModel

object Routes {
    const val HOME = "home"
    const val STAGES = "stages/{domainId}"
    const val DUEL = "duel"
    const val SETTINGS = "settings"
    const val ARENA = "arena"

    fun stagesRoute(domainId: String) = "stages/$domainId"
}

private data class TopLevelTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val tag: String
)

private val topTabs = listOf(
    TopLevelTab(Routes.HOME, "الرئيسية", Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
    TopLevelTab(Routes.DUEL, "المنافسة", Icons.Filled.Groups, Icons.Outlined.Groups, "nav_duel"),
    TopLevelTab(Routes.SETTINGS, "الإعدادات", Icons.Filled.Settings, Icons.Outlined.Settings, "nav_settings")
)

@Composable
fun AppNavHost(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: Routes.HOME

    val homeState by viewModel.homeState.collectAsStateWithLifecycle()
    val activeQuiz by viewModel.activeQuiz.collectAsStateWithLifecycle()
    val navigateToDuel by viewModel.navigateToDuelArena.collectAsStateWithLifecycle()

    val btConnectionState by viewModel.bluetoothManager.connectionState.collectAsStateWithLifecycle()
    val btStatusMessage by viewModel.bluetoothManager.statusMessage.collectAsStateWithLifecycle()
    val btIsHost by viewModel.bluetoothManager.isHost.collectAsStateWithLifecycle()
    val btRemoteName by viewModel.bluetoothManager.remotePlayerName.collectAsStateWithLifecycle()
    val btPaired by viewModel.bluetoothManager.pairedDevices.collectAsStateWithLifecycle()
    val btDiscovered by viewModel.bluetoothManager.discoveredDevices.collectAsStateWithLifecycle()
    val btScanning by viewModel.bluetoothManager.isScanning.collectAsStateWithLifecycle()

    val duelDomain by viewModel.duelConfigDomain.collectAsStateWithLifecycle()
    val duelQuestionCount by viewModel.duelConfigQuestionCount.collectAsStateWithLifecycle()

    LaunchedEffect(navigateToDuel) {
        if (navigateToDuel) {
            viewModel.consumeDuelNavigation()
            navController.navigate(Routes.ARENA) {
                launchSingleTop = true
            }
        }
    }

    val showTopChrome = currentRoute in topTabs.map { it.route }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (showTopChrome && !useNavRail) {
                    GlowingFloatingBottomBar(
                        currentRoute = currentRoute,
                        onSelectTab = { route ->
                            viewModel.playTap()
                            navController.navigate(route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopChrome && useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
                    ) {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    viewModel.playTap()
                                    navController.navigate(tab.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag(tab.tag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = Routes.HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(Routes.HOME) {
                        HomeScreen(
                            state = homeState,
                            onOpenDomainStages = { domain ->
                                viewModel.playTap()
                                navController.navigate(Routes.stagesRoute(domain.id))
                            },
                            onStartMixedChallenge = {
                                viewModel.startSoloQuiz(domain = QuizDomain.ALL_MIXED, questionCount = 15)
                                navController.navigate(Routes.ARENA)
                            },
                            onOpenDuelLobby = {
                                viewModel.playTap()
                                navController.navigate(Routes.DUEL) { launchSingleTop = true }
                            },
                            onStartQuickLocalDuel = {
                                viewModel.startLocalTwoPlayerDuel(duelDomain, duelQuestionCount)
                                navController.navigate(Routes.ARENA)
                            },
                            onToggleSound = {
                                viewModel.setSoundEnabled(!homeState.settings.soundEnabled)
                            },
                            onToggleDarkTheme = {
                                viewModel.setDarkThemeEnabled(!homeState.settings.darkThemeEnabled)
                            }
                        )
                    }

                    composable(
                        route = Routes.STAGES,
                        arguments = listOf(navArgument("domainId") { type = NavType.StringType })
                    ) { entry ->
                        val domainId = entry.arguments?.getString("domainId") ?: QuizDomain.QURAN.id
                        val domain = QuizDomain.fromId(domainId)
                        val stages = homeState.stagesByDomain[domain].orEmpty()
                        DomainStagesScreen(
                            domain = domain,
                            stages = stages,
                            totalQuestions = homeState.domainCounts[domain] ?: 0,
                            unlockAllEnabled = homeState.settings.unlockAllStages,
                            onToggleUnlockAll = viewModel::setUnlockAllStages,
                            onBack = {
                                viewModel.playTap()
                                navController.popBackStack()
                            },
                            onStartStage = { stageNum ->
                                viewModel.startDomainStage(domain, stageNum)
                                navController.navigate(Routes.ARENA)
                            }
                        )
                    }

                    composable(Routes.DUEL) {
                        BluetoothLobbyScreen(
                            bluetoothManager = viewModel.bluetoothManager,
                            connectionState = btConnectionState,
                            statusMessage = btStatusMessage,
                            isHost = btIsHost,
                            remotePlayerName = btRemoteName,
                            pairedDevices = btPaired,
                            discoveredDevices = btDiscovered,
                            isScanning = btScanning,
                            selectedDomain = duelDomain,
                            selectedQuestionCount = duelQuestionCount,
                            onSelectDomain = viewModel::setDuelConfigDomain,
                            onSelectQuestionCount = viewModel::setDuelConfigQuestionCount,
                            onStartHosting = viewModel::startBluetoothHosting,
                            onConnectDevice = { item -> viewModel.connectBluetoothDevice(item.device) },
                            onStartBluetoothDuel = viewModel::startBluetoothDuelAsHost,
                            onDisconnect = {
                                viewModel.playTap()
                                viewModel.bluetoothManager.disconnect()
                            },
                            onStartLocalTwoPlayerDuel = {
                                viewModel.startLocalTwoPlayerDuel(duelDomain, duelQuestionCount)
                                navController.navigate(Routes.ARENA)
                            }
                        )
                    }

                    composable(Routes.SETTINGS) {
                        StatsAndSettingsScreen(
                            state = homeState,
                            onUpdatePlayerName = viewModel::updatePlayerName,
                            onUpdatePlayerTwoName = viewModel::updatePlayerTwoName,
                            onSetSoundEnabled = viewModel::setSoundEnabled,
                            onSetVibrationEnabled = viewModel::setVibrationEnabled,
                            onSetDarkTheme = viewModel::setDarkThemeEnabled,
                            onSetUnlockAllStages = viewModel::setUnlockAllStages,
                            onClearHistory = viewModel::clearMatchHistory
                        )
                    }

                    composable(Routes.ARENA) {
                        QuizArenaScreen(
                            state = activeQuiz,
                            onBuzz = viewModel::onBuzzerPressed,
                            onSelectOption = { optIdx ->
                                val cur = activeQuiz
                                if (cur?.mode == GameMode.SOLO) {
                                    viewModel.onSoloAnswerSelected(optIdx)
                                } else {
                                    viewModel.onDuelAnswerSelected(optIdx)
                                }
                            },
                            onUseLifeline = viewModel::useLifeline,
                            onNextStage = {
                                val cur = activeQuiz ?: return@QuizArenaScreen
                                val nextStage = (cur.stageNumber ?: 0) + 1
                                viewModel.startDomainStage(cur.domain, nextStage)
                            },
                            onReplay = {
                                val cur = activeQuiz ?: return@QuizArenaScreen
                                when (cur.mode) {
                                    GameMode.SOLO -> {
                                        if (cur.stageNumber != null) {
                                            viewModel.startDomainStage(cur.domain, cur.stageNumber)
                                        } else {
                                            viewModel.startSoloQuiz(cur.domain, cur.questions.size)
                                        }
                                    }
                                    GameMode.LOCAL_TWO_PLAYER -> viewModel.startLocalTwoPlayerDuel(
                                        cur.domain,
                                        cur.questions.size
                                    )
                                    GameMode.BLUETOOTH_DUEL -> viewModel.startBluetoothDuelAsHost()
                                }
                            },
                            onExit = {
                                viewModel.exitActiveQuiz()
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GlowingFloatingBottomBar(
    currentRoute: String,
    onSelectTab: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Transparent)
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        val barShape = RoundedCornerShape(28.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(barShape)
                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.94f))
                .border(
                    width = 1.4.dp,
                    brush = Brush.horizontalGradient(
                        listOf(
                            NeonEmerald.copy(alpha = 0.55f),
                            ElectricViolet.copy(alpha = 0.55f),
                            ElectricCyan.copy(alpha = 0.55f)
                        )
                    ),
                    shape = barShape
                )
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            topTabs.forEach { tab ->
                val selected = currentRoute == tab.route
                val itemShape = RoundedCornerShape(22.dp)
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .clip(itemShape)
                        .background(
                            if (selected) {
                                Brush.horizontalGradient(listOf(NeonEmerald, ElectricCyan))
                            } else {
                                Brush.horizontalGradient(listOf(Color.Transparent, Color.Transparent))
                            }
                        )
                        .clickable(
                            interactionSource = null,
                            indication = ripple(color = NeonEmerald),
                            onClick = { onSelectTab(tab.route) }
                        )
                        .testTag(tab.tag)
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Icon(
                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                            contentDescription = tab.label,
                            tint = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = tab.label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                            ),
                            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
