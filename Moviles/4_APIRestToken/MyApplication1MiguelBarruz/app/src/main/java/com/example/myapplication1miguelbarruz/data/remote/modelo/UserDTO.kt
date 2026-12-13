package com.example.myapplication1miguelbarruz.data.remote.modelo

import com.example.myapplication1miguelbarruz.domain.model.Role
import com.example.myapplication1miguelbarruz.domain.model.User

data class UserDTO(
    val id: Int,
    val username: String,
    val password: String,
    val mail: String,
    val activated: Boolean,
    val code: String,
    val roles: List<Role>
)
fun UserDTO.toUser() : User {
    return User(
        id = this.id,
        username = this.username,
        password = this.password,
        roles = this.roles
    )
}