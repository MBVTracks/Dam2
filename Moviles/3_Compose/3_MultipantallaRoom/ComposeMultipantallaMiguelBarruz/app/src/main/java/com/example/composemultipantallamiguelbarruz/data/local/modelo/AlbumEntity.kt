package com.example.composemultipantallamiguelbarruz.data.local.modelo

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.composemultipantallamiguelbarruz.domain.model.Album

@Entity(tableName = "album")
data class AlbumEntity(
    val title: String?,
    val year: String?,
    val single: String?,
    val genre: String?,
    val label: String?,
    val artistId: Int?,
    @PrimaryKey
    val id: Int? = 0
)

fun AlbumEntity.toAlbum(): Album = Album(
    title = this.title,
    year = this.year,
    single = this.single,
    genre = this.genre,
    label = this.label,
    artistId = this.artistId,
    id = this.id
)

fun Album.toAlbumEntity(): AlbumEntity = AlbumEntity(
    title = this.title,
    year = this.year,
    single = this.single,
    genre = this.genre,
    label = this.label,
    artistId = this.artistId,
    id = this.id
)
