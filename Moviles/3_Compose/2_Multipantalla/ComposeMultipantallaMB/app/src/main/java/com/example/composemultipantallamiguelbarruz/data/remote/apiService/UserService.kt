package com.example.composemultipantallamiguelbarruz.data.remote.apiService

import com.example.composemultipantallamiguelbarruz.data.remote.modelo.user.UserRemote
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path


interface UserService {

    @GET("users")
    suspend fun getUsers() : Response<List<UserRemote>>

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: String) : Response<UserRemote>
}