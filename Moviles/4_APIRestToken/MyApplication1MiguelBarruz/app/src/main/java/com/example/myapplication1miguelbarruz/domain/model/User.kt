package com.example.myapplication1miguelbarruz.domain.model

data class User(
    val id: Int? = null,
    val username: String? = null,
    val password: String? = null,
    val mail: String? = null,
    val roles: List<Role>? = emptyList()
)