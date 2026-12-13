package com.example.composemultipantallamiguelbarruz.data.remote.modelo.post

import com.example.composemultipantallamiguelbarruz.domain.model.Post

data class PostRemote(
    val body: String,
    val id: Int,
    val title: String,
    val userId: Int
)
fun PostRemote.toPost(): Post {
    return Post(
            body = body,
            id = id,
            title = title,
            userId = userId
    )
}