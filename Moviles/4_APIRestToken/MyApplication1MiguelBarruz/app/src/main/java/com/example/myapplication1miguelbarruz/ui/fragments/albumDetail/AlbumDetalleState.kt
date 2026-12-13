package com.example.myapplication1miguelbarruz.ui.fragments.albumDetail

import com.example.myapplication1miguelbarruz.ui.commons.UiEvent

data class AlbumDetalleState(
    val isDeleted : Boolean = false,
    val event : UiEvent? = null
)