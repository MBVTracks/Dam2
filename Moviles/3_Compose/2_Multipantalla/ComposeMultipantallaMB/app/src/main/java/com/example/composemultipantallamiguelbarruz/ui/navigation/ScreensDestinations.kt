package com.example.composemultipantallamiguelbarruz.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object LoginDestination

@Serializable
object UsersDestination

@Serializable
data class PostsDestination(val id : String)


