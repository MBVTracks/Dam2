package com.example.myapplication.ui.fragments.detalle

import com.example.myapplication.domain.model.Album

sealed interface ListadoDetalleEvent {
    class OnSelectAlbum(
        val id: Int
    ): ListadoDetalleEvent

    class DeleteAlbum(
        val album: Album
    ): ListadoDetalleEvent
}