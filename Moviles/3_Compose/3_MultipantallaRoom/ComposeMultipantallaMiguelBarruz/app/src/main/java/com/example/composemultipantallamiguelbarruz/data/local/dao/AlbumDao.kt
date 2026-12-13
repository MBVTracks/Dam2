package com.example.composemultipantallamiguelbarruz.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.composemultipantallamiguelbarruz.data.local.modelo.AlbumEntity

@Dao
interface AlbumDao {
    //Albums
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserAlbums(albums: List<AlbumEntity>)

    @Query("SELECT * FROM album")
    suspend fun getAlbums(): List<AlbumEntity>

    @Query("SELECT * FROM album WHERE artistId LIKE :filtro")
    suspend fun getAlbumsById(filtro: Int): List<AlbumEntity>

    //Album.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlbum(album: AlbumEntity)

    @Query("SELECT * FROM album WHERE id LIKE :filtro")
    suspend fun getAlbumById(filtro: Int): AlbumEntity
}