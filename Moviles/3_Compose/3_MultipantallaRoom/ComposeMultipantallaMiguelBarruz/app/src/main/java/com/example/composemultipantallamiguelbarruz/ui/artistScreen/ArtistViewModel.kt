package com.example.composemultipantallamiguelbarruz.ui.artistScreen


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
class ArtistViewModel @Inject constructor(
    private val getArtistsUseCase: GetArtistsUseCase
) : ViewModel(){

    private val _uiState: MutableStateFlow<ArtistState> by lazy {
        MutableStateFlow(ArtistState())
    }
    val uiState: StateFlow<ArtistState> = _uiState.asStateFlow()

    fun handleEvent(event: ListadoArtistEvent) {
        when(event) {
            is ListadoArtistEvent.onSelectArtists -> {
                viewModelScope.launch {
                    getArtistsUseCase.invoke().catch { e ->
                        _uiState.update {
                            it.copy(
                                event = UiEvent.ShowSnackbar(
                                    e.message ?: "Error al cargar artistas"
                                )
                            )
                        }
                    }.collect { artists ->
                            _uiState.update {
                                it.copy(
                                    artistList = artists,
                                    event = null
                                )
                            }
                    }
                }
            }
        }
    }
}