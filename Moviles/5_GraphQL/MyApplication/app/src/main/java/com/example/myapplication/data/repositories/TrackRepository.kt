package com.example.myapplication.data.repositories

import com.example.myapplication.data.local.datasource.TrackLocalSource
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.datasource.TrackRemoteSource
import com.example.myapplication.data.remote.dto.TrackDTO
import com.example.myapplication.domain.model.Track
import javax.inject.Inject

class TrackRepository @Inject constructor(
    private val trackRemoteSource: TrackRemoteSource,
    private val trackLocalSource: TrackLocalSource
) {
    suspend fun getTracksByIdAlbum(id : Int) : List<Track> {
        return trackLocalSource.getTracksByAlbumId(id)
    }

    suspend fun addTrack(trackDTO: TrackDTO) : NetworkResult<Track> {
        val remoteTrack = trackRemoteSource.addTrack(trackDTO)
        if (remoteTrack is NetworkResult.Success) {
            //Esta parte es de ChatGPT.
            val track = remoteTrack.data.copy(
                idAlbum = trackDTO.idAlbum
            )

            trackLocalSource.saveTrack(track)
            return NetworkResult.Success(track)
        }

        return remoteTrack
    }

    suspend fun updateTrack(trackDTO: TrackDTO) : NetworkResult<Track> {
        val remoteTrack = trackRemoteSource.updateTrack(trackDTO)
        if (remoteTrack is NetworkResult.Success)
            trackLocalSource.updateTrack(remoteTrack.data)

        return remoteTrack
    }

    suspend fun deleteTrack(id : Int) : NetworkResult<Boolean> {
        val remoteTrack = trackRemoteSource.deleteTrack(id)
        if (remoteTrack is NetworkResult.Success)
            trackLocalSource.deleteTrack(id)

        return remoteTrack
    }
}