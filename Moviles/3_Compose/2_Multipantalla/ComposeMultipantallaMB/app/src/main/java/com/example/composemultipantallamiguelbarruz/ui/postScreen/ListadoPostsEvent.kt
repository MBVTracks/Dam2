package com.example.composemultipantallamiguelbarruz.ui.postScreen

interface ListadoPostsEvent {
    class GetUserById(val id: String) : ListadoPostsEvent
    class GetPostById(val id: String) : ListadoPostsEvent
    object UiEventDone : ListadoPostsEvent
    object OnSelectPost : ListadoPostsEvent
}