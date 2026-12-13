package com.example.myapplication.domain.usecase.album

import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.repositories.AlbumRepository
import com.example.myapplication.domain.model.Album
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAlbumByIdUseCase @Inject constructor(
    private val albumRepository : AlbumRepository
) {
    operator fun invoke(id: Int) : Flow<NetworkResult<Album>> = albumRepository.getAlbumById(id)
}