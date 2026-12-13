package com.example.composemultipantallamiguelbarruz.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object LoginDestination

@Serializable
object ArtistsDestination

@Serializable
object AlbumsDestinationBottom

@Serializable
data class AlbumsDestination(val id: Int)

@Serializable
data class AlbumDestination(val id: Int)


