package com.example.composemultipantallamiguelbarruz.ui.usersScreen

import com.example.composemultipantallamiguelbarruz.domain.model.Post
import com.example.composemultipantallamiguelbarruz.domain.model.User
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent

data class UsersState(
    val userList: List<User> = emptyList(),
    val postsList: List<Post>? = null,
    val isIrDetalle: Boolean = false,
    val isLoading: Boolean = false,
    val event: UiEvent? = null
)