package com.example.myapplication.ui.fragments.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.di.IoDispatcher
import com.example.myapplication.domain.usecase.album.GetAlbumsUseCase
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
class HomeViewModel @Inject constructor(
    private val getAlbumsUseCase : GetAlbumsUseCase,
    @IoDispatcher val dispatcher: CoroutineDispatcher
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeState())
    val uiState : StateFlow<HomeState> get() = _uiState.asStateFlow()

    fun eventoConsumido() {
        _uiState.update { it.copy(event = null) }
    }

    fun handleEvent(event: ListadoHomeEvent) {
        when(event) {
            is ListadoHomeEvent.OnSelectAlbum ->
                viewModelScope.launch(dispatcher) {
                    getAlbumsUseCase.invoke().collect { result ->
                        when(result) {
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
                                    albumList = result.data,
                                    isLoading = false
                                )
                            }
                        }
                    }
                }
        }
    }
}