package com.example.myapplication.ui.fragments.edits.format

import com.example.myapplication.domain.model.Format

sealed interface ListadoEditFormatEvent {
    class OnSelectFormat(
        val id: Int
    ) : ListadoEditFormatEvent

    class EditFormat(
        val format : Format
    ) : ListadoEditFormatEvent
}