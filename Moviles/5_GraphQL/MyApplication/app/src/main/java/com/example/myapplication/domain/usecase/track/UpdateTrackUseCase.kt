package com.example.myapplication.domain.usecase.track

import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.dto.TrackDTO
import com.example.myapplication.data.repositories.TrackRepository
import com.example.myapplication.domain.model.Track
import javax.inject.Inject

class UpdateTrackUseCase @Inject constructor(
    private val trackRepository: TrackRepository
) {
    suspend operator fun invoke(trackDTO : TrackDTO) : NetworkResult<Track> = trackRepository.updateTrack(trackDTO)
}