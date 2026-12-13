package com.example.myapplication.data.remote.mappers

import com.apollographql.apollo.api.Optional
import com.example.myapplication.data.local.model.FormatEntity
import com.example.myapplication.data.remote.dto.FormatDTO
import com.example.myapplication.domain.model.Format
import org.example.myapplication.UpdateFormatMutation
import org.example.myapplication.type.FormatInput
import javax.inject.Inject

class FormatMapper @Inject constructor(
){
    fun Format.toFormatDTO() : FormatDTO {
        return FormatDTO(
            id = this.id,
            type = this.type,
            edition = this.edition,
            releaseDate = this.releaseDate,
            available = this.available,
            idAlbum = this.idAlbum
        )
    }

    fun FormatEntity.toFormat() : Format {
        return Format(
            id = this.id,
            type = this.type,
            edition = this.edition,
            releaseDate = this.releaseDate,
            available = this.available,
            idAlbum = this.idAlbum
        )
    }

    fun Format.toFormatEntity() : FormatEntity {
        return FormatEntity(
            id = requireNotNull(this.id),
            type = this.type,
            edition = this.edition,
            releaseDate = this.releaseDate,
            available = this.available,
            idAlbum = requireNotNull(this.idAlbum)
        )
    }

    fun FormatDTO.toFormat() : Format {
        return Format(
            id = this.id,
            type = this.type,
            edition = this.edition,
            releaseDate = this.releaseDate,
            available = this.available
        )
    }

    fun FormatDTO.toFormatInput() : FormatInput {
        return FormatInput(
            type = this.type.toString(),
            edition = Optional.present(this.edition),
            releaseDate = this.releaseDate.toString(),
            available = Optional.present(this.available)
        )
    }

    fun UpdateFormatMutation.UpdateFormat.toFormatDTO(): FormatDTO {
        return FormatDTO(
            id = this.id.toInt(),
            type = this.type,
            edition = this.edition.toString(),
            releaseDate = this.releaseDate,
            available = this.available
        )
    }
}