package com.example.composemultipantallamiguelbarruz.ui.usersScreen


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composemultipantallamiguelbarruz.data.remote.NetworkResult
import com.example.composemultipantallamiguelbarruz.domain.model.Post
import com.example.composemultipantallamiguelbarruz.domain.usecase.user.GetUsersUseCase
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
) : ViewModel(){

    private val _uiState: MutableStateFlow<UsersState> by lazy {
        MutableStateFlow(UsersState())
    }
    val uiState: StateFlow<UsersState> = _uiState.asStateFlow()

    fun handleEvent(event: ListadoUsersEvent){
        when(event){
            is ListadoUsersEvent.onSelectUser -> {
                viewModelScope.launch {
                    when (val result = getUsersUseCase.invoke()) {
                        is NetworkResult.Success -> {
                            val users = result.data
                            val posts = users.map { user ->
                                Post(user.id.toString())
                            }
                            _uiState.value = _uiState.value.copy(
                                userList = users,
                                postsList = posts
                            )
                        }

                        is NetworkResult.Error -> {
                            _uiState.value = _uiState.value.copy(
                                event = UiEvent.ShowSnackbar(result.message)
                            )
                        }

                        is NetworkResult.Loading -> {
                            _uiState.update {
                                it.copy(
                                    isLoading = true
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}