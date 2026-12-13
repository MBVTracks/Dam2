package com.example.myapplication1miguelbarruz.data.remote.apiServices

import com.example.myapplication1miguelbarruz.data.remote.modelo.AlbumDTO
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT

interface AlbumRestInt {
    @GET("home/albums")
    suspend fun getAllAlbums() : Response<List<AlbumDTO>>

    @GET("home/albums/user")
    suspend fun getAlbumsByUser() : Response<List<AlbumDTO>>

    @FormUrlEncoded
    @POST("home")
    suspend fun deleteAlbum(
        @Field("id") id : Int
    ) : Response<String>

    @FormUrlEncoded
    @PUT("edit_album")
    suspend fun editAlbum(
        @Field("id") id : Int,
        @Field("name") name: String,
        @Field("price") price: Double,
        @Field("genre") genre: String
    ) : Response<String>

    @FormUrlEncoded
    @POST("add_album")
    suspend fun addAlbum(
        @Field("name") name : String,
        @Field("genre") genre : String,
        @Field("price") price : Double
    ) : Response<String>
}