package com.example.myapplication1miguelbarruz.domain.usecase.user

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.repositories.UserRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend fun invoke(
        username : String,
        password : String
    ) : NetworkResult<String> = userRepository.login(username, password)
}