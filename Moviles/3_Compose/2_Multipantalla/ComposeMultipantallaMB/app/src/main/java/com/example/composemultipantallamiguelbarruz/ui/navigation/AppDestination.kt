package com.example.composemultipantallamiguelbarruz.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.ui.graphics.vector.ImageVector

val appDestinationList = listOf(Users)
interface AppDestination{
    val route: Any
    val title: String
}

interface AppMainBottomDestination : AppDestination {
    val onBottomBar: Boolean
    val icon: ImageVector
}

object Users : AppMainBottomDestination {
    override val route = UsersDestination
    override val title = "Users"
    override val onBottomBar = true
    override val icon = Icons.Filled.Face
}