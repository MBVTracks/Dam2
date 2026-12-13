package com.example.composemultipantallamiguelbarruz.domain.usecase.user

import com.example.composemultipantallamiguelbarruz.data.remote.repository.UserRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke() =
        userRepository.fetchUsers()
}