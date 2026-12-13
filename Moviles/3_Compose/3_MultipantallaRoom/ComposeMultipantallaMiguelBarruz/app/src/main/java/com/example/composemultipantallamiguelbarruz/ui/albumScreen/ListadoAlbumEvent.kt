package com.example.composemultipantallamiguelbarruz.ui.albumScreen

import com.example.composemultipantallamiguelbarruz.ui.artistScreen.ListadoArtistEvent

interface ListadoAlbumEvent {
    class onSelectArtist(val id: Int): ListadoAlbumEvent
}