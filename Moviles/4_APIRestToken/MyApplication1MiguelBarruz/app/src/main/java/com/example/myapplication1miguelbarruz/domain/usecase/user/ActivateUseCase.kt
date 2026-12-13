package com.example.myapplication1miguelbarruz.domain.usecase.user

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.repositories.UserRepository
import javax.inject.Inject

class ActivateUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(code : String) : NetworkResult<String> = userRepository.activate(code)
}