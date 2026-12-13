package com.example.myapplication.data.remote.mappers

import com.example.myapplication.data.local.model.AlbumEntity
import com.example.myapplication.data.remote.dto.AlbumDTO
import com.example.myapplication.data.remote.dto.FormatDTO
import com.example.myapplication.data.remote.dto.TrackDTO
import com.example.myapplication.domain.model.Album
import com.example.myapplication.domain.model.Format
import org.example.myapplication.AddAlbumMutation
import org.example.myapplication.GetAlbumByIdQuery
import org.example.myapplication.GetAlbumsQuery
import org.example.myapplication.UpdateAlbumMutation
import javax.inject.Inject

class AlbumMapper @Inject constructor(
    private val formatMapper : FormatMapper,
    private val trackMapper: TrackMapper
){
    fun AlbumEntity.toAlbum() : Album {
        return Album(
            id = this.id,
            name = this.name,
            genre = this.genre,
            price = this.price
        )
    }

    fun Album.toAlbumDTO() : AlbumDTO {
        return AlbumDTO(
            id = this.id,
            name = this.name,
            genre = this.genre,
            price = this.price,
            formatDTO = this.format?.let {
                formatMapper.run {
                   it.toFormatDTO()
                }
            }
        )
    }

    fun Album.toAlbumEntity() : AlbumEntity {
        return AlbumEntity(
            id = requireNotNull(id),
            name = this.name,
            genre = this.genre,
            price = this.price,
        )
    }

    fun AlbumDTO.toAlbum() : Album {
        return Album(
            id = this.id,
            name = this.name,
            genre = this.genre,
            price = this.price,
            format = this.formatDTO?.let { formatMapper.run { it.toFormat() } },
            trackList = this.trackListDTO?.map { trackMapper.run { it.toTrack() } }
        )
    }

    fun GetAlbumsQuery.GetAlbum.toAlbumDTO(): AlbumDTO {
        return AlbumDTO(
            id = this.id.toInt(),
            name = this.name,
            genre = this.genre,
            price = this.price,
            formatDTO = this.format.toFormatDTO(),
            trackListDTO = this.tracks.map { it.toTackDTO() }
        )
    }

    fun AddAlbumMutation.AddAlbum.toAlbum() : Album {
        return Album(
            id = this.id.toInt(),
            name = this.name,
            genre = this.genre,
            price = this.price,
            format = this.format.toFormat()
        )
    }

    fun AddAlbumMutation.Format.toFormat() : Format {
        return Format(
            id = this.id.toInt(),
            type = this.type,
            edition = this.edition,
            releaseDate = this.releaseDate,
            available = this.available
        )
    }

    fun GetAlbumsQuery.Format.toFormatDTO() : FormatDTO {
        return FormatDTO(
            id = this.id.toInt(),
            type = this.type,
            edition = this.edition,
            releaseDate = this.releaseDate,
            available = this.available
        )
    }

    fun GetAlbumsQuery.Track.toTackDTO() : TrackDTO {
        return TrackDTO(
            id = this.id.toInt(),
            title = this.title,
            duration = this.duration,
            isSingle = this.isSingle
        )
    }

    fun GetAlbumByIdQuery.GetAlbumById.toAlbumDTO(): AlbumDTO {
        return AlbumDTO(
            id = this.id.toInt(),
            name = this.name,
            genre = this.genre,
            price = this.price,
            formatDTO = this.format.toFormatDTO(),
            trackListDTO = this.tracks.map { it.toTrackDTO() }
        )
    }

    fun GetAlbumByIdQuery.Format.toFormatDTO(): FormatDTO {
        return FormatDTO(
            id = this.id.toInt(),
            type = this.type,
            edition = this.edition,
            releaseDate = this.releaseDate,
            available = this.available
        )
    }

    fun GetAlbumByIdQuery.Track.toTrackDTO(): TrackDTO {
        return TrackDTO(
            id = this.id.toInt(),
            title = this.title,
            duration = this.duration,
            isSingle = this.isSingle
        )
    }

    fun UpdateAlbumMutation.UpdateAlbum.toAlbumInput() : AlbumDTO {
        return AlbumDTO(
            id = this.id.toInt(),
            name = this.name,
            genre = this.genre,
            price = this.price
        )
    }
}