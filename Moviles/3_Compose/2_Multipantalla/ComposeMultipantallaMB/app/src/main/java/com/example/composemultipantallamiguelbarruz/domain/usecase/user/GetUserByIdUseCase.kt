package com.example.composemultipantallamiguelbarruz.domain.usecase.user

import com.example.composemultipantallamiguelbarruz.data.remote.repository.UserRepository
import javax.inject.Inject

class GetUserByIdUseCase @Inject constructor(
    private val userRepository: UserRepository
){
    operator fun invoke(id: String) = userRepository.fetchUser(id)
}