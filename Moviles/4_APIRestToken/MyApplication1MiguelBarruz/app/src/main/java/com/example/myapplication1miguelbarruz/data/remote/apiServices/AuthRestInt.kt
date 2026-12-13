package com.example.myapplication1miguelbarruz.data.remote.apiServices

import com.example.myapplication1miguelbarruz.domain.model.LoginResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header

interface AuthRestInt {
    @GET("auth/refresh")
    suspend fun refreshToken(
        @Header("Authorization") token: String,
    ): Response<LoginResponse>
}