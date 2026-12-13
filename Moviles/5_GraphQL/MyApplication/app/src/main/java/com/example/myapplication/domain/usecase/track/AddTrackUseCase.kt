package com.example.myapplication.domain.usecase.track

import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.mappers.TrackMapper
import com.example.myapplication.data.repositories.TrackRepository
import com.example.myapplication.domain.model.Track
import javax.inject.Inject

class AddTrackUseCase @Inject constructor(
    private val trackRepository: TrackRepository,
    private val trackMapper : TrackMapper
) {
    suspend operator fun invoke(track: Track) : NetworkResult<Track> = trackRepository.addTrack(
        trackMapper.run { track.toTrackDTO() }
    )
}