package com.example.myapplication1miguelbarruz.ui.pantallaLogin

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication1miguelbarruz.data.TokenManager
import com.example.myapplication1miguelbarruz.data.remote.NetworkResult
import com.example.myapplication1miguelbarruz.domain.usecase.user.LoginUseCase
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val login: LoginUseCase,
    private val tokenManager: TokenManager
    ) : ViewModel(){
    private val _uiState = MutableLiveData(LoginState()) //Estado actual de la UI.
    val uiState: LiveData<LoginState> get() = _uiState

    fun eventoConsumido() {
        _uiState.value = _uiState.value?.copy(event = null)
    }
    fun handleEvent(event: ListadoLoginActivityEvent){
        when(event){
            is ListadoLoginActivityEvent.OnLogin -> {
                viewModelScope.launch {
                    when (val result = login.invoke(event.username, event.password)) {
                        is NetworkResult.Success -> {
                            tokenManager.saveToken(result.data)

                            _uiState.value = _uiState.value?.copy(
                                isLogged = true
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