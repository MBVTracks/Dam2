package com.example.myapplication.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "albums")
data class AlbumEntity(
    val name: String? = null,
    val genre: String? = null,
    val price : Double? = null,

    @PrimaryKey
    val id : Int
)
