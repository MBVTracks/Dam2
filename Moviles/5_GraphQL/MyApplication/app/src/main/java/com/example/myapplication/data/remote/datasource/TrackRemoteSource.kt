package com.example.myapplication.data.remote.datasource

import com.apollographql.apollo.ApolloClient
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.dto.TrackDTO
import com.example.myapplication.data.remote.mappers.TrackMapper
import com.example.myapplication.domain.model.Track
import com.example.myapplication.utils.Constants
import org.example.myapplication.AddTrackMutation
import org.example.myapplication.DeleteTrackMutation
import org.example.myapplication.UpdateTrackMutation
import org.example.myapplication.type.TrackInput
import org.example.myapplication.type.UpdateTrackInput
import javax.inject.Inject

class TrackRemoteSource @Inject constructor(
    private val trackMapper : TrackMapper,
    private val apolloClient: ApolloClient
) {
    suspend fun addTrack(trackDTO: TrackDTO) : NetworkResult<Track> {
        try {
            val response = apolloClient.mutation(
                AddTrackMutation(
                    TrackInput(
                        title = trackDTO.title.toString(),
                        duration = trackDTO.duration!!,
                        isSingle = trackDTO.isSingle!!,
                    ),
                    idAlbum = trackDTO.idAlbum.toString()
                )
            ).execute()
            val track = response.data?.addTrack

            if (track != null && response.errors == null) {
                return NetworkResult.Success(trackMapper.run {
                    track.toTrack()
                })
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }

            return NetworkResult.Error(Constants.ERROR_ADD_TRACK)
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun updateTrack(trackDTO: TrackDTO) : NetworkResult<Track> {
        try {
            val response = apolloClient.mutation(
                UpdateTrackMutation(
                    UpdateTrackInput(
                        id = trackDTO.id.toString(),
                        title = trackDTO . title . toString (),
                        duration = trackDTO.duration.toString().toInt(),
                        isSingle = trackDTO.isSingle!!
                    )
                )
            ).execute()
            val track = response.data?.updateTrack

            if (track != null && response.errors == null) {
                val updateTrack = trackMapper.run {
                    track.toTrackDTO().copy(
                        idAlbum = trackDTO.idAlbum
                    ).toTrack()
                }

                return NetworkResult.Success(updateTrack)
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }

            return NetworkResult.Error(Constants.ERROR_UPDATE_TRACK)

        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun deleteTrack(id : Int) : NetworkResult<Boolean> {
        try {
            val response = apolloClient.mutation(DeleteTrackMutation(id.toString())).execute()
            val deleted = response.data?.deleteTrack

            if (deleted == true && response.errors.isNullOrEmpty()) {
                return NetworkResult.Success(true)
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }

            return NetworkResult.Error(Constants.ERROR_DELETE_TRACK)
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }
}