package com.example.myapplication1miguelbarruz.ui.fragments.albumDetail

import com.example.myapplication1miguelbarruz.domain.model.Album

interface ListadoAlbumDetalleActivityEvent {
    class EditAlbum(
        val id: Int,
        val name: String,
        val genre: String,
        val price: Double
    ) : ListadoAlbumDetalleActivityEvent

    class DeleteAlbum(
        val album: Album
    ): ListadoAlbumDetalleActivityEvent

    class AddAlbum(
        val name: String,
        val genre: String,
        val price: Double
    ): ListadoAlbumDetalleActivityEvent
}