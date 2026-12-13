package com.example.composemultipantallamiguelbarruz.domain.usecase.post

import com.example.composemultipantallamiguelbarruz.data.remote.repository.PostRepository
import javax.inject.Inject

class GetPostsByIdUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    operator fun invoke(id: String) = postRepository.fetchPostsById(id)
}