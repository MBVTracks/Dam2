package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.myapplication.data.local.model.AlbumEntity

@Dao
interface AlbumDao {
    //LIKE se suele utilizar para búsquedas por patrones.
    // Para buscar un ID exacto, es preferible =.

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlbums(albums : List<AlbumEntity>)

    @Query("SELECT * FROM albums")
    suspend fun getAlbums() : List<AlbumEntity>

    @Query("SELECT * FROM albums WHERE id = :filter")
    suspend fun getAlbumById(filter : Int) : AlbumEntity

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveAlbum(album : AlbumEntity)

    @Update
    suspend fun updateAlbum(album : AlbumEntity) : Int

    @Query("DELETE FROM albums")
    suspend fun deleteAlbums()

    @Query("DELETE FROM albums WHERE id = :filter")
    suspend fun deleteAlbum(filter : Int) : Int
}