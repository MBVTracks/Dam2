package com.example.myapplication.ui.fragments.edits.album

import com.example.myapplication.domain.model.Album

sealed interface ListadoEditAlbumEvent {
    class OnSelectAlbum(
        val id: Int
    ): ListadoEditAlbumEvent

    class EditAlbum(
        val album: Album
    ) : ListadoEditAlbumEvent
}