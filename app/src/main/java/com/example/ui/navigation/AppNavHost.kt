package com.example.ui.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bluetooth
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Bluetooth
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.QuizGenerator
import com.example.model.GameMode
import com.example.viewmodel.MainViewModel
import com.example.ui.screens.BluetoothLobbyScreen
import com.example.ui.screens.EncyclopediaScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LevelsScreen
import com.example.ui.screens.QuizArenaScreen
import com.example.ui.screens.StagesScreen
import com.example.ui.screens.StatsAndSettingsScreen

object Routes {
    const val HOME = "home"
    const val LEVELS = "levels"
    const val STAGES = "stages/{levelId}"
    const val BLUETOOTH = "bluetooth"
    const val ENCYCLOPEDIA = "encyclopedia"
    const val SETTINGS = "settings"
    const val ARENA = "arena"

    fun stagesRoute(levelId: Int) = "stages/$levelId"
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
    TopLevelTab(Routes.LEVELS, "المستويات", Icons.Filled.EmojiEvents, Icons.Outlined.EmojiEvents, "nav_levels"),
    TopLevelTab(Routes.BLUETOOTH, "البلوتوث", Icons.Filled.Bluetooth, Icons.Outlined.Bluetooth, "nav_bluetooth"),
    TopLevelTab(Routes.ENCYCLOPEDIA, "السور", Icons.Filled.AutoStories, Icons.Outlined.AutoStories, "nav_encyclopedia"),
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

    val duelLevel by viewModel.duelConfigLevel.collectAsStateWithLifecycle()
    val duelStage by viewModel.duelConfigStage.collectAsStateWithLifecycle()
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
            bottomBar = {
                if (showTopChrome && !useNavRail) {
                    NavigationBar {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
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
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (showTopChrome && useNavRail) {
                    NavigationRail {
                        topTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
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
                            onOpenLevels = {
                                navController.navigate(Routes.LEVELS) { launchSingleTop = true }
                            },
                            onOpenBluetoothLobby = {
                                navController.navigate(Routes.BLUETOOTH) { launchSingleTop = true }
                            },
                            onStartQuickLocalDuel = {
                                viewModel.startLocalTwoPlayerDuel(duelLevel, duelStage, duelQuestionCount)
                                navController.navigate(Routes.ARENA)
                            },
                            onOpenEncyclopedia = {
                                navController.navigate(Routes.ENCYCLOPEDIA) { launchSingleTop = true }
                            }
                        )
                    }

                    composable(Routes.LEVELS) {
                        LevelsScreen(
                            levels = homeState.levels,
                            stagesByLevel = homeState.stagesByLevel,
                            onSelectLevel = { levelId ->
                                navController.navigate(Routes.stagesRoute(levelId))
                            }
                        )
                    }

                    composable(
                        route = Routes.STAGES,
                        arguments = listOf(navArgument("levelId") { type = NavType.IntType })
                    ) { entry ->
                        val levelId = entry.arguments?.getInt("levelId") ?: 1
                        val level = QuizGenerator.levels.find { it.id == levelId } ?: QuizGenerator.levels.first()
                        val stages = homeState.stagesByLevel[levelId].orEmpty()
                        StagesScreen(
                            level = level,
                            stages = stages,
                            onBack = { navController.popBackStack() },
                            onStartStage = { stageNum ->
                                viewModel.startSoloQuiz(levelId, stageNum)
                                navController.navigate(Routes.ARENA)
                            }
                        )
                    }

                    composable(Routes.BLUETOOTH) {
                        BluetoothLobbyScreen(
                            bluetoothManager = viewModel.bluetoothManager,
                            connectionState = btConnectionState,
                            statusMessage = btStatusMessage,
                            isHost = btIsHost,
                            remotePlayerName = btRemoteName,
                            pairedDevices = btPaired,
                            discoveredDevices = btDiscovered,
                            isScanning = btScanning,
                            selectedLevel = duelLevel,
                            selectedStage = duelStage,
                            selectedQuestionCount = duelQuestionCount,
                            onSelectLevel = viewModel::setDuelConfigLevel,
                            onSelectStage = viewModel::setDuelConfigStage,
                            onSelectQuestionCount = viewModel::setDuelConfigQuestionCount,
                            onStartHosting = viewModel::startBluetoothHosting,
                            onConnectDevice = { item -> viewModel.connectBluetoothDevice(item.device) },
                            onStartBluetoothDuel = viewModel::startBluetoothDuelAsHost,
                            onDisconnect = { viewModel.bluetoothManager.disconnect() },
                            onStartLocalTwoPlayerDuel = {
                                viewModel.startLocalTwoPlayerDuel(duelLevel, duelStage, duelQuestionCount)
                                navController.navigate(Routes.ARENA)
                            }
                        )
                    }

                    composable(Routes.ENCYCLOPEDIA) {
                        EncyclopediaScreen(
                            surahs = homeState.filteredSurahs,
                            query = homeState.encyclopediaQuery,
                            filter = homeState.encyclopediaFilter,
                            onQueryChange = viewModel::updateEncyclopediaQuery,
                            onFilterChange = viewModel::updateEncyclopediaFilter
                        )
                    }

                    composable(Routes.SETTINGS) {
                        StatsAndSettingsScreen(
                            state = homeState,
                            onUpdatePlayerName = viewModel::updatePlayerName,
                            onSetSoundEnabled = viewModel::setSoundEnabled,
                            onSetVibrationEnabled = viewModel::setVibrationEnabled,
                            onSetDarkTheme = viewModel::setDarkThemeEnabled,
                            onSetUnlockAll = viewModel::setUnlockAllStages,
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
                            onReplay = {
                                val cur = activeQuiz ?: return@QuizArenaScreen
                                when (cur.mode) {
                                    GameMode.SOLO -> viewModel.startSoloQuiz(cur.levelId, cur.stageNumber)
                                    GameMode.LOCAL_TWO_PLAYER -> viewModel.startLocalTwoPlayerDuel(
                                        cur.levelId,
                                        cur.stageNumber,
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
