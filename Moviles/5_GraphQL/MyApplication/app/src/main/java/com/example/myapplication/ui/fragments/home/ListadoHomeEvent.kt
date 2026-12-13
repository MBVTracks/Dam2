package com.example.myapplication.ui.fragments.home

sealed interface ListadoHomeEvent {
    object OnSelectAlbum: ListadoHomeEvent
}