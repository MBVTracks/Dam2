package com.example.composemultipantallamiguelbarruz.data.repository

import com.example.composemultipantallamiguelbarruz.data.local.datasource.AlbumLocalDataSource
import com.example.composemultipantallamiguelbarruz.data.local.modelo.toAlbum
import com.example.composemultipantallamiguelbarruz.data.local.modelo.toAlbumEntity
import com.example.composemultipantallamiguelbarruz.di.IoDispatcher
import com.example.composemultipantallamiguelbarruz.domain.model.Album
import com.example.composemultipantallamiguelbarruz.domain.model.Artist
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class AlbumRepository @Inject constructor(
    private val albumsLocalDataSource: AlbumLocalDataSource,
    @IoDispatcher private val dispatcher: CoroutineDispatcher
) {
    private fun albumsList(): List<Album> {
        return listOf(
            Album(
                title = "Lifesylez ov da Poor & Dangerous",
                year = "28 March 1995",
                single = "Put It On",
                artistId = 1,
                genre = "Hardcore hip-hop",
                label = "Columbia",
                id = 1
            ),
            Album(
                title = "The Big Picture",
                year = "1 August 2000",
                single = "Ebonics",
                artistId = 1,
                genre = "Hardcore hip-hop",
                label = "Rawkus",
                id = 2
            ),
            Album(
                title = "Completely Well",
                year = "5 December 1969",
                single =  "The Thrill is Gone",
                artistId = 2,
                genre = "Blues",
                label = "BluesWay",
                id = 3
            ),
            Album(
                title = "Blues on the Bayou",
                year = "20 October 1998",
                single = "Shake It Up and Go",
                artistId = 2,
                genre = "Blues",
                label = "MCA Records",
                id = 4
            ),
            Album(
                title = "Makin' Love Is Good for You",
                year = "25 April 2000",
                single = "Since I Fell for You",
                artistId = 2,
                genre = "Blues",
                label = "MCA Records",
                id = 5
            ),
            Album(
                title = "Face Value",
                year = "13 February 1981",
                single = "In the Air Tonight",
                artistId = 3,
                genre = "Pop-Rock",
                label = "Virgin",
                id = 6
            ),
            Album(
                title = "No Jacked Required",
                year = "18 February 1985",
                single = "Sussudio",
                artistId = 3,
                genre = "Rock",
                label = "Virgin",
                id = 7
            ),
            Album(
                title = "Beauty Behind the Madness",
                year = "28 August 2015",
                single = "Often",
                artistId = 4,
                genre =  "Alternative R&B",
                label = "XO",
                id = 8
            ),
            Album(
                title = "Starboy",
                year = "25 November 2016",
                single = "Starboy",
                artistId = 4,
                genre = "Alternative R&B",
                label = "XO",
                id = 9
            ),
            Album(
                title = "After Hours",
                year = "20 March 2020",
                single = "Heartless",
                artistId = 4,
                genre = "Synth-Pop",
                label = "XO",
                id = 10
            ),
            Album(
                title = "21",
                year = "24 January 20211",
                single = "Rolling in the Deep",
                artistId = 5,
                genre = "Pop",
                label = "XL",
                id = 11
            ),
            Album(
                title = "25",
                year = "20 November 2015",
                single = "Hello",
                artistId = 5,
                genre = "Pop",
                label = "XL",
                id = 12
            )
        )
    }

    fun fetchAlbums(): Flow<List<Album>> {
        return flow {
            val albumsDB = albumsLocalDataSource.getAlbums()
            if(albumsDB.isEmpty()){
                val albums = albumsList()
                albumsLocalDataSource.inserAlbums(albums)
                emit(albums)
            }else{
                emit(albumsDB)
            }
        }.catch {
            emit(emptyList())
        }.flowOn(dispatcher)
    }

    fun fetchAlbumsById(id: Int): Flow<List<Album>>{
        return flow {
            val albumsDB = albumsLocalDataSource.getAlbumsById(id)
            if(albumsDB.isEmpty()){
                val albums = albumsList().filter{it.artistId == id}
                albumsLocalDataSource.inserAlbums(albums)
                emit(albums)
            }else{
                emit(albumsDB)
            }
        }.catch {
            emit(emptyList())
        }.flowOn(dispatcher)
    }

    fun fetchAlbumById(id: Int): Flow<Album>{
        return flow {
            val albumDB = albumsLocalDataSource.getAlbumById(id)
            if (albumDB.id == null){
                val album = albumsList().firstOrNull{it.id == id}
                album?.let {
                    albumsLocalDataSource.insertAlbum(it)
                    emit(it)
                }
            }else{
                emit(albumDB)
            }
        }.catch {
            emit(Album())
        }.flowOn(dispatcher)
    }
}