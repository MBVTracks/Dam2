package com.example.myapplication.ui.fragments.adds.track

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.domain.usecase.track.AddTrackUseCase
import com.example.myapplication.ui.commons.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddTrackViewModel @Inject constructor(
    private val addTrackUseCase: AddTrackUseCase
) : ViewModel() {
    private val _uiState = MutableLiveData(AddTrackState())
    val uiState : LiveData<AddTrackState> get() = _uiState

    fun eventoConsumido() {
        _uiState.value = _uiState.value?.copy(event = null)
    }

    fun handleEvent(event: ListadoAddTrackEvent) {
        when(event) {
            is ListadoAddTrackEvent.AddTrack -> {
                viewModelScope.launch {
                    when(val result = addTrackUseCase.invoke(event.track)) {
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