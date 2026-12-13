package com.example.composemultipantallamiguelbarruz.data.remote.repository

import com.example.composemultipantallamiguelbarruz.data.remote.NetworkResult
import com.example.composemultipantallamiguelbarruz.data.remote.datasource.UserRemoteDataSource
import com.example.composemultipantallamiguelbarruz.domain.model.User
import kotlinx.coroutines.flow.Flow

import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userRemoteDataSource: UserRemoteDataSource
) {

    suspend fun fetchUsers(): NetworkResult<List<User>> {
        return userRemoteDataSource.fetch()
    }

    fun fetchUser(id: String): Flow<NetworkResult<User>> {
        return userRemoteDataSource.fetchUser(id)
    }
}