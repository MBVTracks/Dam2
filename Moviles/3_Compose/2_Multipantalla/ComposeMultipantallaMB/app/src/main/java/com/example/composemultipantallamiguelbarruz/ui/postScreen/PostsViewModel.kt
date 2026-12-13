package com.example.composemultipantallamiguelbarruz.ui.postScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composemultipantallamiguelbarruz.data.remote.NetworkResult
import com.example.composemultipantallamiguelbarruz.domain.model.Post
import com.example.composemultipantallamiguelbarruz.domain.model.User
import com.example.composemultipantallamiguelbarruz.domain.usecase.post.GetPostsByIdUseCase
import com.example.composemultipantallamiguelbarruz.domain.usecase.user.GetUserByIdUseCase
import com.example.composemultipantallamiguelbarruz.ui.common.UiEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostsViewModel @Inject constructor(
    private val getUserByIdUseCase: GetUserByIdUseCase,
    private val getPostsByIdUseCase: GetPostsByIdUseCase,
) : ViewModel() {

    private val _uiState: MutableStateFlow<PostsState> by lazy {
        MutableStateFlow(PostsState())
    }
    val uiState: StateFlow<PostsState> = _uiState.asStateFlow()

    fun handleEvent(event: ListadoPostsEvent) {
        when(event){
            is ListadoPostsEvent.GetUserById -> {
                viewModelScope.launch {
                    val userDeferred = async {
                        getUserByIdUseCase.invoke(event.id).collect { result: NetworkResult<User> ->
                            when (result) {
                                is NetworkResult.Success -> {
                                    _uiState.update {
                                        it.copy(
                                            user = result.data,
                                            isLoading = false
                                        )
                                    }
                                }
                                is NetworkResult.Error -> {
                                    _uiState.update {
                                        it.copy(
                                            evento = UiEvent.ShowSnackbar(result.message),
                                            isLoading = false
                                        )
                                    }
                                }
                                is NetworkResult.Loading -> {
                                    _uiState.update {
                                        it.copy(isLoading = true)
                                    }
                                }
                            }
                        }
                    }

                    val postsDeferred = async {
                        getPostsByIdUseCase.invoke(event.id).collect { result: NetworkResult<List<Post>> ->
                            when (result) {
                                is NetworkResult.Success -> {
                                    _uiState.update {
                                        it.copy(
                                            postList = result.data,
                                            isLoading = false
                                        )
                                    }
                                }
                                is NetworkResult.Error -> {
                                    _uiState.update {
                                        it.copy(
                                            evento = UiEvent.ShowSnackbar(result.message),
                                            isLoading = false
                                        )
                                    }
                                }
                                is NetworkResult.Loading -> {
                                    _uiState.update {
                                        it.copy(isLoading = true)
                                    }
                                }
                            }
                        }
                    }
                    userDeferred.await()
                    postsDeferred.await()
                }
            }
        }
    }
}
