package com.example.myapplication.ui.fragments.adds.album

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.domain.usecase.album.AddAlbumUseCase
import com.example.myapplication.ui.commons.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddAlbumViewModel @Inject constructor(
    private val addAlbumUseCase: AddAlbumUseCase
) : ViewModel() {
    private val _uiState = MutableLiveData(AddAlbumState())
    val uiState : LiveData<AddAlbumState> get() = _uiState

    fun eventoConsumido() {
        _uiState.value = _uiState.value?.copy(event = null)
    }

    fun handleEvent(event: ListadoAddAlbumEvent) {
        when(event) {
            is ListadoAddAlbumEvent.AddAlbum -> {
                viewModelScope.launch {
                    when(val result = addAlbumUseCase.invoke(event.album)) {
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
        }
    }
}