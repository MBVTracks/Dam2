package com.example.composemultipantallamiguelbarruz.ui.postScreen

import com.example.composemultipantallamiguelbarruz.domain.model.Post
import com.example.composemultipantallamiguelbarruz.domain.model.User
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent

data class PostsState(
    val user: User? = null,
    val userRepository: List<User> = emptyList(),
    val postList: List<Post> = emptyList(),
    val post: Post? = null,
    val evento: UiEvent? = null,
    val uiEvent: List<UiEvent?> = emptyList(),
    val isLoading: Boolean = false
)