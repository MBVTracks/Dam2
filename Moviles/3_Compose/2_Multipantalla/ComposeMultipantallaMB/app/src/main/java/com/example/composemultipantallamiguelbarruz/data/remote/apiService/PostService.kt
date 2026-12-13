package com.example.composemultipantallamiguelbarruz.data.remote.apiService

import com.example.composemultipantallamiguelbarruz.data.remote.modelo.post.PostRemote
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PostService {

    @GET("posts")
    suspend fun getPosts() : Response<List<PostRemote>>

    @GET("posts")
    suspend fun getPostsByUser(@Query("userId") id : String) : Response<List<PostRemote>>
}