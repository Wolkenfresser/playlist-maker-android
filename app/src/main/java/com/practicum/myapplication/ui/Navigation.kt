package com.practicum.myapplication.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.practicum.myapplication.ui.favorites.FavoritesScreen
import com.practicum.myapplication.ui.favorites.FavoritesViewModel
import com.practicum.myapplication.ui.playlists.CreatePlaylistScreen
import com.practicum.myapplication.ui.playlists.CreatePlaylistViewModel
import com.practicum.myapplication.ui.playlists.PlaylistDetailsScreen
import com.practicum.myapplication.ui.playlists.PlaylistDetailsViewModel
import com.practicum.myapplication.ui.playlists.PlaylistsScreen
import com.practicum.myapplication.ui.playlists.PlaylistsViewModel
import com.practicum.myapplication.ui.search.SearchScreen
import com.practicum.myapplication.ui.search.SearchViewModel
import com.practicum.myapplication.ui.settings.SettingsScreen
import com.practicum.myapplication.ui.trackdetails.TrackDetailsScreen
import com.practicum.myapplication.ui.trackdetails.TrackDetailsViewModel

enum class PlaylistScreen(val route: String) {
    Main("main"),
    Search("search"),
    Settings("settings"),
    Playlists("playlists"),
    CreatePlaylist("create_playlist"),
    PlaylistDetails("playlist_details"),
    TrackDetails("track_details"),
    Favorites("favorites")
}

@Composable
fun PlaylistHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = PlaylistScreen.Main.route
    ) {
        composable(PlaylistScreen.Main.route) {
            MainScreen(
                onNavigateToSearch = { navController.navigate(PlaylistScreen.Search.route) },
                onNavigateToPlaylists = { navController.navigate(PlaylistScreen.Playlists.route) },
                onNavigateToFavorites = { navController.navigate(PlaylistScreen.Favorites.route) },
                onNavigateToSettings = { navController.navigate(PlaylistScreen.Settings.route) }
            )
        }

        composable(PlaylistScreen.Search.route) {
            val searchViewModel: SearchViewModel = viewModel(
                factory = SearchViewModel.getViewModelFactory()
            )
            SearchScreen(
                modifier = Modifier.fillMaxSize(),
                viewModel = searchViewModel,
                onNavigateBack = { navController.popBackStack() },
                onOpenTrack = { trackId ->
                    navController.navigate("${PlaylistScreen.TrackDetails.route}/$trackId")
                }
            )
        }

        composable(PlaylistScreen.Settings.route) {
            SettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(PlaylistScreen.Playlists.route) {
            val vm: PlaylistsViewModel = viewModel(
                factory = PlaylistsViewModel.getViewModelFactory()
            )
            PlaylistsScreen(
                viewModel = vm,
                onNavigateBack = { navController.popBackStack() },
                onCreatePlaylist = { navController.navigate(PlaylistScreen.CreatePlaylist.route) },
                onOpenPlaylist = { id ->
                    navController.navigate("${PlaylistScreen.PlaylistDetails.route}/$id")
                }
            )
        }

        composable(PlaylistScreen.CreatePlaylist.route) {
            val vm: CreatePlaylistViewModel = viewModel(
                factory = CreatePlaylistViewModel.getViewModelFactory()
            )
            CreatePlaylistScreen(
                viewModel = vm,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "${PlaylistScreen.PlaylistDetails.route}/{playlistId}",
            arguments = listOf(navArgument("playlistId") { type = NavType.LongType })
        ) { backStackEntry ->
            val playlistId = backStackEntry.arguments?.getLong("playlistId") ?: 0L
            val vm: PlaylistDetailsViewModel = viewModel(
                factory = PlaylistDetailsViewModel.getViewModelFactory(playlistId)
            )
            PlaylistDetailsScreen(
                viewModel = vm,
                onNavigateBack = { navController.popBackStack() },
                onOpenTrack = { trackId ->
                    navController.navigate("${PlaylistScreen.TrackDetails.route}/$trackId")
                }
            )
        }

        composable(
            route = "${PlaylistScreen.TrackDetails.route}/{trackId}",
            arguments = listOf(navArgument("trackId") { type = NavType.LongType })
        ) { backStackEntry ->
            val trackId = backStackEntry.arguments?.getLong("trackId") ?: 0L
            val vm: TrackDetailsViewModel = viewModel(
                factory = TrackDetailsViewModel.getViewModelFactory(trackId)
            )
            TrackDetailsScreen(
                viewModel = vm,
                onNavigateBack = { navController.popBackStack() },
                onCreatePlaylist = { navController.navigate(PlaylistScreen.CreatePlaylist.route) }
            )
        }

        composable(PlaylistScreen.Favorites.route) {
            val vm: FavoritesViewModel = viewModel(
                factory = FavoritesViewModel.getViewModelFactory()
            )
            FavoritesScreen(
                viewModel = vm,
                onNavigateBack = { navController.popBackStack() },
                onOpenTrack = { trackId ->
                    navController.navigate("${PlaylistScreen.TrackDetails.route}/$trackId")
                }
            )
        }
    }
}
