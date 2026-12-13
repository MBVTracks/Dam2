package com.example.myapplication.domain.usecase.album

import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.mappers.AlbumMapper
import com.example.myapplication.data.repositories.AlbumRepository
import com.example.myapplication.domain.model.Album
import javax.inject.Inject

class AddAlbumUseCase @Inject constructor(
    private val albumMapper : AlbumMapper,
    private val albumRepository : AlbumRepository
) {
    suspend operator fun invoke(album: Album) : NetworkResult<Album> = albumRepository.addAlbum(
        albumMapper.run {
            album.toAlbumDTO()
        })
}