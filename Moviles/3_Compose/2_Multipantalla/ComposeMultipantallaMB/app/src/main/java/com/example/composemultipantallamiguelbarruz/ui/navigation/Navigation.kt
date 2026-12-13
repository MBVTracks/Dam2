package com.example.composemultipantallamiguelbarruz.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.composemultipantallamiguelbarruz.ui.common.BottomBar
import com.example.composemultipantallamiguelbarruz.ui.loginScreen.LoginScreen
import com.example.composemultipantallamiguelbarruz.ui.postScreen.PostScreen
import com.example.composemultipantallamiguelbarruz.ui.usersScreen.UsersScreen

@Composable
fun Navigation(){
    val navController = rememberNavController()
    val bottomBar: @Composable () -> Unit = {
        BottomBar(
            navController = navController,
            screens = appDestinationList,
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = bottomBar
    ) { innerPadding ->
        NavHost(
            navController =  navController,
            startDestination = LoginDestination,
            modifier = Modifier.padding(innerPadding)
        ){
            composable<LoginDestination>(
            ){
                LoginScreen(
                    navigateToUsers = {
                        navController.navigate(UsersDestination)
                    }
                )
            }
            composable<UsersDestination> (
            ){
                UsersScreen(
                    navigateToPost = { userId ->
                        navController.navigate(PostsDestination(userId.toString()))
                    }
                )
            }
            composable<PostsDestination>(
            ){ navBackStackEntry ->
                val idDetalle = navBackStackEntry.toRoute() as PostsDestination
                PostScreen(
                    userId = idDetalle.id,
                )
            }
        }
    }
}