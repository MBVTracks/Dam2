package com.example.myapplication.ui.fragments.home

import com.example.myapplication.domain.model.Album
import com.example.myapplication.ui.commons.UiEvent

data class HomeState(
    val goDetail: Boolean = false,
    val albumList: List<Album> = emptyList(),
    val isLoading: Boolean = false,
    val event : UiEvent? = null
)