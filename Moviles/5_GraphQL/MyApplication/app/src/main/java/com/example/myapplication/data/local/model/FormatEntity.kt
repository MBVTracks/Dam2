package com.example.myapplication.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "formats")
data class FormatEntity(
    val type : String? = null,
    val edition : String? = null,
    val releaseDate : String? = null,
    val available : Boolean? = null,
    val idAlbum : Int,

    @PrimaryKey
    val id : Int
)
