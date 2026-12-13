package com.example.myapplication.ui.fragments.adds.track

import com.example.myapplication.domain.model.Track

sealed interface ListadoAddTrackEvent {
    class AddTrack(
        val track : Track
    ) : ListadoAddTrackEvent
}