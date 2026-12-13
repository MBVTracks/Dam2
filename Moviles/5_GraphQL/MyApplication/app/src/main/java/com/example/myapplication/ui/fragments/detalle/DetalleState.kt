package com.example.myapplication.ui.fragments.detalle

import com.example.myapplication.domain.model.Album
import com.example.myapplication.domain.model.Track
import com.example.myapplication.ui.commons.UiEvent

data class DetalleState(
    val album: Album? = null,
    val trackList : List<Track> = emptyList(),
    val isDeleted : Boolean = false,
    val isLoading : Boolean = false,
    val event : UiEvent? = null
)