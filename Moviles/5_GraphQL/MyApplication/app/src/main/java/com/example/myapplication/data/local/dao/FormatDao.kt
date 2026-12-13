package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.myapplication.data.local.model.FormatEntity

@Dao
interface FormatDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFormat(format : FormatEntity)

    @Query("SELECT * FROM formats WHERE formats.idAlbum = :id")
    suspend fun getFormatByAlbumId(id : Int) : FormatEntity?

    @Query("DELETE FROM formats WHERE formats.idAlbum = :idAlbum")
    suspend fun deleteFormatByAlbum(idAlbum: Int)

    @Update
    suspend fun updateFormat(format : FormatEntity) : Int
}