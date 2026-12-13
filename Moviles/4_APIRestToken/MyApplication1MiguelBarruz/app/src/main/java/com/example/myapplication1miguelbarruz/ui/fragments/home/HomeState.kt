package com.example.myapplication1miguelbarruz.ui.fragments.home

import com.example.myapplication1miguelbarruz.domain.model.Album
import com.example.myapplication1miguelbarruz.domain.model.User
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent

data class HomeState(
    val user: User? = null,
    val goDetail: Boolean = false,
    val albumList: List<Album> = emptyList(),
    val event : UiEvent? = null
)