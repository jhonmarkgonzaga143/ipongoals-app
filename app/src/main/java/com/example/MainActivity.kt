package com.example

import android.Manifest
import android.content.Intent
import android.graphics.Color as AndroidColor
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.notifications.GoalNotificationHelper
import com.example.ui.components.BottomNavDestination
import com.example.ui.components.IponBottomNavBar
import com.example.ui.i18n.LocalStrings
import com.example.ui.i18n.stringsFor
import com.example.ui.screens.AchievementsScreen
import com.example.ui.screens.AnalyticsScreen
import com.example.ui.screens.ChallengeDetailScreen
import com.example.ui.screens.ChallengesScreen
import com.example.ui.screens.DailySavingsScreen
import com.example.ui.screens.GoalsScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.MoreHubScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ProfileSettingsScreen
import com.example.ui.screens.QuestionnaireScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.CardNavyLight
import com.example.ui.theme.GoldGlow
import com.example.ui.theme.IponGoalsTheme
import com.example.ui.theme.TextWhite
import com.example.ui.viewmodel.IponViewModel
import kotlinx.coroutines.flow.MutableStateFlow

object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val QUESTIONNAIRE = "questionnaire"
    const val HOME = "home"
    const val CHALLENGES = "challenges"
    const val CHALLENGE_DETAIL = "challenge_detail/{challengeId}"
    const val DAILY_SAVE = "daily_save"
    const val GOALS = "goals"
    const val MORE = "more"
    const val ANALYTICS = "analytics"
    const val ACHIEVEMENTS = "achievements"
    const val PROFILE = "profile"

    fun challengeDetail(id: Long): String = "challenge_detail/$id"
}

class MainActivity : ComponentActivity() {
    private val pendingNotificationRoute = MutableStateFlow<String?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        handleNotificationIntent(intent)
        setContent {
            val deepLinkRoute by pendingNotificationRoute.collectAsStateWithLifecycle()
            IponGoalsApp(
                pendingNotificationRoute = deepLinkRoute,
                onConsumeNotificationRoute = { pendingNotificationRoute.value = null }
            )
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleNotificationIntent(intent)
    }

    private fun handleNotificationIntent(intent: Intent?) {
        val route = intent?.getStringExtra(GoalNotificationHelper.EXTRA_NAVIGATE_ROUTE)
        if (!route.isNullOrBlank()) {
            pendingNotificationRoute.value = route
            intent.removeExtra(GoalNotificationHelper.EXTRA_NAVIGATE_ROUTE)
        }
    }
}

