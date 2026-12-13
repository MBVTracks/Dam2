package com.example.myapplication.domain.usecase.track

import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.repositories.TrackRepository
import javax.inject.Inject

class DeleteTrackUseCase @Inject constructor(
    private val trackRepository: TrackRepository
) {
    suspend operator fun invoke(id : Int) : NetworkResult<Boolean> = trackRepository.deleteTrack(id)
}