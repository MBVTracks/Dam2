package com.example.myapplication1miguelbarruz.domain.usecase.user

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.repositories.UserRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val userRepository: UserRepository
){
    suspend operator fun invoke(
        username : String,
        password : String,
        mail : String
    ) : NetworkResult<String> = userRepository.register(username, password, mail)
}