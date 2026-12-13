package com.example.myapplication.ui.fragments.edits.tracks

import com.example.myapplication.domain.model.Track
import com.example.myapplication.ui.commons.UiEvent

data class EditTracksState(
    val track : Track? = null,
    val isDeleted : Boolean = false,
    val isLoading : Boolean = false,
    val event : UiEvent? = null
)