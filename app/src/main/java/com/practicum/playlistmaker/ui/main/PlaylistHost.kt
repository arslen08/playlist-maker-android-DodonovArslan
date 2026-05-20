package com.practicum.playlistmaker.ui.main

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.practicum.playlistmaker.ui.search.SearchScreen
import com.practicum.playlistmaker.ui.settings.SettingsScreen

@Composable
fun PlaylistHost(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    var darkThemeEnabled by remember { mutableStateOf(false) }

    NavHost(
        navController = navController as NavHostController,
        startDestination = Screen.MAIN.route,
        modifier = modifier
    ) {
        composable(Screen.MAIN.route) {
            MainScreen(
                onNavigateToSearch = { navigateToSearch(navController) },
                onNavigateToSettings = { navigateToSettings(navController) }
            )
        }

        composable(Screen.SEARCH.route) {
            SearchScreen(
                onBackClick = { navigateBack(navController) }
            )
        }

        composable(Screen.SETTINGS.route) {
            SettingsScreen(
                darkThemeEnabled = darkThemeEnabled,
                onToggleTheme = { darkThemeEnabled = it },
                onBackClick = { navigateBack(navController) }
            )
        }
    }
}

private fun navigateToSearch(navController: NavController) {
    navController.navigate(Screen.SEARCH.route)
}

private fun navigateToSettings(navController: NavController) {
    navController.navigate(Screen.SETTINGS.route)
}

private fun navigateBack(navController: NavController) {
    navController.popBackStack()
}