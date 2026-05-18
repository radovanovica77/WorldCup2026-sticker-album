package com.example.worldcup2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.worldcup2026.ui.theme.*
import com.example.worldcup2026.util.AppNavGraph
import com.example.worldcup2026.util.Screen
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.ui.unit.dp

data class BottomNavItem(val label: String, val icon: ImageVector, val route: String)

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val bottomNavItems = listOf(
        BottomNavItem("Album",       Icons.Default.Home,     Screen.Home.route),
        BottomNavItem("Pretraga",    Icons.Default.Search,   Screen.Search.route),
        BottomNavItem("Statistika",  Icons.Default.Star,     Screen.Stats.route),
        BottomNavItem("Opcije", Icons.Default.Settings, Screen.Settings.route),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WorldCup2026Theme {
                val navController = rememberNavController()
                val backStack by navController.currentBackStackEntryAsState()
                val currentRoute = backStack?.destination?.route
                val showBottomBar = currentRoute in bottomNavItems.map { it.route }

                Scaffold(
                    containerColor = Color.Transparent,  // ← Scaffold proziran
                    bottomBar = {
                        if (showBottomBar) {
                            NavigationBar(
                                containerColor = Color(0xE6050914), // ← 90% nav
                                tonalElevation = 0.dp
                            ) {
                                bottomNavItems.forEach { item ->
                                    NavigationBarItem(
                                        selected = currentRoute == item.route,
                                        onClick = {
                                            navController.navigate(item.route) {
                                                popUpTo(Screen.Home.route) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        },
                                        icon = { Icon(item.icon, contentDescription = item.label) },
                                        label = { Text(item.label) },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = GoldPrimary,
                                            selectedTextColor = GoldPrimary,
                                            indicatorColor = Color(0x33D4A843), // zlato 20%
                                            unselectedIconColor = White60,
                                            unselectedTextColor = White60
                                        )
                                    )
                                }
                            }
                        }
                    }
                ) { padding ->
                    AppNavGraph(
                        navController = navController,
                        modifier = Modifier.padding(padding)
                    )
                }
            }
        }
    }
}