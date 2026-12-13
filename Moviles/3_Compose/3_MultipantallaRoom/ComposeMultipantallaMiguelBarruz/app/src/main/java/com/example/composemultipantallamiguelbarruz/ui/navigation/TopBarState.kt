package com.example.composemultipantallamiguelbarruz.ui.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable

data class TopBarState(
    val arrangement: Arrangement.Horizontal = Arrangement.Start,
    val actions : @Composable RowScope.() -> Unit = {},
    val showNavigationIcon : Boolean = true
)

data class ScaffoldState(
    val topBarState: TopBarState = TopBarState(),
    val fabVisible : Boolean = false,
)
