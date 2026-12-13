package com.example.myapplication1miguelbarruz.ui.fragments.home

sealed interface ListadoHomeActivityEvent {
    object OnSelectAlbum: ListadoHomeActivityEvent
    object OnSelectAdminAlbum : ListadoHomeActivityEvent
    object OnSelectUserAlbum : ListadoHomeActivityEvent
}