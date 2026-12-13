package com.example.composemultipantallamiguelbarruz.data.remote.datasource

import com.example.composemultipantallamiguelbarruz.data.remote.NetworkResult
import com.example.composemultipantallamiguelbarruz.data.remote.apiService.UserService
import com.example.composemultipantallamiguelbarruz.data.remote.combine
import com.example.composemultipantallamiguelbarruz.domain.model.User
import com.example.composemultipantallamiguelbarruz.utils.Constantes
import com.example.composemultipantallamiguelbarruz.data.remote.modelo.user.toUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class UserRemoteDataSource @Inject constructor(
    private val userService: UserService
): BaseApiResponse() {

    suspend fun fetch(): NetworkResult<List<User>> {
        val response = safeApiCall { userService.getUsers() }

        return response.then { userRemote ->
            if (userRemote.isNotEmpty()) {
                userRemote.map { it.toUser() }.combine()
            } else {
                NetworkResult.Error("Lista Vacía")
            }
        }
    }

    fun fetchUser(id: String): Flow<NetworkResult<User>> {
        return flow {

            emit(NetworkResult.Loading())
            val response = safeApiCall { userService.getUserById(id) }

            if (response is NetworkResult.Success) {
                emit(response.data.toUser())
            } else {
                emit(NetworkResult.Error("No se encontro el usuario."))
            }
        }.catch {e ->
            emit(NetworkResult.Error(e.message ?: Constantes.ERROR))
        }
    }
}