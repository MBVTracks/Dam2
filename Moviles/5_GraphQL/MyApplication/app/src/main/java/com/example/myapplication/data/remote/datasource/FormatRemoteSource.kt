package com.example.myapplication.data.remote.datasource

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Optional
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.dto.FormatDTO
import com.example.myapplication.data.remote.mappers.FormatMapper
import com.example.myapplication.domain.model.Format
import com.example.myapplication.utils.Constants
import org.example.myapplication.UpdateFormatMutation
import org.example.myapplication.type.UpdateFormatInput
import javax.inject.Inject

class FormatRemoteSource @Inject constructor(
    private var formatMapper: FormatMapper,
    private var apolloClient : ApolloClient
) {
    suspend fun updateFormat(formatDTO : FormatDTO) : NetworkResult<Format> {
        try {
            val response = apolloClient.mutation(
                UpdateFormatMutation(
                    UpdateFormatInput(
                        id = formatDTO.id.toString(),
                        type = formatDTO.type.toString(),
                        edition = Optional.present(formatDTO.edition),
                        releaseDate = formatDTO.releaseDate.toString(),
                        available = Optional.present(formatDTO.available)
                    )
                )
            ).execute()
            val format = response.data?.updateFormat

            if (format != null && response.errors == null) {
                return NetworkResult.Success(
                    formatMapper.run {
                        format.toFormatDTO().copy(
                            idAlbum = formatDTO.idAlbum
                        ) .toFormat()
                    }
                )
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }

            return NetworkResult.Error(Constants.ERROR_UPDATE_FORMAT)

        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }
}