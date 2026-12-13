package com.example.composemultipantallamiguelbarruz.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.composemultipantallamiguelbarruz.ui.albumBottomScreen.AlbumBottomScreen
import com.example.composemultipantallamiguelbarruz.ui.albumDetalleScreen.AlbumDetalleScreen
import com.example.composemultipantallamiguelbarruz.ui.albumScreen.AlbumScreen
import com.example.composemultipantallamiguelbarruz.ui.artistScreen.ArtistScreen
import com.example.composemultipantallamiguelbarruz.ui.common.BottomBar
import com.example.composemultipantallamiguelbarruz.ui.common.TopBar
import com.example.composemultipantallamiguelbarruz.ui.loginScreen.LoginScreen

@Composable
fun Navigation(){
    val navController = rememberNavController()

    val state by navController.currentBackStackEntryAsState()
    val currentDestination = remember(state) {
        appDestinationList.find { destination ->
            state?.destination?.route == destination.route::class.qualifiedName
        }
    }
    val topBar: @Composable () -> Unit = {
        currentDestination?.let { destination ->
            TopBar(
                navController = navController,
                screen = destination
            )
        }
    }
    val bottomBar: @Composable () -> Unit = {
        BottomBar(
            navController = navController,
            screens = appDestinationList,
        )
    }

    var isTopBarVisible by rememberSaveable { mutableStateOf(false) }
    var isBottomBarVisible by rememberSaveable{ mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (isTopBarVisible){
                topBar.invoke()
            }
        },
        bottomBar = {
            if (isBottomBarVisible){
                bottomBar.invoke()
            }
        },

    ) { innerPadding ->
        NavHost(
            navController =  navController,
            startDestination = LoginDestination,
            modifier = Modifier.padding(innerPadding)
        ){
            composable<LoginDestination>(
            ){
                isTopBarVisible = false
                isBottomBarVisible = false

                LoginScreen(
                    navigateToArtists = {
                        navController.navigate(ArtistsDestination){
                            popUpTo(LoginDestination){
                                inclusive = true
                            }
                        }
                    }
                )
            }
            composable<ArtistsDestination>(
            ){
                isTopBarVisible = true
                isBottomBarVisible = true
                ArtistScreen(
                    navigateToAlbums = { artistId ->
                        navController.navigate(AlbumsDestination(artistId))
                    }
                )
            }
            composable<AlbumsDestination>(
            ){ navBackStackEntry ->
                val idDetalle = navBackStackEntry.toRoute() as AlbumsDestination
                isTopBarVisible = true
                isBottomBarVisible = true
                AlbumScreen(
                    artistId = idDetalle.id,
                    navigateToAlbum = { albumId ->
                        navController.navigate(AlbumDestination(albumId))
                    },
                )
            }

            composable<AlbumDestination>(
            ){ navBackStackEntry ->
                val idAlbumDetalle = navBackStackEntry.toRoute() as AlbumDestination
                isTopBarVisible = true
                isBottomBarVisible = true
                AlbumDetalleScreen(
                    albumId = idAlbumDetalle.id
                )
            }

            composable<AlbumsDestinationBottom> {
                isTopBarVisible = true
                isBottomBarVisible = true
                AlbumBottomScreen(
                    navigateToAlbum = { albumId ->
                        navController.navigate(AlbumDestination(albumId))
                    }
                )
            }
        }
    }
}