package com.example.myapplication1miguelbarruz.ui.pantallaRegister

interface ListadoRegisterActivityEvent {
    class RegisterUser(
        val username : String,
        val password : String,
        val mail : String,
    ) : ListadoRegisterActivityEvent
}