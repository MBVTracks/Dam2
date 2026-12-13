package com.example.myapplication.ui.fragments.edits.format

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.mappers.FormatMapper
import com.example.myapplication.domain.usecase.format.GetFormatByIdAlbumUseCase
import com.example.myapplication.domain.usecase.format.UpdateFormatUseCase
import com.example.myapplication.ui.commons.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditFormatViewModel @Inject constructor(
    private val formatMapper : FormatMapper,
    private val getFormatByIdAlbumUseCase: GetFormatByIdAlbumUseCase,
    private val updateFormatUseCase: UpdateFormatUseCase,
) : ViewModel(){
    private val _uiState = MutableLiveData(EditFormatState())
    val uiState : LiveData<EditFormatState> get() = _uiState

    fun eventoConsumido() {
        _uiState.value = _uiState.value?.copy(event = null)
    }

    fun handleEvent(event : ListadoEditFormatEvent) {
        when(event) {
            is ListadoEditFormatEvent.OnSelectFormat -> {
                viewModelScope.launch {
                    try {
                        val result = getFormatByIdAlbumUseCase.invoke(event.id)
                        _uiState.value = _uiState.value?.copy(
                            format = result,
                            isLoading = false
                        )
                    } catch (e : Exception) {
                        _uiState.value = _uiState.value?.copy(
                            isLoading = false,
                            event = UiEvent.ShowSnackbar(e.message ?: "Error.")
                        )
                    }
                }
            }
            is ListadoEditFormatEvent.EditFormat -> {
                viewModelScope.launch {
                    when(val result = updateFormatUseCase.invoke(
                        formatMapper.run {
                            event.format.toFormatDTO()
                        })) {
                        is NetworkResult.Success -> {
                            val format = result.data
                            _uiState.value = _uiState.value?.copy(
                                format = format,
                                event = UiEvent.PopBackStack
                            )
                        } is NetworkResult.Error -> {
                        _uiState.value = _uiState.value?.copy(
                            event = UiEvent.ShowSnackbar(result.message))

                        } else -> {}
                    }
                }
            }
        }
    }
}