@Composable
fun IponGoalsApp(
    pendingNotificationRoute: String? = null,
    onConsumeNotificationRoute: () -> Unit = {},
    viewModel: IponViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Routes.SPLASH
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    var requestedNotifOnce by remember { mutableStateOf(false) }
    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { /* Gracefully continue regardless of granted or denied */ }

    LaunchedEffect(Unit) {
        viewModel.toastMessage.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    // Request POST_NOTIFICATIONS once on Android 13+ after user reaches Home Dashboard
    LaunchedEffect(currentRoute, uiState.profile.notificationsEnabled) {
        if (currentRoute == Routes.HOME &&
            !requestedNotifOnce &&
            uiState.profile.notificationsEnabled &&
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !GoalNotificationHelper.hasNotificationPermission(context)
        ) {
            requestedNotifOnce = true
            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    // Navigate when user taps a native goal completion notification
    LaunchedEffect(pendingNotificationRoute, uiState.isReady) {
        val target = pendingNotificationRoute
        if (target != null && uiState.isReady && currentRoute != Routes.SPLASH) {
            navController.navigate(target) {
                launchSingleTop = true
            }
            onConsumeNotificationRoute()
        }
    }

    val showBottomBar = currentRoute in setOf(
        Routes.HOME,
        Routes.CHALLENGES,
        Routes.GOALS,
        Routes.MORE,
        Routes.ANALYTICS,
        Routes.ACHIEVEMENTS,
        Routes.PROFILE
    ) || currentRoute.startsWith("challenge_detail")

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(Routes.HOME) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val strings = stringsFor(uiState.profile.language)

    CompositionLocalProvider(LocalStrings provides strings) {
        IponGoalsTheme(themePreset = uiState.profile.themePreset) {
            Box(modifier = Modifier.fillMaxSize()) {
                NavHost(
                    navController = navController,
                    startDestination = Routes.SPLASH
                ) {
                composable(Routes.SPLASH) {
                    SplashScreen(
                        isReady = uiState.isReady,
                        onboardingCompleted = uiState.profile.onboardingCompleted,
                        questionnaireCompleted = uiState.profile.questionnaireCompleted,
                        onNavigateNext = { target ->
                            val destination = if (pendingNotificationRoute != null && uiState.profile.questionnaireCompleted) {
                                onConsumeNotificationRoute()
                                pendingNotificationRoute
                            } else {
                                target
                            }
                            navController.navigate(destination) {
                                popUpTo(Routes.SPLASH) { inclusive = true }
                            }
                        }
                    )
                }

                composable(Routes.ONBOARDING) {
                    OnboardingScreen(
                        onFinished = {
                            viewModel.completeOnboardingPages()
                            navController.navigate(Routes.QUESTIONNAIRE) {
                                popUpTo(Routes.ONBOARDING) { inclusive = true }
                            }
                        }
                    )
                }

                composable(Routes.QUESTIONNAIRE) {
                    QuestionnaireScreen(
                        answers = uiState.questionnaireAnswers,
                        generatedPlan = uiState.generatedPlan,
                        onUpdateAnswers = viewModel::updateQuestionnaireAnswers,
                        onGeneratePlan = viewModel::generatePlanPreview,
                        onConfirmPlan = {
                            viewModel.confirmPersonalizedPlan {
                                navController.navigate(Routes.HOME) {
                                    popUpTo(Routes.QUESTIONNAIRE) { inclusive = true }
                                }
                            }
                        },
                        onSkip = {
                            viewModel.skipQuestionnaire {
                                navController.navigate(Routes.HOME) {
                                    popUpTo(Routes.QUESTIONNAIRE) { inclusive = true }
                                }
                            }
                        }
                    )
                }

                composable(Routes.HOME) {
                    HomeDashboardScreen(
                        uiState = uiState,
                        onOpenDailySave = { navController.navigate(Routes.DAILY_SAVE) },
                        onOpenChallenge = { id -> navController.navigate(Routes.challengeDetail(id)) },
                        onClaimChallengeReward = viewModel::claimChallengeReward,
                        onOpenChallengesList = { navigateTopLevel(Routes.CHALLENGES) },
                        onOpenGoals = { navigateTopLevel(Routes.GOALS) },
                        onOpenAnalytics = { navController.navigate(Routes.ANALYTICS) },
                        onOpenAchievements = { navController.navigate(Routes.ACHIEVEMENTS) },
                        onOpenProfile = { navController.navigate(Routes.PROFILE) },
                        onUpdateUsername = viewModel::updateUsername,
                        onMarkNotificationsRead = viewModel::markAllNotificationsRead,
                        onDismissGoalBanner = viewModel::dismissGoalBanner
                    )
                }

                composable(Routes.CHALLENGES) {
                    ChallengesScreen(
                        challenges = uiState.challenges,
                        onOpenChallenge = { id -> navController.navigate(Routes.challengeDetail(id)) },
                        onStartChallenge = viewModel::startOrResumeChallenge,
                        onCreateCustomChallenge = viewModel::createCustomChallenge
                    )
                }

                composable(
                    route = Routes.CHALLENGE_DETAIL,
                    arguments = listOf(navArgument("challengeId") { type = NavType.LongType })
                ) { entry ->
                    val challengeId = entry.arguments?.getLong("challengeId") ?: 0L
                    val challenge = uiState.challenges.firstOrNull { it.id == challengeId }
                    ChallengeDetailScreen(
                        challenge = challenge,
                        onBack = { navController.popBackStack() },
                        onStartOrResume = viewModel::startOrResumeChallenge,
                        onPause = viewModel::pauseChallenge,
                        onCompleteDay = viewModel::toggleChallengeDay,
                        onClaimReward = viewModel::claimChallengeReward
                    )
                }

                composable(Routes.DAILY_SAVE) {
                    DailySavingsScreen(
                        activeChallenge = uiState.activeChallenge,
                        goals = uiState.goals,
                        currentStreak = uiState.profile.currentStreak,
                        lastCelebration = uiState.lastCelebration,
                        onConfirmSavings = viewModel::recordDailySaving,
                        onClearCelebration = viewModel::clearCelebration,
                        onBackToHome = {
                            if (!navController.popBackStack(Routes.HOME, inclusive = false)) {
                                navController.navigate(Routes.HOME) {
                                    popUpTo(navController.graph.findStartDestination().id)
                                }
                            }
                        }
                    )
                }

                composable(Routes.GOALS) {
                    GoalsScreen(
                        goals = uiState.goals,
                        onSaveGoal = viewModel::saveGoal,
                        onMarkCompleted = viewModel::markGoalCompleted,
                        onDeleteGoal = viewModel::deleteGoal,
                        onAddSavingsToGoal = { navController.navigate(Routes.DAILY_SAVE) }
                    )
                }

                composable(Routes.MORE) {
                    MoreHubScreen(
                        profile = uiState.profile,
                        analytics = uiState.analytics,
                        achievements = uiState.achievements,
                        onOpenAnalytics = { navController.navigate(Routes.ANALYTICS) },
                        onOpenAchievements = { navController.navigate(Routes.ACHIEVEMENTS) },
                        onOpenProfileSettings = { navController.navigate(Routes.PROFILE) }
                    )
                }

                composable(Routes.ANALYTICS) {
                    AnalyticsScreen(
                        analytics = uiState.analytics,
                        overallGoalProgress = uiState.overallSavingsProgress,
                        overallGoalPercentage = uiState.overallSavingsPercentage,
                        transactions = uiState.transactions,
                        onDeleteTransaction = viewModel::deleteTransaction,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Routes.ACHIEVEMENTS) {
                    AchievementsScreen(
                        profile = uiState.profile,
                        achievements = uiState.achievements,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Routes.PROFILE) {
                    ProfileSettingsScreen(
                        profile = uiState.profile,
                        analytics = uiState.analytics,
                        unlockedAchievementsCount = uiState.achievements.count { it.isUnlocked },
                        onUpdateUsername = viewModel::updateUsername,
                        onUpdateAvatar = viewModel::updateAvatar,
                        onUpdateTheme = viewModel::updateTheme,
                        onUpdateLanguage = viewModel::updateLanguage,
                        onUpdateSettings = viewModel::updateSettings,
                        onResetAppData = {
                            viewModel.resetAllData {
                                navController.navigate(Routes.ONBOARDING) {
                                    popUpTo(0) { inclusive = true }
                                }
                            }
                        },
                        onBack = { navController.popBackStack() }
                    )
                }
            }

            AnimatedVisibility(
                visible = showBottomBar,
                enter = fadeIn() + slideInVertically { it },
                exit = fadeOut() + slideOutVertically { it },
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                IponBottomNavBar(
                    currentRoute = currentRoute,
                    onNavigate = { dest ->
                        when (dest) {
                            BottomNavDestination.SAVE -> navController.navigate(Routes.DAILY_SAVE)
                            BottomNavDestination.HOME -> navigateTopLevel(Routes.HOME)
                            BottomNavDestination.CHALLENGES -> navigateTopLevel(Routes.CHALLENGES)
                            BottomNavDestination.GOALS -> navigateTopLevel(Routes.GOALS)
                            BottomNavDestination.MORE -> navigateTopLevel(Routes.MORE)
                        }
                    }
                )
            }

            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = if (showBottomBar) 82.dp else 16.dp, start = 16.dp, end = 16.dp)
            ) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = CardNavyLight,
                    contentColor = TextWhite,
                    actionColor = GoldGlow
                )
            }
        }
        }
    }
}
