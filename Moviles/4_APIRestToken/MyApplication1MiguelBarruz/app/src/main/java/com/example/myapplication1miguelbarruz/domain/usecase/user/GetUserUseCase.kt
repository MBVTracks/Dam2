package com.example.myapplication1miguelbarruz.domain.usecase.user

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.repositories.UserRepository
import com.example.myapplication1miguelbarruz.domain.model.User
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val userRepository: UserRepository
){
    suspend operator fun invoke(): NetworkResult<User> = userRepository.getUser()
}