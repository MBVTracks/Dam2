package com.example.composemultipantallamiguelbarruz.ui.artistScreen

import com.example.composemultipantallamiguelbarruz.domain.model.Album
import com.example.composemultipantallamiguelbarruz.domain.model.Artist
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent

data class ArtistState(
    val artistList: List<Artist> = emptyList(),
    val albumsList: List<Album>? = null,
    val isIrDetalle: Boolean = false,
    val event: UiEvent? = null
)