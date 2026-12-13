package com.example.myapplication.data.remote.mappers

import com.example.myapplication.data.local.model.TrackEntity
import com.example.myapplication.data.remote.dto.TrackDTO
import com.example.myapplication.domain.model.Track
import org.example.myapplication.AddTrackMutation
import org.example.myapplication.UpdateTrackMutation
import javax.inject.Inject

class TrackMapper @Inject constructor() {
    fun Track.toTrackDTO() : TrackDTO {
        return TrackDTO(
            id = this.id,
            title = this.title,
            duration = this.duration,
            isSingle = this.isSingle,
            idAlbum = this.idAlbum
        )
    }

    fun TrackEntity.toTrack() : Track {
        return Track(
            id = this.id,
            title = this.title,
            duration = this.duration,
            isSingle = this.isSingle,
            idAlbum = this.idAlbum
        )
    }

    fun Track.toTrackEntity() : TrackEntity {
        return TrackEntity(
            id = requireNotNull(this.id),
            title = this.title,
            duration = this.duration,
            isSingle = this.isSingle,
            idAlbum = requireNotNull(this.idAlbum)
        )
    }

    fun TrackDTO.toTrack() : Track {
        return Track(
            id = this.id,
            title = this.title,
            duration = this.duration,
            isSingle = this.isSingle,
        )
    }

    fun UpdateTrackMutation.UpdateTrack.toTrackDTO() : TrackDTO {
        return TrackDTO(
            id = this.id.toInt(),
            title = this.title,
            duration = this.duration,
            isSingle = this.isSingle
        )
    }

    fun AddTrackMutation.AddTrack.toTrack() : Track {
        return Track(
            id = this.id.toInt(),
            title = this.title,
            duration = this.duration,
            isSingle = this.isSingle
        )
    }
}