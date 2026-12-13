package com.example.myapplication1miguelbarruz.domain.usecase.album

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.repositories.AlbumRepository
import javax.inject.Inject

class DeleteAlbumUseCase @Inject constructor(
    private val albumRepository: AlbumRepository
){
    suspend operator fun invoke(id: Int) : NetworkResult<String> = albumRepository.deleteAlbum(id)
}