package com.example.composemultipantallamiguelbarruz.domain.usecase.album

import com.example.composemultipantallamiguelbarruz.data.repository.AlbumRepository
import javax.inject.Inject

class GetAlbumsByIdUseCase @Inject constructor(
    private val albumRepository: AlbumRepository
) {
    operator fun invoke(id: Int) = albumRepository.fetchAlbumsById(id)
}