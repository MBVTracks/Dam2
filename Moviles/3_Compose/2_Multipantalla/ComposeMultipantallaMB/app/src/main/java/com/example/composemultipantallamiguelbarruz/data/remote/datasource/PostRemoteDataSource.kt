package com.example.composemultipantallamiguelbarruz.data.remote.datasource

import com.example.composemultipantallamiguelbarruz.data.remote.NetworkResult
import com.example.composemultipantallamiguelbarruz.data.remote.apiService.PostService
import com.example.composemultipantallamiguelbarruz.domain.model.Post
import com.example.composemultipantallamiguelbarruz.data.remote.modelo.post.toPost
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class PostRemoteDataSource @Inject constructor(
    private val postService: PostService
): BaseApiResponse() {

    suspend fun fetch(): NetworkResult<List<Post>> {
        val response = safeApiCall { postService.getPosts() }

        return response.then { postRemote ->
            if (postRemote.isNotEmpty()) {
                val posts = postRemote.map { it.toPost() }
                NetworkResult.Success(data = posts)
            } else {
                NetworkResult.Error("Lista Vacía")
            }
        }
    }

    fun fetchPostsById(id: String): Flow<NetworkResult<List<Post>>> {
        return flow {
            emit(NetworkResult.Loading())
            val response = safeApiCall { postService.getPostsByUser(id)}

            if (response is NetworkResult.Success) {
                emit(NetworkResult.Success(response.data.map { it.toPost() }))
            }else{
                emit(NetworkResult.Error("Error."))
            }
        }.catch { e ->
            emit(NetworkResult.Error(e.message ?: "Ha ocurrido un error inesperado."))
        }
    }
}