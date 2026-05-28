package com.practicum.playlistmaker.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.practicum.playlistmaker.ui.favorites.FavoritesScreen
import com.practicum.playlistmaker.ui.playlists.NewPlaylistScreen
import com.practicum.playlistmaker.ui.playlists.PlaylistScreen
import com.practicum.playlistmaker.ui.playlists.PlaylistsScreen
import com.practicum.playlistmaker.ui.search.SearchScreen
import com.practicum.playlistmaker.ui.settings.SettingsScreen
import com.practicum.playlistmaker.ui.track.TrackDetailsScreen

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
                onNavigateToPlaylists = { navigateToPlaylists(navController) },
                onNavigateToFavorites = { navigateToFavorites(navController) }
            )
        }

        composable(Screen.SEARCH.route) {
            SearchScreen(
                onBackClick = { navigateBack(navController) },
                onTrackClick = { trackId -> navigateToTrackDetails(navController, trackId) }
            )
        }

        composable(Screen.SETTINGS.route) {
            SettingsScreen(
                darkThemeEnabled = darkThemeEnabled,
                onToggleTheme = { darkThemeEnabled = it },
                onBackClick = { navigateBack(navController) }
            )
        }

        composable(Screen.PLAYLISTS.route) {
            PlaylistsScreen(
                onAddNewPlaylist = { navigateToNewPlaylist(navController) },
                onPlaylistClick = { playlistId -> navigateToPlaylistScreen(navController, playlistId) },
                onBackClick = { navigateBack(navController) }
            )
        }

        composable(Screen.NEW_PLAYLIST.route) {
            NewPlaylistScreen(
                onSaved = { navigateBack(navController) },
                onBackClick = { navigateBack(navController) }
            )
        }

        composable(Screen.FAVORITES.route) {
            FavoritesScreen(
                onBackClick = { navigateBack(navController) },
                onTrackClick = { track -> navigateToTrackDetails(navController, track.id) }
            )
        }

        composable(
            route = Screen.TRACK_DETAILS.route,
            arguments = listOf(navArgument("trackId") { type = NavType.LongType })
        ) { backStackEntry ->
            val trackId = backStackEntry.arguments?.getLong("trackId") ?: 0L
            TrackDetailsScreen(
                trackId = trackId,
                onBackClick = { navigateBack(navController) }
            )
        }

        composable(
            route = Screen.PLAYLIST_SCREEN.route,
            arguments = listOf(navArgument("playlistId") { type = NavType.LongType })
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId") ?: 0L
            PlaylistScreen(
                playlistId = playlistId,
                onTrackClick = { trackId -> navigateToTrackDetails(navController, trackId) },
                onBackClick = { navigateBack(navController) }
            )
        }
    }
}

private fun navigateToSearch(navController: NavController) {
    navController.navigate(Screen.SEARCH.route)
}

private fun navigateToPlaylists(navController: NavController) {
    navController.navigate(Screen.PLAYLISTS.route)
}

private fun navigateToFavorites(navController: NavController) {
    navController.navigate(Screen.FAVORITES.route)
}

private fun navigateToNewPlaylist(navController: NavController) {
    navController.navigate(Screen.NEW_PLAYLIST.route)
}

private fun navigateToTrackDetails(navController: NavController, trackId: Long) {
    navController.navigate("track_details/$trackId")
}

private fun navigateToPlaylistScreen(navController: NavController, playlistId: Long) {
    navController.navigate("playlist_screen/$playlistId")
}

private fun navigateBack(navController: NavController) {
    navController.popBackStack()
}