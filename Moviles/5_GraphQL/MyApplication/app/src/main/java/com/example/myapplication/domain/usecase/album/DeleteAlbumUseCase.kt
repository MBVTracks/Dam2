package com.example.myapplication.domain.usecase.album

import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.repositories.AlbumRepository
import javax.inject.Inject

class DeleteAlbumUseCase @Inject constructor(
    private val albumRepository: AlbumRepository
) {
    suspend operator fun invoke(id : Int) : NetworkResult<Boolean> = albumRepository.deleteAlbum(id)
}