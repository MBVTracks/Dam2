package com.example.myapplication.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.myapplication.data.local.dao.AlbumDao
import com.example.myapplication.data.local.dao.FormatDao
import com.example.myapplication.data.local.dao.TrackDao
import com.example.myapplication.data.local.model.AlbumEntity
import com.example.myapplication.data.local.model.FormatEntity
import com.example.myapplication.data.local.model.TrackEntity

@Database(entities = [AlbumEntity::class, FormatEntity::class, TrackEntity::class], version = 2, exportSchema = true)
@TypeConverters(LocalDataConverters::class)
abstract class DataBaseApp : RoomDatabase() {
    abstract fun albumDao() : AlbumDao
    abstract fun formatDao() : FormatDao
    abstract fun trackDao() : TrackDao
}