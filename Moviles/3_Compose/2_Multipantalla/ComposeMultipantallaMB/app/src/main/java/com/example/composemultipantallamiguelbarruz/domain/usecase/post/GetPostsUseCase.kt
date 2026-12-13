package com.example.composemultipantallamiguelbarruz.domain.usecase.post

import com.example.composemultipantallamiguelbarruz.data.remote.repository.PostRepository
import javax.inject.Inject

class GetPostsUseCase @Inject constructor(
    private val postRepository: PostRepository
) {
    suspend operator fun invoke() = postRepository.fetchPosts()
}