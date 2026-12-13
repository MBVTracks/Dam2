package com.example.composemultipantallamiguelbarruz.ui.albumDetalleScreen

import com.example.composemultipantallamiguelbarruz.domain.model.Album
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent

data class AlbumDetalleState(
    val album: Album? = null,
    val isIrDetalle: Boolean = false,
    val event: UiEvent? = null
)
