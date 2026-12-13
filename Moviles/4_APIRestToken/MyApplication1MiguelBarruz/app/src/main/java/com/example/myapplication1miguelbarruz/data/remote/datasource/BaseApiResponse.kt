package com.example.myapplication1miguelbarruz.data.remote.datasource

import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import retrofit2.Response

class BaseApiResponse {
    suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): NetworkResult<T> {
        try {
            val response = apiCall()
            if (response.isSuccessful){
                val body = response.body()
                body?.let{
                    return NetworkResult.Success(body)
                }
            }

            response.errorBody()?.let {
                return error(it.string())
            }

            return error("${response.code()} ${response.message()}")
        }catch (e : Exception){
            //TODO timber.
            return error(e.message ?: e.toString())
        }
    }
}