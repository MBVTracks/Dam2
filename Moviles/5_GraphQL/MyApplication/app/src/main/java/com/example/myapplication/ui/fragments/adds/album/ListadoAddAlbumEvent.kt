package com.example.myapplication.ui.fragments.adds.album

import com.example.myapplication.domain.model.Album

sealed interface ListadoAddAlbumEvent {
    class AddAlbum(
        val album: Album
    ) : ListadoAddAlbumEvent
}