package com.example.myapplication.data.local.datasource

import com.example.myapplication.data.local.dao.TrackDao
import com.example.myapplication.data.remote.mappers.TrackMapper
import com.example.myapplication.domain.model.Track
import javax.inject.Inject

class TrackLocalSource @Inject constructor(
    private val trackDao: TrackDao,
    private val trackMapper : TrackMapper
) {
    suspend fun saveTracks(idAlbum : Int, tracks : List<Track>) {
        trackDao.deleteTracks(idAlbum)
        val tracksEntity = tracks.map { it.copy(
            idAlbum = idAlbum
        ).let { t ->
            trackMapper.run { t.toTrackEntity() }
            }
        }

        trackDao.insertTracks(tracksEntity)
    }
    suspend fun getTracksByAlbumId(id : Int) : List<Track> {
        val tracksEntity = trackDao.getTracksByAlbumId(id)
        return tracksEntity.let { tracks -> tracks.map { trackMapper.run {
            it.toTrack()
                }
            }
        }
    }
    suspend fun saveTrack(track : Track) {
        trackDao.saveTrack(trackMapper.run {
            track.toTrackEntity()
        })
    }

    suspend fun updateTrack(track : Track) {
        trackDao.updateTrack(
            trackMapper.run {
                track.toTrackEntity()
            }
        )
    }

    suspend fun deleteTrack(filter : Int) : Boolean {
        return try {
            trackDao.deleteTrack(filter)  > 0
        } catch (_: Exception) {
            false
        }
    }
}