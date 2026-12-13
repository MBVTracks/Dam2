package com.example.composemultipantallamiguelbarruz.data.remote.modelo.user

import com.example.composemultipantallamiguelbarruz.data.remote.NetworkResult
import com.example.composemultipantallamiguelbarruz.domain.model.User

data class UserRemote(
    val address: Address,
    val company: Company,
    val email: String,
    val id: Int,
    val name: String,
    val phone: String,
    val username: String,
    val website: String
)
fun UserRemote.toUser(): NetworkResult<User> {
    return NetworkResult.Success(
        User(
            email = email,
            id = id,
            name = name,
            username = username
        )
    )
}

