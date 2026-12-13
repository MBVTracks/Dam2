package com.example.composemultipantallamiguelbarruz.domain.usecase.album

import com.example.composemultipantallamiguelbarruz.data.repository.AlbumRepository
import javax.inject.Inject

class GetAlbumsUseCase @Inject constructor(
    private val albumRepository: AlbumRepository
) {
    operator fun invoke() = albumRepository.fetchAlbums()
}