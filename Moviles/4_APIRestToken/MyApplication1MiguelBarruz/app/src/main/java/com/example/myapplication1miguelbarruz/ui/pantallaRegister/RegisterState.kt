package com.example.myapplication1miguelbarruz.ui.pantallaRegister

import com.example.myapplication1miguelbarruz.domain.model.User
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent

data class RegisterState(
    val user: User = User(),
    val isRegister : Boolean = false,
    val event: UiEvent? = null
)