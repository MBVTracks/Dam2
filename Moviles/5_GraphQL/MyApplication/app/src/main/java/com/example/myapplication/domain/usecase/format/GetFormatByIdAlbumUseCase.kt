package com.example.myapplication.domain.usecase.format

import com.example.myapplication.data.repositories.FormatRepository
import com.example.myapplication.domain.model.Format
import javax.inject.Inject

class GetFormatByIdAlbumUseCase @Inject constructor(
    private val formatRepository: FormatRepository
) {
    suspend operator fun invoke(id: Int) : Format? = formatRepository.getFormatByAlbumId(id)
}