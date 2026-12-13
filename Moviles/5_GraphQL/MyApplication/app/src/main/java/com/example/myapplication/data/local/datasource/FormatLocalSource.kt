package com.example.myapplication.data.local.datasource

import com.example.myapplication.data.local.dao.FormatDao
import com.example.myapplication.data.remote.mappers.FormatMapper
import com.example.myapplication.domain.model.Format
import javax.inject.Inject

class FormatLocalSource @Inject constructor(
    private val formatDao: FormatDao,
    private val formatMapper : FormatMapper
) {
    suspend fun saveFormat(idAlbum : Int, format : Format) {
        formatDao.deleteFormatByAlbum(idAlbum)
        val formatEntity = format.copy(
            idAlbum = idAlbum
        ).let { formatMapper.run { it.toFormatEntity() } }

        formatDao.insertFormat(formatEntity)
    }

    suspend fun getFormatByAlbumId(id : Int) : Format? {
        val formatEntity = formatDao.getFormatByAlbumId(id)
        return formatEntity?.let {
            formatMapper.run {
                it.toFormat()
            }
        }
    }

    suspend fun updateFormat(format : Format) {
        formatDao.updateFormat(formatMapper.run {
            format.toFormatEntity()
        })
    }
}