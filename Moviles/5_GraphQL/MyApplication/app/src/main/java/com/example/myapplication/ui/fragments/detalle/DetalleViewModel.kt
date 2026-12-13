package com.example.myapplication.ui.fragments.detalle

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.di.IoDispatcher
import com.example.myapplication.domain.usecase.album.DeleteAlbumUseCase
import com.example.myapplication.domain.usecase.album.GetAlbumByIdUseCase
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
class DetalleViewModel @Inject constructor(
    private val getAlbumByIdUseCase : GetAlbumByIdUseCase,
    private val deleteAlbumUseCase : DeleteAlbumUseCase,
    @IoDispatcher val dispatcher : CoroutineDispatcher
) : ViewModel() {
    private val _uiState = MutableStateFlow(DetalleState())
    val uiState : StateFlow<DetalleState> get() = _uiState.asStateFlow()

    fun eventoConsumido() {
        _uiState.update { it.copy(event = null) }
    }

    fun handleEvent(event : ListadoDetalleEvent) {
        when (event) {
            is ListadoDetalleEvent.OnSelectAlbum -> {
                viewModelScope.launch(dispatcher) {
                    getAlbumByIdUseCase.invoke(event.id).collect { result ->
                        when (result) {
                            is NetworkResult.Error ->
                                _uiState.update {
                                    it.copy(
                                        event = UiEvent.ShowSnackbar(result.message),
                                        isLoading = false
                                    )
                            }
                            is NetworkResult.Loading ->
                                _uiState.update {
                                    it.copy(
                                        isLoading = true
                                    )
                            }
                            is NetworkResult.Success -> {
                                _uiState.update {
                                    it.copy(
                                        album = result.data,
                                        isLoading = false
                                    )
                                }
                            }
                        }
                    }
                }
            }
            is ListadoDetalleEvent.DeleteAlbum -> {
                viewModelScope.launch {
                    when(val result = deleteAlbumUseCase.invoke(event.album.id!!)) {
                        is NetworkResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isDeleted = true,
                            event = UiEvent.PopBackStack
                        )
                        }
                        is NetworkResult.Error -> {
                        _uiState.value = _uiState.value.copy(
                            event = UiEvent.ShowSnackbar(result.message)
                            )
                        } else -> {}
                    }
                }
            }
        }
    }
}