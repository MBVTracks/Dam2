package com.example.composemultipantallamiguelbarruz.data.local.datasource

import com.example.composemultipantallamiguelbarruz.data.local.dao.AlbumDao
import com.example.composemultipantallamiguelbarruz.data.local.modelo.toAlbum
import com.example.composemultipantallamiguelbarruz.data.local.modelo.toAlbumEntity
import com.example.composemultipantallamiguelbarruz.domain.model.Album
import javax.inject.Inject

class AlbumLocalDataSource @Inject constructor(
    private val albumDao: AlbumDao
) {
    //Albums.
    suspend fun inserAlbums(albums: List<Album>){
        albumDao.inserAlbums(
            albums.map {
                it.toAlbumEntity()
            }
        )
    }

    suspend fun getAlbums(): List<Album>{
        return albumDao.getAlbums().let { albums ->
            albums.map {
                it.toAlbum()
            }
        }
    }

    suspend fun getAlbumsById(id: Int): List<Album>{
        return albumDao.getAlbumsById(id).let { albumsById ->
            albumsById.map {
                it.toAlbum()
            }
        }
    }

    //Album.
    suspend fun insertAlbum(album: Album){
        albumDao.insertAlbum(
            album.toAlbumEntity()
        )
    }
    suspend fun getAlbumById(id: Int): Album{
        return albumDao.getAlbumById(id).toAlbum()
    }
}