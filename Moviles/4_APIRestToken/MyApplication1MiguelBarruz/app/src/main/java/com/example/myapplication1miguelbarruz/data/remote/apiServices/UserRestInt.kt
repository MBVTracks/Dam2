package com.example.myapplication1miguelbarruz.data.remote.apiServices

import com.example.myapplication1miguelbarruz.domain.model.User
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface UserRestInt {
    @FormUrlEncoded
    @POST("register")
    suspend fun register(
        @Field("username") username : String,
        @Field("password") password : String,
        @Field("mail") mail : String
    ) : Response<String>

    @GET("activation")
    suspend fun activate(
        @Query("code") code : String
    ) : Response<String>

    @FormUrlEncoded
    @POST("login")
    suspend fun login(
        @Field("username") username : String,
        @Field("password") password : String
    ) : Response<String>

    @GET("users/me")
    suspend fun getUser(): Response<User>
}