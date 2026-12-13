package com.example.composemultipantallamiguelbarruz.ui.albumBottomScreen

import com.example.composemultipantallamiguelbarruz.domain.model.Album
import com.example.composemultipantallamiguelbarruz.domain.model.Artist
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent

data class AlbumBottomState(
    val artistList: List<Artist> = emptyList(),
    val albumsList: List<Album> = emptyList(),
    val isIrDetalle: Boolean = false,
    val event: UiEvent? = null
)