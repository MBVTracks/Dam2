package com.example.composemultipantallamiguelbarruz.ui.albumDetalleScreen

interface ListadoAlbumDetalleEvent {
    class onSelectAlbumById(val id: Int): ListadoAlbumDetalleEvent
}