package com.example.zd5_1_trembach.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.zd5_1_trembach.ui.screens.DetailScreen
import com.example.zd5_1_trembach.ui.screens.ListScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    isDark: Boolean,
    onThemeChange: () -> Unit
) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ListScreen(
                navController = navController,
                isDark = isDark,
                onThemeChange = onThemeChange
            )
        }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0
            DetailScreen(id = id, navController = navController)
        }
    }
}

