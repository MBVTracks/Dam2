package com.example.myapplication.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Format(
    val id : Int? = null,
    val type : String? = null,
    val edition : String? = null,
    val releaseDate : String? = null,
    val available : Boolean? = null,
    val idAlbum : Int? = 0
) : Parcelable

