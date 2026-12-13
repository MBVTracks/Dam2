package com.example.composemultipantallamiguelbarruz.data.remote.repository

import com.example.composemultipantallamiguelbarruz.data.remote.NetworkResult
import com.example.composemultipantallamiguelbarruz.data.remote.datasource.PostRemoteDataSource
import com.example.composemultipantallamiguelbarruz.domain.model.Post
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PostRepository @Inject constructor(
    private val postRemoteDataSource: PostRemoteDataSource
) {
    suspend fun fetchPosts(): NetworkResult<List<Post>> {
        return postRemoteDataSource.fetch()
    }

    fun fetchPostsById(id: String): Flow<NetworkResult<List<Post>>> {
        return postRemoteDataSource.fetchPostsById(id)
    }
}