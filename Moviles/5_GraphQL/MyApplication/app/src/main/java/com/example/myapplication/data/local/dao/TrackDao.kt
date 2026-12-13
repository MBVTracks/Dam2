package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.myapplication.data.local.model.TrackEntity

@Dao
interface TrackDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTracks(tracks : List<TrackEntity>)

    @Query("SELECT * FROM tracks WHERE tracks.idAlbum = :id")
    suspend fun getTracksByAlbumId(id : Int) : List<TrackEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveTrack(trackEntity : TrackEntity)

    @Update
    suspend fun updateTrack(trackEntity : TrackEntity) : Int

    @Query("DELETE FROM tracks WHERE idAlbum = :idAlbum")
    suspend fun deleteTracks(idAlbum : Int)

    @Query("DELETE FROM tracks WHERE id = :filter")
    suspend fun deleteTrack(filter : Int) : Int
}