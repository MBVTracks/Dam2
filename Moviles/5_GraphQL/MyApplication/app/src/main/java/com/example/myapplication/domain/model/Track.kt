package com.example.myapplication.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Track(
    val id : Int? = null,
    val title : String? = null,
    val duration : Int? = null,
    val isSingle : Boolean? = null,
    val idAlbum : Int? = 0
) : Parcelable