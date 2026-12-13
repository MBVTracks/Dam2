package com.example.composemultipantallamiguelbarruz.ui.albumScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composemultipantallamiguelbarruz.domain.model.Album
import com.example.composemultipantallamiguelbarruz.domain.model.Artist
import com.example.composemultipantallamiguelbarruz.domain.usecase.album.GetAlbumsByIdUseCase
import com.example.composemultipantallamiguelbarruz.domain.usecase.artist.GetArtistUseCase
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlbumViewModel @Inject constructor(
    private val getArtistUseCase: GetArtistUseCase,
    private val getAlbumsByIdUseCase: GetAlbumsByIdUseCase,
): ViewModel() {
    private val _uiState: MutableStateFlow<AlbumState> by lazy {
        MutableStateFlow(AlbumState())
    }
    val uiState: StateFlow<AlbumState> = _uiState.asStateFlow()

    fun handleEvent(event: ListadoAlbumEvent) {
        when (event) {
            is ListadoAlbumEvent.onSelectArtist -> {
                _uiState.update { AlbumState() }
                viewModelScope.launch {
                    try {

                        val artistDeferred = async {
                            var result: Artist? = null
                            getArtistUseCase.invoke(event.id)
                                .catch { emit(Artist()) }
                                .collect { result = it }
                            result
                        }
                        val albumsDeferred = async {
                            var result: List<Album> = emptyList()
                            getAlbumsByIdUseCase.invoke(event.id)
                                .catch { emit(emptyList()) }
                                .collect { result = it }
                            result
                        }

                        val artist = artistDeferred.await()
                        val albums = albumsDeferred.await()

                        _uiState.update {
                            it.copy(
                                artist = artist,
                                albumList = albums,
                                event = null
                            )
                        }

                    } catch (e: Exception) {
                        _uiState.update {
                            it.copy(
                                event = UiEvent.ShowSnackbar("Error: ${e.message ?: "Error desconocido"}")
                            )
                        }
                    }
                }
            }
        }
    }
}