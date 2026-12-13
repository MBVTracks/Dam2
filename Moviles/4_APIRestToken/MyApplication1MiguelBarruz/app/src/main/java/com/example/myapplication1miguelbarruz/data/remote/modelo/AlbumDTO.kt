package com.example.myapplication1miguelbarruz.data.remote.modelo

import com.example.myapplication1miguelbarruz.domain.model.Album
import com.google.gson.annotations.SerializedName

data class AlbumDTO(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val albumName: String,
    @SerializedName("genre")
    val albumGenre: String,
    @SerializedName("price")
    val albumPrice: Double,
    @SerializedName("users")
    val userDTO: UserDTO
)
fun AlbumDTO.toAlbum(): Album {
    return Album(
        id = this.id,
        albumName = this.albumName,
        albumGenre = this.albumGenre,
        albumPrice = this.albumPrice
    )
}