package com.example.myapplication1miguelbarruz.data.remote.repositories

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.apiServices.UserRestInt
import com.example.myapplication1miguelbarruz.domain.model.User
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userRestInt : UserRestInt
) {
    suspend fun register(
        username : String,
        password: String,
        mail : String
    ) : NetworkResult<String> {
        try {
            val response = userRestInt.register(username, password, mail)
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    return NetworkResult.Success(it)
                }
            }
            return NetworkResult.Error("${response.code()} ${response.message()}")

        } catch (e : Exception) {
           return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun activate(
        code : String
    ) : NetworkResult<String> {
        try {
            val response = userRestInt.activate(code)
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    return NetworkResult.Success(it)
                }
            }
            return NetworkResult.Error("${response.code()} ${response.message()}")
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun login(
        username : String,
        password: String
    ) : NetworkResult<String> {
        try {
            val response = userRestInt.login(username, password)
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    return NetworkResult.Success(it)
                }
            }
            return NetworkResult.Error("${response.code()} ${response.message()}")
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun getUser(): NetworkResult<User> {
        try {
            val response = userRestInt.getUser()
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    return NetworkResult.Success(it)
                }
            }
            return NetworkResult.Error("${response.code()} ${response.message()}")
        } catch (e: Exception) {
            return NetworkResult.Error(e.message ?: e.toString());
        }
    }
}