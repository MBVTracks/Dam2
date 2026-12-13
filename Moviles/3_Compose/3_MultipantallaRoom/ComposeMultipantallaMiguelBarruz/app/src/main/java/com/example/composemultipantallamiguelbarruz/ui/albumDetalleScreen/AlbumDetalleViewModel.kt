package com.example.composemultipantallamiguelbarruz.ui.albumDetalleScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composemultipantallamiguelbarruz.domain.usecase.album.GetAlbumByIdUseCase
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlbumDetalleViewModel @Inject constructor(
    private val getAlbumByIdUseCase: GetAlbumByIdUseCase
): ViewModel(){
    private val _uiState: MutableStateFlow<AlbumDetalleState> by lazy {
        MutableStateFlow(AlbumDetalleState())
    }
    val uiState: StateFlow<AlbumDetalleState> = _uiState.asStateFlow()

    fun handleEvent(event: ListadoAlbumDetalleEvent) {
        when(event){
            is ListadoAlbumDetalleEvent.onSelectAlbumById -> {
                viewModelScope.launch {
                    getAlbumByIdUseCase.invoke(event.id).catch { e ->
                        _uiState.update {
                            it.copy(
                                event = UiEvent.ShowSnackbar(
                                    e.message ?: "Error al cargar el álbum."
                                )
                            )
                        }
                    }.collect{ album ->
                        _uiState.update {
                            it.copy(
                                album = album,
                                event = null
                            )
                        }
                    }
                }
            }
        }
    }
}