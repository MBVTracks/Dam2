package com.example.myapplication1miguelbarruz.ui.fragments.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.domain.usecase.album.GetAlbumsByUserUseCase
import com.example.myapplication1miguelbarruz.domain.usecase.album.GetAllAlbumsUseCase
import com.example.myapplication1miguelbarruz.domain.usecase.user.GetUserUseCase
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val getAllAlbumsUseCase: GetAllAlbumsUseCase,
    private val getAlbumsByUserUseCase: GetAlbumsByUserUseCase
) : ViewModel() {
    private val _uiState = MutableLiveData(HomeState())
    val uiState : LiveData<HomeState> get() = _uiState

    fun eventoConsumido() {
        _uiState.value = _uiState.value?.copy(event = null)
    }

    fun handleEvent(event: ListadoHomeActivityEvent) {
        when(event) {
            is ListadoHomeActivityEvent.OnSelectAlbum -> {
                viewModelScope.launch {
                    when (val result = getUserUseCase.invoke()) {
                        is NetworkResult.Success -> {
                            val user = result.data
                            _uiState.value = _uiState.value?.copy(user = user)

                            val isAdmin = user.roles?.any { it.name == "ADMIN" } == true
                            if (isAdmin) {
                                when(val result = getAllAlbumsUseCase.invoke()) {
                                    is NetworkResult.Success -> {
                                        val albumsAdmin = result.data
                                        _uiState.value = _uiState.value?.copy(albumList = albumsAdmin)
                                    }
                                    is NetworkResult.Error -> {
                                        _uiState.value = _uiState.value?.copy(
                                            event = UiEvent.ShowSnackbar(result.message))
                                    }
                                    else -> {}
                                }
                            } else {
                                when(val result = getAlbumsByUserUseCase.invoke()) {
                                    is NetworkResult.Success -> {
                                        val albumsUser = result.data
                                        _uiState.value = _uiState.value?.copy(albumList = albumsUser)
                                    }
                                    is NetworkResult.Error -> {
                                        _uiState.value = _uiState.value?.copy(
                                            event = UiEvent.ShowSnackbar(result.message))
                                    }
                                    else -> {}
                                }
                            }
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

            else -> {}
        }
    }
}