package com.example.myapplication1miguelbarruz.ui.fragments.albumDetail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.domain.usecase.album.AddAlbumUseCase
import com.example.myapplication1miguelbarruz.domain.usecase.album.DeleteAlbumUseCase
import com.example.myapplication1miguelbarruz.domain.usecase.album.EditAlbumUseCase
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlbumDetailViewModel @Inject constructor(
    private val addAlbumUseCase: AddAlbumUseCase,
    private val editAlbumUseCase: EditAlbumUseCase,
    private val deleteAlbumUseCase: DeleteAlbumUseCase
) : ViewModel(){
    private val _uiState = MutableLiveData(AlbumDetalleState())
    val uiState : LiveData<AlbumDetalleState> get() = _uiState

    fun eventoConsumido() {
        _uiState.value = _uiState.value?.copy(event = null)
    }

    fun handleEvent(event : ListadoAlbumDetalleActivityEvent) {
        when(event) {
            is ListadoAlbumDetalleActivityEvent.EditAlbum -> {
                viewModelScope.launch {
                    when(val result = editAlbumUseCase.invoke(event.id, event.name, event.price, event.genre)) {
                        is NetworkResult.Success -> {
                            _uiState.value = _uiState.value?.copy(
                                event = UiEvent.PopBackStack
                            )
                        }
                        is NetworkResult.Error -> {
                            _uiState.value = _uiState.value?.copy(
                                event = UiEvent.ShowSnackbar(result.message)
                            )
                        }

                        else -> {}
                    }
                }
            }
            is ListadoAlbumDetalleActivityEvent.DeleteAlbum -> {
                viewModelScope.launch {
                    when(val result = deleteAlbumUseCase.invoke(event.album.id!!)) {
                        is NetworkResult.Success -> {
                            _uiState.value = _uiState.value?.copy(
                                isDeleted = true,
                                event = UiEvent.PopBackStack
                            )
                        }
                        is NetworkResult.Error -> {
                            _uiState.value = _uiState.value?.copy(
                                event = UiEvent.ShowSnackbar(result.message)
                            )
                        }

                        else -> {}
                    }
                }
            }
            is ListadoAlbumDetalleActivityEvent.AddAlbum -> {
                viewModelScope.launch {
                    when(val result = addAlbumUseCase.invoke(event.name, event.genre, event.price)) {
                        is NetworkResult.Success -> {
                            _uiState.value = _uiState.value?.copy(
//                                album = Album(),
                                event = UiEvent.PopBackStack
                            )
                        }
                        is NetworkResult.Error -> {
                            _uiState.value = _uiState.value?.copy(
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