package com.example.myapplication.domain.usecase.track

import com.example.myapplication.data.repositories.TrackRepository
import com.example.myapplication.domain.model.Track
import javax.inject.Inject

class GetTracksByAlbumIdUseCase @Inject constructor(
    private val trackRepository: TrackRepository
) {
    suspend operator fun invoke(id: Int) : List<Track> = trackRepository.getTracksByIdAlbum(id)
}