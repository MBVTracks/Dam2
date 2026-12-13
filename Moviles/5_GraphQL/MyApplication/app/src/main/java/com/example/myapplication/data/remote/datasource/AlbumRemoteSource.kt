package com.example.myapplication.data.remote.datasource

import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Optional
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.dto.AlbumDTO
import com.example.myapplication.data.remote.mappers.AlbumMapper
import com.example.myapplication.data.remote.mappers.FormatMapper
import com.example.myapplication.domain.model.Album
import com.example.myapplication.utils.Constants
import org.example.myapplication.AddAlbumMutation
import org.example.myapplication.DeleteAlbumMutation
import org.example.myapplication.GetAlbumByIdQuery
import org.example.myapplication.GetAlbumsQuery
import org.example.myapplication.UpdateAlbumMutation
import org.example.myapplication.type.AlbumInput
import org.example.myapplication.type.UpdateAlbumInput
import javax.inject.Inject
import kotlin.collections.map

class AlbumRemoteSource @Inject constructor(
    private var albumMapper: AlbumMapper,
    private val formatMapper : FormatMapper,
    private var apolloClient : ApolloClient
) {
    suspend fun fetchAlbums() : NetworkResult<List<Album>> {
        try {
            val response = apolloClient.query(GetAlbumsQuery()).execute()
            val albums = response.data?.getAlbums

            if (albums != null && response.errors.isNullOrEmpty()) {
                return NetworkResult.Success(
                    albumMapper.run {
                        albums.map { album ->
                            album.toAlbumDTO().toAlbum()
                        }
                    }
                )
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }

            return NetworkResult.Error(Constants.ERROR_ALBUMS)

        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun fetchAlbumById(id : Int) : NetworkResult<Album> {
        try {
            val response = apolloClient.query(GetAlbumByIdQuery(id.toString())).execute()
            val album = response.data?.getAlbumById

            if (album != null && response.errors.isNullOrEmpty()) {
                return NetworkResult.Success(
                    albumMapper.run {
                        album.toAlbumDTO().toAlbum()
                    }
                )
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }

            return NetworkResult.Error(Constants.ERROR_ALBUM)

        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun addAlbum(albumDTO: AlbumDTO) : NetworkResult<Album> {
        try {
            val response = apolloClient.mutation(
                AddAlbumMutation(
                    AlbumInput(
                        name = albumDTO.name.toString(),
                        genre = albumDTO.genre.toString(),
                        price = albumDTO.price!!,
                        format = Optional.present(
                            albumDTO.formatDTO?.let {
                                formatMapper.run {
                                    it.toFormatInput()
                                }
                            }
                        )
                    )
                )
            ).execute()
            val album = response.data?.addAlbum

            if (album != null && response.errors.isNullOrEmpty()) {
                return NetworkResult.Success(albumMapper.
                run { album.toAlbum() })
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }
            return NetworkResult.Error(Constants.ERROR_ADD_ALBUM)
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun updateAlbum(albumDTO: AlbumDTO) : NetworkResult<Album> {
        try {
            val response = apolloClient.mutation(
                UpdateAlbumMutation(
                    UpdateAlbumInput(
                        id = albumDTO.id.toString(),
                        name = Optional.present(albumDTO.name),
                        genre = Optional.present(albumDTO.genre),
                        price = Optional.present(albumDTO.price)
                    )
                )
            ).execute()
            val album = response.data?.updateAlbum

            if (album != null && response.errors.isNullOrEmpty()) {
                return NetworkResult.Success(
                    albumMapper.run {
                        album.toAlbumInput().toAlbum()
                    }
                )
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }

            return NetworkResult.Error(Constants.ERROR_UPDATE_ALBUM)
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }

    suspend fun deleteAlbum(id : Int) : NetworkResult<Boolean> {
        try {
            val response = apolloClient.mutation(DeleteAlbumMutation(id.toString())).execute()
            val album = response.data?.deleteAlbum

            if (album != null && response.errors.isNullOrEmpty()) {
                return NetworkResult.Success(true)
            }

            val errors = response.errors

            if (!response.errors.isNullOrEmpty()) {
                return NetworkResult.Error(
                    errors!!.joinToString("\n") { it.message }
                )
            }

            return NetworkResult.Error(Constants.ERROR_DELETE_ALBUM)
        } catch (e : Exception) {
            return NetworkResult.Error(e.message ?: e.toString())
        }
    }
}