package com.example.composemultipantallamiguelbarruz.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.composemultipantallamiguelbarruz.data.local.modelo.ArtistEntity

@Dao
interface ArtistDao {
    //Users.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArtists(artits: List<ArtistEntity>)

    @Query("SELECT * FROM artist")
    suspend fun getUsers(): List<ArtistEntity>

    //User.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserArtist(artist: ArtistEntity)

    @Query("SELECT * FROM artist WHERE id LIKE :filtro")
    suspend fun getArtistById(filtro: Int?): ArtistEntity
}