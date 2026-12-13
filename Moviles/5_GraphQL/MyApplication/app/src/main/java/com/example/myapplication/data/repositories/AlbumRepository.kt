package com.example.myapplication.data.repositories

import com.example.myapplication.data.local.datasource.AlbumLocalSource
import com.example.myapplication.data.local.datasource.FormatLocalSource
import com.example.myapplication.data.local.datasource.TrackLocalSource
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.datasource.AlbumRemoteSource
import com.example.myapplication.data.remote.dto.AlbumDTO
import com.example.myapplication.di.IoDispatcher
import com.example.myapplication.domain.model.Album
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class AlbumRepository @Inject constructor(
    private val albumRemoteSource: AlbumRemoteSource,
    private val albumLocalSource: AlbumLocalSource,
    private val formatLocalSource: FormatLocalSource,
    private val trackLocalSource: TrackLocalSource,
    @IoDispatcher val dispatcher : CoroutineDispatcher
) {
    fun getAlbums(): Flow<NetworkResult<List<Album>>> {
        return flow {
            emit(NetworkResult.Loading())

            val localAlbums = albumLocalSource.getAlbums()

            if (localAlbums.isNotEmpty()) {
                emit(NetworkResult.Success(localAlbums))
            }

            val result = albumRemoteSource.fetchAlbums()

            if (result is NetworkResult.Success) {
                albumLocalSource.saveAlbums(result.data)

                result.data.forEach {
                    album ->
                    if (album.id != null && album.format != null) {
                        formatLocalSource.saveFormat(album.id, album.format)
                    }
                    if (album.id != null && album.trackList != null)
                        trackLocalSource.saveTracks(album.id,album.trackList)
                }

                emit(NetworkResult.Success(result.data))

            } else if (localAlbums.isEmpty()) {
                emit(result)
            }

        }.catch { e ->
            emit(NetworkResult.Error(e.message ?: "Error."))
        }.flowOn(dispatcher)
    }

    fun getAlbumById(id : Int) : Flow<NetworkResult<Album>> {
        return flow {
            emit(NetworkResult.Loading())
            val localAlbum = albumLocalSource.getAlbumById(id)

            if (localAlbum != null) {
                val albumId = localAlbum.id

                if (albumId != null) {
                    val format = formatLocalSource.getFormatByAlbumId(id)
                    val tracks = trackLocalSource.getTracksByAlbumId(id)

                    val completeAlbum = localAlbum.copy(
                        format = format,
                        trackList = tracks
                    )

                    emit(NetworkResult.Success(completeAlbum))
                }
            }

            val result = albumRemoteSource.fetchAlbumById(id)

            if (result is NetworkResult.Success) {
                val remoteAlbum = result.data

                if (remoteAlbum != null) {
                    albumLocalSource.saveAlbumById(remoteAlbum)
                    emit(NetworkResult.Success(remoteAlbum))
                }

            } else if (localAlbum == null)
                emit(result)

        } .catch { e ->
            emit(NetworkResult.Error(e.message ?: "Error."))
        } .flowOn(dispatcher)
    }

    suspend fun addAlbum(albumDTO: AlbumDTO) : NetworkResult<Album> {
        val remoteAlbum = albumRemoteSource.addAlbum(albumDTO)

        if (remoteAlbum is NetworkResult.Success) {
            albumLocalSource.saveAlbumById(remoteAlbum.data)
            return NetworkResult.Success(remoteAlbum.data)
        }

        return remoteAlbum
    }

    suspend fun updateAlbum(albumDTO: AlbumDTO) : NetworkResult<Album> {
        val remoteAlbum = albumRemoteSource.updateAlbum(albumDTO)
        if (remoteAlbum is NetworkResult.Success)
            albumLocalSource.updateAlbum(remoteAlbum.data)

        return remoteAlbum
    }

    suspend fun deleteAlbum(id : Int) : NetworkResult<Boolean> {
        val remoteAlbum = albumRemoteSource.deleteAlbum(id)
        if (remoteAlbum is NetworkResult.Success)
            albumLocalSource.deleteAlbumById(id)

        return remoteAlbum
    }
}