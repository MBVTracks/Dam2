package com.example.composemultipantallamiguelbarruz.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.composemultipantallamiguelbarruz.data.local.dao.AlbumDao
import com.example.composemultipantallamiguelbarruz.data.local.dao.ArtistDao
import com.example.composemultipantallamiguelbarruz.data.local.modelo.AlbumEntity
import com.example.composemultipantallamiguelbarruz.data.local.modelo.ArtistEntity

@Database(entities = [ArtistEntity::class, AlbumEntity::class], version = 3, exportSchema = false)
abstract class AppDataBase: RoomDatabase() {
    abstract fun artistDao() : ArtistDao
    abstract fun albumDao(): AlbumDao
}