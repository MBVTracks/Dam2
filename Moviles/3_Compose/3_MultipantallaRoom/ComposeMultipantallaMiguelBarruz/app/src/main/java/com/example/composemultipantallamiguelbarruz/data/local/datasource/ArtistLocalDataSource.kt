package com.example.composemultipantallamiguelbarruz.data.local.datasource

import com.example.composemultipantallamiguelbarruz.data.local.dao.ArtistDao
import com.example.composemultipantallamiguelbarruz.data.local.modelo.toArtist
import com.example.composemultipantallamiguelbarruz.data.local.modelo.toArtistEntity
import com.example.composemultipantallamiguelbarruz.domain.model.Artist
import javax.inject.Inject

class ArtistLocalDataSource @Inject constructor(
    private val artistDao: ArtistDao
) {
    //Users.
    suspend fun inserArtists(artists: List<Artist>){
        artistDao.insertArtists(
            artists.map {
                it.toArtistEntity()
            }
        )
    }

    suspend fun getArtists(): List<Artist>{
        return artistDao.getUsers().let { artists ->
            artists.map {
                it.toArtist()
            }
        }
    }

    //User.
    suspend fun inserArtist(artist: Artist){
        artistDao.inserArtist(
            artist.toArtistEntity()
        )
    }

    suspend fun getArtist(id: Int): Artist{
        return artistDao.getArtistById(id).toArtist()
    }
}