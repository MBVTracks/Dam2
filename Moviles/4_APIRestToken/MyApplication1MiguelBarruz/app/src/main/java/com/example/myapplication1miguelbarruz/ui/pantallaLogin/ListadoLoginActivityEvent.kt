package com.example.myapplication1miguelbarruz.ui.pantallaLogin

import com.example.myapplication1miguelbarruz.domain.model.User

sealed interface ListadoLoginActivityEvent {
    class OnLogin(
        val username : String,
        val password : String
    ) : ListadoLoginActivityEvent
}