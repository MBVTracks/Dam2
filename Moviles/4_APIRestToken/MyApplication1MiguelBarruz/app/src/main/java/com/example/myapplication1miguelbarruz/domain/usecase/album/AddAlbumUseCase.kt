package com.example.myapplication1miguelbarruz.domain.usecase.album

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.repositories.AlbumRepository
import javax.inject.Inject

class AddAlbumUseCase @Inject constructor(
    private val albumRepository: AlbumRepository
){
    suspend operator fun invoke(
        name : String,
        genre : String,
        price : Double
    ) : NetworkResult<String> = albumRepository.addAlbum(name, genre, price)
}