package com.example.myapplication1miguelbarruz.ui.commons

sealed class UiEvent() {
    data object PopBackStack: UiEvent()
    data class Navigate(val route: String): UiEvent()
    data class ShowSnackbar(
        val message: String,
        val action: String? = null
    ): UiEvent()
}