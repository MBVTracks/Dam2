package com.example.composemultipantallamiguelbarruz.ui.albumBottomScreen


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composemultipantallamiguelbarruz.domain.usecase.album.GetAlbumsUseCase
import com.example.composemultipantallamiguelbarruz.domain.usecase.artist.GetArtistsUseCase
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
class AlbumBottomViewModel @Inject constructor(
    private val getAlbumsUseCase: GetAlbumsUseCase
) : ViewModel(){

    private val _uiState: MutableStateFlow<AlbumBottomState> by lazy {
        MutableStateFlow(AlbumBottomState())
    }
    val uiState: StateFlow<AlbumBottomState> = _uiState.asStateFlow()

    fun handleEvent(event: ListadoAlbumBottomEvent) {
        when(event) {
            is ListadoAlbumBottomEvent.onSelectAlbum -> {
                viewModelScope.launch {
                    getAlbumsUseCase.invoke().catch { e ->
                        _uiState.update {
                            it.copy(
                                event = UiEvent.ShowSnackbar(
                                    e.message ?: "Error al cargar artistas"
                                )
                            )
                        }
                    }.collect { albums ->
                            _uiState.update {
                                it.copy(
                                    albumsList = albums,
                                    event = null
                                )
                            }
                    }
                }
            }
        }
    }
}