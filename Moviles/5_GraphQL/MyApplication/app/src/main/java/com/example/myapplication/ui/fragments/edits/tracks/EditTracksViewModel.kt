package com.example.myapplication.ui.fragments.edits.tracks

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.remote.NetworkResult
import com.example.myapplication.data.remote.mappers.TrackMapper
import com.example.myapplication.domain.model.Track
import com.example.myapplication.domain.usecase.track.AddTrackUseCase
import com.example.myapplication.domain.usecase.track.DeleteTrackUseCase
import com.example.myapplication.domain.usecase.track.GetTracksByAlbumIdUseCase
import com.example.myapplication.domain.usecase.track.UpdateTrackUseCase
import com.example.myapplication.ui.commons.UiEvent
import com.example.myapplication.utils.Constants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditTracksViewModel @Inject constructor(
    private val trackMapper : TrackMapper,
    private val getTrackByAlbumIdUseCase: GetTracksByAlbumIdUseCase,
    private val updateTrackUseCase: UpdateTrackUseCase,
    private val deleteTrackUseCase: DeleteTrackUseCase,
    private val addTrackUseCase : AddTrackUseCase,
) : ViewModel() {
    private var deletedTrack: Track? = null
    private val _uiState = MutableLiveData(EditTracksState())
    val uiState : LiveData<EditTracksState> get() = _uiState

    fun eventoConsumido() {
        _uiState.value = _uiState.value?.copy(event = null)
    }

    fun handleEvent(event : ListadoEditTracksEvent) {
        when(event) {
            is ListadoEditTracksEvent.OnSelectTrack -> {
                viewModelScope.launch {
                    try {
                        val result = getTrackByAlbumIdUseCase.invoke(event.albumId)
                        val track = result.firstOrNull { it.id == event.trackId }
                        _uiState.value = _uiState.value?.copy(
                            track = track,
                            isLoading = false
                        )
                    } catch (e : Exception) {
                        _uiState.value = _uiState.value?.copy(
                            isLoading = false,
                            event = UiEvent.ShowSnackbar(e.message ?: Constants.ERROR_TRACK)
                        )
                    }
                }
            } is ListadoEditTracksEvent.EditTrack -> {
                viewModelScope.launch {
                    when(val result = updateTrackUseCase.invoke(trackMapper.run {
                        event.track.toTrackDTO()
                    } )) {
                        is NetworkResult.Success -> {
                            val track = result.data
                            _uiState.value = _uiState.value?.copy(
                                track = track,
                                event = UiEvent.PopBackStack
                            )
                        } is NetworkResult.Error -> {
                        _uiState.value = _uiState.value?.copy(
                            event = UiEvent.ShowSnackbar(result.message))

                        } else -> {}
                    }
                }
            } is ListadoEditTracksEvent.DeleteTrack -> {
            viewModelScope.launch {
                val track = _uiState.value?.track
                // Guardamos el objeto completo para poder recuperarlo
                deletedTrack = track

                when (
                    val result = deleteTrackUseCase.invoke(track?.id!!)
                ) {
                    is NetworkResult.Success -> {
                        _uiState.value = _uiState.value?.copy(
                            isDeleted = true,
                            event = UiEvent.ShowSnackbar(Constants.TRACK_DELETE)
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
        } is ListadoEditTracksEvent.UndoDeleteTrack -> {
                viewModelScope.launch {
                    val track = deletedTrack

                    if(track != null) {
                        when(val result = addTrackUseCase.invoke(track)) {
                            is NetworkResult.Success -> {
                                deletedTrack = null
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
}