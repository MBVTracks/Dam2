package com.example.composemultipantallamiguelbarruz.data.local.modelo

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.composemultipantallamiguelbarruz.domain.model.Artist

@Entity(tableName = "artist")
data class ArtistEntity(
    val name: String?,
    val years: Int?,
    val city: String?,
    val labels: String?,
    @PrimaryKey
    val id: Int? = 0
)

fun ArtistEntity.toArtist(): Artist = Artist(
    name = this.name,
    years = this.years,
    city = this.city,
    labels = this.labels,
    id = this.id
)

fun Artist.toArtistEntity(): ArtistEntity = ArtistEntity(
    name = this.name,
    years = this.years,
    city = this.city,
    labels = this.labels,
    id = this.id
)