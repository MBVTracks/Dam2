package com.example.composemultipantallamiguelbarruz.ui.albumScreen

import com.example.composemultipantallamiguelbarruz.domain.model.Album
import com.example.composemultipantallamiguelbarruz.domain.model.Artist
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent

data class AlbumState(
    val artist: Artist? = null,
    val albumList: List<Album> = emptyList(),
    val isIrDetalle: Boolean = false,
    val event: UiEvent? = null
)
