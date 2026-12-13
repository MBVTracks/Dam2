package com.example.myapplication.data.repositories

import com.example.myapplication.data.local.datasource.FormatLocalSource
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.datasource.FormatRemoteSource
import com.example.myapplication.data.remote.dto.FormatDTO
import com.example.myapplication.domain.model.Format
import javax.inject.Inject

class FormatRepository @Inject constructor(
    private val formatRemoteSource: FormatRemoteSource,
    private val formatLocalSource: FormatLocalSource
) {
    suspend fun getFormatByAlbumId(id : Int) : Format? {
        return formatLocalSource.getFormatByAlbumId(id)
    }

    suspend fun updateFormat(formatDTO : FormatDTO) : NetworkResult<Format> {
        val remoteFormat = formatRemoteSource.updateFormat(formatDTO)
        if (remoteFormat is NetworkResult.Success)
            formatLocalSource.updateFormat(remoteFormat.data)

        return remoteFormat
    }
}