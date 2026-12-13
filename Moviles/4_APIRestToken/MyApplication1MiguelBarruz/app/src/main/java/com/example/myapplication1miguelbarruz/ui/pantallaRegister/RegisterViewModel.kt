package com.example.myapplication1miguelbarruz.ui.pantallaRegister

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.domain.usecase.user.RegisterUseCase
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val register: RegisterUseCase,
) : ViewModel() {

    private val _uiState = MutableLiveData(RegisterState())
    val uiState: LiveData<RegisterState> get() = _uiState

    fun eventoConsumido() {
        _uiState.value = _uiState.value?.copy(event = null)
    }

    fun handleEvent(event: ListadoRegisterActivityEvent) {
        when (event) {
            is ListadoRegisterActivityEvent.RegisterUser -> {
                viewModelScope.launch {
                    when (val result = register.invoke(event.username, event.password, event.mail)) {
                        is NetworkResult.Success -> {
                            _uiState.value = _uiState.value?.copy(
                                isRegister = true,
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