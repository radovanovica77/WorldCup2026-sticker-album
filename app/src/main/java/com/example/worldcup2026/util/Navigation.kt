// util/Navigation.kt
package com.example.worldcup2026.util

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.worldcup2026.presentation.home.HomeScreen
import com.example.worldcup2026.presentation.login.LoginScreen
import com.example.worldcup2026.presentation.onboarding.OnboardingScreen
import com.example.worldcup2026.presentation.search.SearchScreen
import com.example.worldcup2026.presentation.sections.SectionScreen
import com.example.worldcup2026.presentation.settings.RequestStickersScreen
import com.example.worldcup2026.presentation.settings.SettingsScreen
import com.example.worldcup2026.presentation.stats.DuplicatesScreen
import com.example.worldcup2026.presentation.stats.StatsScreen
import com.example.worldcup2026.presentation.team.TeamScreen

sealed class Screen(val route: String) {
    object Home            : Screen("home")
    object Search          : Screen("search")
    object Stats           : Screen("stats")
    object Settings        : Screen("settings")
    object Duplicates      : Screen("duplicates")
    object Login           : Screen("login")
    object Onboarding      : Screen("onboarding")
    object RequestStickers : Screen("request_stickers")

    object Team : Screen("team/{teamId}") {
        fun createRoute(teamId: Long) = "team/$teamId"
    }

    object Section : Screen("section/{sectionId}") {
        fun createRoute(sectionId: Long) = "section/$sectionId"
    }
}

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { needsOnboarding ->
                    if (needsOnboarding) {
                        navController.navigate(Screen.Onboarding.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    } else {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onFinish = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onSectionClick = { sectionId ->
                    navController.navigate(Screen.Section.createRoute(sectionId))
                }
            )
        }

        composable(
            route = Screen.Section.route,
            arguments = listOf(navArgument("sectionId") { type = NavType.LongType })
        ) {
            SectionScreen(
                onTeamClick = { teamId ->
                    navController.navigate(Screen.Team.createRoute(teamId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Team.route,
            arguments = listOf(navArgument("teamId") { type = NavType.LongType })
        ) {
            TeamScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Search.route) {
            SearchScreen()
        }

        composable(Screen.Stats.route) {
            StatsScreen(
                onNavigateToDuplicates = {
                    navController.navigate(Screen.Duplicates.route)
                }
            )
        }

        composable(Screen.Duplicates.route) {
            DuplicatesScreen(onBack = { navController.popBackStack() })
        }

        composable(Screen.Settings.route) {
            SettingsScreen(
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onNavigateToRequestStickers = {
                    navController.navigate(Screen.RequestStickers.route)
                }
            )
        }

        composable(Screen.RequestStickers.route) {
            RequestStickersScreen(
                onBack = { navController.popBackStack() },
                onShare = { text ->
                    val intent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, text)
                    }
                    context.startActivity(
                        Intent.createChooser(intent, "Zatraži sličice")
                    )
                }
            )
        }
    }
}