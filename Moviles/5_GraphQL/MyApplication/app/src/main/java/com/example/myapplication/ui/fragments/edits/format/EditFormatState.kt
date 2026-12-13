package com.example.myapplication.ui.fragments.edits.format

import com.example.myapplication.domain.model.Format
import com.example.myapplication.ui.commons.UiEvent

data class EditFormatState(
    val format : Format? = null,
    val isLoading : Boolean = false,
    val event : UiEvent? = null
)