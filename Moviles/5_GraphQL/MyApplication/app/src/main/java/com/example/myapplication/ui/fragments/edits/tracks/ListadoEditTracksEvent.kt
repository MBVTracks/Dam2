package com.example.myapplication.ui.fragments.edits.tracks

import com.example.myapplication.domain.model.Track

sealed interface ListadoEditTracksEvent {
    class OnSelectTrack(
        val albumId: Int,
        val trackId : Int
    ) : ListadoEditTracksEvent

    class EditTrack(
        val track : Track
    ) : ListadoEditTracksEvent

    class DeleteTrack(
        val trackId: Int
    ) : ListadoEditTracksEvent

    object UndoDeleteTrack : ListadoEditTracksEvent
}