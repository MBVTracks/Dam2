package com.example.composemultipantallamiguelbarruz.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.ui.graphics.vector.ImageVector

val appDestinationList = listOf(Artists, Albums)
interface AppDestination{
    val route: Any
    val title: String
    val backIcon: Boolean
    val scaffoldState: ScaffoldState
        get() = ScaffoldState()
}

interface AppMainBottomDestination : AppDestination {
    val onBottomBar: Boolean
    val icon: ImageVector
}

object Artists : AppMainBottomDestination {
    override val route = ArtistsDestination
    override val title = "Artists"
    override val backIcon = false
    override val onBottomBar = true
    override val icon = Icons.Filled.Face
    override val scaffoldState = ScaffoldState(
        topBarState =TopBarState(showNavigationIcon = false, arrangement = Arrangement.Start),
        fabVisible = true
    )
}

object Albums: AppMainBottomDestination{
    override val route = AlbumsDestinationBottom
    override val title = "Albums"
    override val backIcon = false
    override val onBottomBar = true
    override val icon = Icons.Filled.Edit
}