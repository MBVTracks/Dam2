package com.example.myapplication1miguelbarruz.data.remote.repositories

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.data.remote.apiServices.AlbumRestInt
import com.example.myapplication1miguelbarruz.data.remote.modelo.toAlbum
import com.example.myapplication1miguelbarruz.domain.model.Album
import javax.inject.Inject

class AlbumRepository @Inject constructor(
    private val albumRestInt: AlbumRestInt
) {
    suspend fun getAllAlbums() : NetworkResult<List<Album>> {
        try {
            val response = albumRestInt.getAllAlbums()
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    val result = NetworkResult.Success(it).map { albumDTOS ->
                        albumDTOS.map { albumDTO ->
                            albumDTO.toAlbum()
                        }
                    }
                    return result
                }
            }
            return NetworkResult.Error("${response.code()} ${response.message()}")
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun getAlbumsByUser() : NetworkResult<List<Album>> {
        try {
            val response = albumRestInt.getAlbumsByUser()
            if (response.isSuccessful) {
                val body = response.body()
                body?.let {
                    val result = NetworkResult.Success(it).map { albumDTOS ->
                        albumDTOS.map { albumDTO ->
                            albumDTO.toAlbum()
                        }
                    }
                    return result
                }
            }
            return NetworkResult.Error("${response.code()} ${response.message()}")
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun deleteAlbum(id : Int) : NetworkResult<String> {
        try {
            val response = albumRestInt.deleteAlbum(id)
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

    suspend fun editAlbum(
        id : Int,
        name : String,
        price : Double,
        genre : String
    ) : NetworkResult<String> {
        try {
            val response = albumRestInt.editAlbum(id,name, price, genre)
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

    suspend fun addAlbum(
        name : String,
        genre : String,
        price : Double
    ) : NetworkResult<String> {
        try {
            val response = albumRestInt.addAlbum(name, genre, price)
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
}