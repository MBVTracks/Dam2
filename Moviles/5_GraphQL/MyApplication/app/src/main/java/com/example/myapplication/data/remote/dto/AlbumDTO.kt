package com.example.myapplication.data.remote.dto


data class AlbumDTO(
    val id : Int? = 0,
    val name: String? = null,
    val genre: String? = null,
    val price : Double? = null,
    val formatDTO : FormatDTO? = null,
    val trackListDTO: List<TrackDTO>? = null
)