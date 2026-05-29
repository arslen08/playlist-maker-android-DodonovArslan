package com.practicum.playlistmaker.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.ui.favorites.FavoritesScreen
import com.practicum.playlistmaker.ui.playlists.NewPlaylistScreen
import com.practicum.playlistmaker.ui.playlists.PlaylistScreen
import com.practicum.playlistmaker.ui.playlists.PlaylistsScreen
import com.practicum.playlistmaker.ui.search.SearchScreen
import com.practicum.playlistmaker.ui.settings.SettingsScreen
import com.practicum.playlistmaker.ui.track.TrackDetailsScreen

@Composable
fun PlaylistHost(
    darkTheme: Boolean,
    onToggleTheme: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.route,
        modifier = modifier
    ) {
        composable(Screen.MAIN.route) {
            MainScreen(
                onNavigateToSearch = { navController.navigate(Screen.SEARCH.route) },
                onNavigateToPlaylists = { navController.navigate(Screen.PLAYLISTS.route) },
                onNavigateToFavorites = { navController.navigate(Screen.FAVORITES.route) },
                onNavigateToSettings = { navController.navigate(Screen.SETTINGS.route) }
            )
        }

        composable(Screen.SEARCH.route) {
            SearchScreen(
                onBackClick = { navController.popBackStack() },
                onTrackClick = { trackId ->
                    navController.navigate("track_details/$trackId")
                }
            )
        }

        composable(Screen.PLAYLISTS.route) {
            PlaylistsScreen(
                onAddNewPlaylist = { navController.navigate(Screen.NEW_PLAYLIST.route) },
                onPlaylistClick = { playlistId ->
                    navController.navigate("playlist_screen/$playlistId")
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.FAVORITES.route) {
            FavoritesScreen(
                onBackClick = { navController.popBackStack() },
                onTrackClick = { track ->
                    navController.navigate("track_details/${track.id}")
                }
            )
        }

        composable(Screen.NEW_PLAYLIST.route) {
            NewPlaylistScreen(
                onSaved = { navController.popBackStack() },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.SETTINGS.route) {
            SettingsScreen(
                darkThemeEnabled = darkTheme,
                onToggleTheme = onToggleTheme,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.TRACK_DETAILS.route,
            arguments = listOf(navArgument("trackId") { type = NavType.LongType })
        ) { backStackEntry ->
            val trackId = backStackEntry.arguments?.getLong("trackId") ?: 0L
            TrackDetailsScreen(
                trackId = trackId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.PLAYLIST_SCREEN.route,
            arguments = listOf(navArgument("playlistId") { type = NavType.LongType })
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId") ?: 0L
            PlaylistScreen(
                playlistId = playlistId,
                onTrackClick = { trackId -> navController.navigate("track_details/$trackId") },
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun MainScreen(
    onNavigateToSearch: () -> Unit = {},
    onNavigateToPlaylists: () -> Unit = {},
    onNavigateToFavorites: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "Playlist maker",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 22.sp,
                modifier = Modifier.padding(start = 16.dp)
            )
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MainButton(
                text = "Поиск",
                iconRes = R.drawable.ic_search,
                onClick = onNavigateToSearch
            )
            MainButton(
                text = "Плейлисты",
                iconRes = R.drawable.ic_playlist,
                onClick = onNavigateToPlaylists
            )
            MainButton(
                text = "Избранное",
                iconRes = R.drawable.ic_favorite,
                onClick = onNavigateToFavorites
            )
            MainButton(
                text = "Настройки",
                iconRes = R.drawable.ic_settings,
                onClick = onNavigateToSettings
            )
        }
    }
}

@Composable
fun MainButton(text: String, iconRes: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = ImageVector.vectorResource(id = iconRes),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = text,
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 16.sp,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        Icon(
            imageVector = ImageVector.vectorResource(id = R.drawable.ic_arrow_forward),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground
        )
    }
}