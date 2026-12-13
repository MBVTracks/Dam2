package com.example.composemultipantallamiguelbarruz.domain.usecase.artist

import com.example.composemultipantallamiguelbarruz.data.repository.AlbumRepository
import com.example.composemultipantallamiguelbarruz.data.repository.ArtistRepository
import javax.inject.Inject

class GetArtistUseCase @Inject constructor(
    private val artistRepository: ArtistRepository
) {
    operator fun invoke(id: Int) = artistRepository.fetchArtist(id = id)
}