package com.example.myapplication.domain.usecase.format

import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.dto.FormatDTO
import com.example.myapplication.data.repositories.FormatRepository
import com.example.myapplication.domain.model.Format
import javax.inject.Inject

class UpdateFormatUseCase @Inject constructor(
    private val formatRepository: FormatRepository
) {
    suspend operator fun invoke(formatDTO: FormatDTO) : NetworkResult<Format> = formatRepository.updateFormat(formatDTO)
}