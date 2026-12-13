package com.example.myapplication.data.local.datasource

import com.example.myapplication.data.local.dao.AlbumDao
import com.example.myapplication.data.remote.mappers.AlbumMapper
import com.example.myapplication.domain.model.Album
import javax.inject.Inject

class AlbumLocalSource @Inject constructor(
    private val albumDao: AlbumDao,
    private val albumMapper : AlbumMapper
) {
    suspend fun saveAlbums(albums : List<Album>) {
        albumDao.deleteAlbums()
        albumDao.insertAlbums(albums.map { albumMapper.run {
            it.toAlbumEntity()
        } })
    }

    suspend fun saveAlbumById(album : Album) {
        albumDao.saveAlbum(albumMapper.run {
            album.toAlbumEntity()
        })
    }

    suspend fun getAlbums() : List<Album> {
        return albumDao.getAlbums().let { albums -> albums.map {
            albumMapper.run { it.toAlbum() }
            }
        }
    }

    suspend fun getAlbumById(filter : Int) : Album {
        return albumDao.getAlbumById(filter).let {
            albumMapper.run { it.toAlbum() }
        }
    }

    suspend fun updateAlbum(album : Album) {
        albumDao.updateAlbum(albumMapper.run {
            album.toAlbumEntity()
        })
    }

    suspend fun deleteAlbumById(filter : Int) : Boolean {
        return try {
            albumDao.deleteAlbum(filter)  > 0
        } catch (_: Exception) {
            false
        }
    }
}