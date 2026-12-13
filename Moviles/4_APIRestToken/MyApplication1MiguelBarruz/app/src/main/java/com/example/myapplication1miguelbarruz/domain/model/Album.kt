package com.example.myapplication1miguelbarruz.domain.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Album (
    val id: Int? = null,
    val albumName: String? = null,
    val albumGenre: String? = null,
    val albumPrice: Double? = null
): Parcelable