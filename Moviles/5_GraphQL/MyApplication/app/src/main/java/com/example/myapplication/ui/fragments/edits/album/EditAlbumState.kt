package com.example.myapplication.ui.fragments.edits.album

import com.example.myapplication.domain.model.Album
import com.example.myapplication.ui.commons.UiEvent

data class EditAlbumState(
    val album: Album? = null,
    val isLoading : Boolean = false,
    val event : UiEvent? = null
)