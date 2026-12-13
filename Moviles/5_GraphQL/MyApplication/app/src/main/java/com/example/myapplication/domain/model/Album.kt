package com.example.myapplication.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Album(
    val id : Int? = null,
    val name: String? = null,
    val genre: String? = null,
    val price : Double? = null,
    val format : Format? = null,
    val trackList: List<Track>? = null
) : Parcelable {

}