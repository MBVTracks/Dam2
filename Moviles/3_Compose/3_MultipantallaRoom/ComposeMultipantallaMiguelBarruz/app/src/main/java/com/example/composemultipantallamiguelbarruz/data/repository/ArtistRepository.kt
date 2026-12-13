package com.example.composemultipantallamiguelbarruz.data.repository

import com.example.composemultipantallamiguelbarruz.data.local.datasource.ArtistLocalDataSource
import com.example.composemultipantallamiguelbarruz.di.IoDispatcher
import com.example.composemultipantallamiguelbarruz.domain.model.Artist
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class ArtistRepository @Inject constructor(
    private val artistLocalSource: ArtistLocalDataSource,
    @IoDispatcher private val dispatcher: CoroutineDispatcher
) {
    private fun artistList(): List<Artist>{
        return listOf(
            Artist(
                name = "Big L",
                years = 24,
                city = "New York",
                labels = "Columbia",
                id = 1
            ),
            Artist(
                name = "BB King",
                years = 89,
                city = "Mississippi",
                labels = "Interscope",
                id = 2
            ),
            Artist(
                name = "Phil Collins",
                years = 74,
                city = "London",
                labels = "Atlantic",
                id = 3
            ),
            Artist(
                name = "The Weeknd",
                years = 35,
                city = "Toronto",
                labels = "XO",
                id = 4
            ),
            Artist(
                name = "Adele",
                years = 36,
                city = "London",
                labels = "Columbia",
                id = 5
            )
        )
    }

    fun fetchArtists(): Flow<List<Artist>> {
        return flow {
            val artistsDB = artistLocalSource.getArtists()
            if (artistsDB.isEmpty()) {
                val artistList = artistList()
                artistLocalSource.inserArtists(artistList)
                emit(artistList)
            } else {
                emit(artistsDB)
            }
        }.catch {
            emit(emptyList())
        }.flowOn(dispatcher)
    }

    fun fetchArtist(id: Int): Flow<Artist>{
        return flow{
            val artistDB = artistLocalSource.getArtist(id)
            if (artistDB.id == null){
                val artist = artistList().firstOrNull{it.id == id}
                artist?.let {
                    artistLocalSource.inserArtist(it)
                    emit(it)
                }
            }else{
                emit(artistDB)
            }
        }.catch {
            emit(Artist())
        }.flowOn(dispatcher)
    }
}