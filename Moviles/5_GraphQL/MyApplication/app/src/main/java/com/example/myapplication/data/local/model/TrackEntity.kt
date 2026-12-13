package com.example.myapplication.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tracks")
data class TrackEntity(
    val title : String? = null,
    val duration : Int? = null,
    val isSingle : Boolean? = null,
    val idAlbum : Int,

    @PrimaryKey
    val id : Int
)