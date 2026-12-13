package com.example.myapplication1miguelbarruz.ui.pantallaLogin

import com.example.myapplication1miguelbarruz.domain.model.User
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent

data class LoginState(
    val user: User = User(),
    val isLogged : Boolean = false,
    val event : UiEvent? = null
)