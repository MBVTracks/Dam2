package com.example.myapplication1miguelbarruz.domain.usecase.album

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.repositories.AlbumRepository
import com.example.myapplication1miguelbarruz.domain.model.Album
import javax.inject.Inject

class GetAlbumsByUserUseCase @Inject constructor(
    private val albumRepository: AlbumRepository
) {
    suspend operator fun invoke() : NetworkResult<List<Album>> = albumRepository.getAlbumsByUser()
}