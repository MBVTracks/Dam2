package com.example.myapplication.domain.usecase.album

import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.dto.AlbumDTO
import com.example.myapplication.data.repositories.AlbumRepository
import com.example.myapplication.domain.model.Album
import javax.inject.Inject

class UpdateAlbumUseCase @Inject constructor(
    private val albumRepository : AlbumRepository
) {
    suspend operator fun invoke(albumDTO: AlbumDTO) : NetworkResult<Album> = albumRepository.updateAlbum(albumDTO)
}