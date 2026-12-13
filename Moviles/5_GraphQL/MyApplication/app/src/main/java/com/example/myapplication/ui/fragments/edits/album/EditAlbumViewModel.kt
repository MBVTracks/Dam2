package com.example.myapplication.ui.fragments.edits.album

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.mappers.AlbumMapper
import com.example.myapplication.di.IoDispatcher
import com.example.myapplication.domain.usecase.album.GetAlbumByIdUseCase
import com.example.myapplication.domain.usecase.album.UpdateAlbumUseCase
import com.example.myapplication.ui.commons.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditAlbumViewModel @Inject constructor(
    private val albumMapper : AlbumMapper,
    private val getAlbumByIdUseCase: GetAlbumByIdUseCase,
    private val updateAlbumUseCase: UpdateAlbumUseCase,
    @IoDispatcher val dispatcher: CoroutineDispatcher
) : ViewModel() {
    private val _uiState = MutableStateFlow(EditAlbumState())
    val uiState : StateFlow<EditAlbumState> get() = _uiState.asStateFlow()

    fun eventoConsumido() {
        _uiState.update { it.copy(event = null) }
    }

    fun handleEvent(event : ListadoEditAlbumEvent) {
        when(event) {
            is ListadoEditAlbumEvent.OnSelectAlbum -> {
                viewModelScope.launch(dispatcher) {
                    getAlbumByIdUseCase.invoke(event.id).collect { result ->
                        when (result) {
                            is NetworkResult.Error -> _uiState.update {
                                it.copy(
                                    event = UiEvent.ShowSnackbar(result.message),
                                    isLoading = false
                                )
                            }
                            is NetworkResult.Loading -> _uiState.update {
                                it.copy(
                                    isLoading = true
                                )
                            }
                            is NetworkResult.Success -> _uiState.update {
                                it.copy(
                                    album = result.data,
                                    isLoading = false
                                )
                            }
                        }
                    }
                }
            } is ListadoEditAlbumEvent.EditAlbum -> {
                viewModelScope.launch {
                    when (val result = updateAlbumUseCase.invoke(
                        albumMapper.run {
                            event.album.toAlbumDTO()
                        })) {
                        is NetworkResult.Success -> {
                            _uiState.value = _uiState.value.copy(
                                event = UiEvent.PopBackStack
                            )
                        }

                        is NetworkResult.Error -> {
                            _uiState.value = _uiState.value.copy(
                                event = UiEvent.ShowSnackbar(result.message)
                            )
                        }

                        else -> {}
                    }
                }
            }
        }
    }
}