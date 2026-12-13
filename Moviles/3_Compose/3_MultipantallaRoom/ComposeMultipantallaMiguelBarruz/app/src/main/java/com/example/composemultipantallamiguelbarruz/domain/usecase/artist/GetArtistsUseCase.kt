package com.example.composemultipantallamiguelbarruz.domain.usecase.artist

import com.example.composemultipantallamiguelbarruz.data.repository.ArtistRepository
import javax.inject.Inject

class GetArtistsUseCase @Inject constructor(
    private val artistRepository: ArtistRepository
) {
    operator fun invoke() = artistRepository.fetchArtists()
}