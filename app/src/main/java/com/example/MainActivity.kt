package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Public
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.local.AppDatabase
import com.example.data.repository.RekreAktifRepository
import com.example.ui.components.AtmosphericSportBackground
import com.example.ui.components.FloatingGlassBottomBar
import com.example.ui.components.FloatingNavItem
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProgramDetailScreen
import com.example.ui.screens.SdgImpactScreen
import com.example.ui.screens.StatsScreen
import com.example.ui.screens.WorkoutPlayerScreen
import com.example.ui.theme.RekreAktifTheme
import com.example.ui.viewmodel.RekreAktifViewModel
import com.example.ui.viewmodel.WorkoutPlayerViewModel

object NavRoutes {
    const val HOME = "home"
    const val STATS = "stats"
    const val SDG = "sdg_impact"
    const val DETAIL = "detail/{programId}"
    const val PLAYER = "player/{programId}/{lowImpact}"

    fun detail(programId: String) = "detail/$programId"
    fun player(programId: String, lowImpact: Boolean) = "player/$programId/$lowImpact"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        val database = AppDatabase.getInstance(applicationContext)
        val repository = RekreAktifRepository(
            activityLogDao = database.activityLogDao(),
            userGoalDao = database.userGoalDao(),
            trialFeedbackDao = database.trialFeedbackDao()
        )

        setContent {
            RekreAktifTheme {
                RekreAktifApp(repository = repository)
            }
        }
    }
}

@Composable
fun RekreAktifApp(repository: RekreAktifRepository) {
    val navController = rememberNavController()
    val mainViewModel: RekreAktifViewModel = viewModel(
        factory = RekreAktifViewModel.Factory(repository)
    )
    val uiState by mainViewModel.uiState.collectAsStateWithLifecycle()
    val filterCriteria by mainViewModel.filterCriteria.collectAsStateWithLifecycle()
    val recommendations by mainViewModel.recommendations.collectAsStateWithLifecycle()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: NavRoutes.HOME

    val homeLabel = stringResource(id = R.string.nav_discover)
    val statsLabel = stringResource(id = R.string.nav_stats)
    val sdgLabel = stringResource(id = R.string.nav_sdg)

    val bottomItems = remember(homeLabel, statsLabel, sdgLabel) {
        listOf(
            FloatingNavItem(
                route = NavRoutes.HOME,
                label = homeLabel,
                selectedIcon = Icons.Filled.Explore,
                unselectedIcon = Icons.Outlined.Explore,
                testTag = "nav_home"
            ),
            FloatingNavItem(
                route = NavRoutes.STATS,
                label = statsLabel,
                selectedIcon = Icons.Filled.BarChart,
                unselectedIcon = Icons.Outlined.BarChart,
                testTag = "nav_stats"
            ),
            FloatingNavItem(
                route = NavRoutes.SDG,
                label = sdgLabel,
                selectedIcon = Icons.Filled.Public,
                unselectedIcon = Icons.Outlined.Public,
                testTag = "nav_sdg"
            )
        )
    }

    val showBottomBar = currentRoute in listOf(NavRoutes.HOME, NavRoutes.STATS, NavRoutes.SDG)

    AtmosphericSportBackground {
        Box(modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController = navController,
                startDestination = NavRoutes.HOME,
                modifier = Modifier.fillMaxSize()
            ) {
                composable(NavRoutes.HOME) {
                    HomeScreen(
                        uiState = uiState,
                        filterCriteria = filterCriteria,
                        recommendations = recommendations,
                        onSelectSpace = mainViewModel::selectSpace,
                        onSelectLevel = mainViewModel::selectLevel,
                        onSelectMaxDuration = mainViewModel::selectMaxDuration,
                        onToggleLowImpactOnly = mainViewModel::toggleLowImpactOnly,
                        onSearchQueryChange = mainViewModel::updateSearchQuery,
                        onClearFilters = mainViewModel::clearFilters,
                        onAdjustDailyTarget = mainViewModel::adjustDailyTarget,
                        onUpdateDisplayName = mainViewModel::updateDisplayName,
                        onOpenProgram = { programId ->
                            navController.navigate(NavRoutes.detail(programId))
                        },
                        onQuickStartExpress = {
                            navController.navigate(NavRoutes.player("express_5min_energy", false))
                        }
                    )
                }

                composable(NavRoutes.STATS) {
                    StatsScreen(
                        uiState = uiState,
                        onDeleteLog = mainViewModel::deleteActivityLog
                    )
                }

                composable(NavRoutes.SDG) {
                    SdgImpactScreen(
                        uiState = uiState,
                        onSubmitTrialFeedback = mainViewModel::submitTrialFeedback,
                        onDeleteTrialFeedback = mainViewModel::deleteTrialFeedback
                    )
                }

                composable(
                    route = NavRoutes.DETAIL,
                    arguments = listOf(navArgument("programId") { type = NavType.StringType })
                ) { entry ->
                    val programId = entry.arguments?.getString("programId") ?: "morning_mobility_flow"
                    val program = remember(programId) { mainViewModel.getProgramById(programId) }
                    ProgramDetailScreen(
                        program = program,
                        onBack = { navController.popBackStack() },
                        onStartWorkout = { lowImpact ->
                            navController.navigate(NavRoutes.player(programId, lowImpact))
                        }
                    )
                }

                composable(
                    route = NavRoutes.PLAYER,
                    arguments = listOf(
                        navArgument("programId") { type = NavType.StringType },
                        navArgument("lowImpact") { type = NavType.BoolType }
                    )
                ) { entry ->
                    val programId = entry.arguments?.getString("programId") ?: "morning_mobility_flow"
                    val lowImpact = entry.arguments?.getBoolean("lowImpact") ?: false
                    val playerViewModel: WorkoutPlayerViewModel = viewModel(
                        factory = WorkoutPlayerViewModel.Factory(repository)
                    )
                    LaunchedEffect(programId, lowImpact) {
                        playerViewModel.startSession(programId, lowImpact)
                    }
                    val playerState by playerViewModel.uiState.collectAsStateWithLifecycle()

                    WorkoutPlayerScreen(
                        uiState = playerState,
                        onTogglePlayPause = playerViewModel::togglePlayPause,
                        onPreviousStep = playerViewModel::previousStep,
                        onSkipNext = playerViewModel::skipToNextStep,
                        onToggleLowImpact = playerViewModel::toggleLowImpactMode,
                        onCompleteEarly = playerViewModel::completeEarly,
                        onSelectMood = playerViewModel::selectMood,
                        onSaveAndExit = {
                            playerViewModel.saveWorkoutLog {
                                navController.navigate(NavRoutes.STATS) {
                                    popUpTo(NavRoutes.HOME) { saveState = true }
                                    launchSingleTop = true
                                }
                            }
                        },
                        onExitWithoutSaving = {
                            navController.popBackStack()
                        }
                    )
                }
            }

            if (showBottomBar) {
                FloatingGlassBottomBar(
                    items = bottomItems,
                    currentRoute = currentRoute,
                    onNavigate = { targetRoute ->
                        if (targetRoute != currentRoute) {
                            navController.navigate(targetRoute) {
                                popUpTo(NavRoutes.HOME) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }
        }
    }
}
