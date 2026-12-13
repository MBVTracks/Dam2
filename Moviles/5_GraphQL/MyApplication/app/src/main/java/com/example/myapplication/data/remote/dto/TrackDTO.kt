package com.example.myapplication.data.remote.dto


data class TrackDTO(
    val id : Int? = 0,
    val title : String? = null,
    val duration : Int? = null,
    val isSingle : Boolean? = null,
    val idAlbum : Int? = 0
)