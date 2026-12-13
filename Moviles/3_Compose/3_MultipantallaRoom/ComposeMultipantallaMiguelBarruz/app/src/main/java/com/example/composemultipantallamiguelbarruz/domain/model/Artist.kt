package com.example.composemultipantallamiguelbarruz.domain.model

import androidx.room.PrimaryKey

data class Artist(
    val name: String? = null,
    val years: Int? = null,
    val city: String? = null,
    val labels: String? = null,
    val id: Int? = null
)
