package com.example.composemultipantallamiguelbarruz.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.composemultipantallamiguelbarruz.ui.navigation.Navigation
import com.example.composemultipantallamiguelbarruz.ui.theme.ComposeMultipantallaMiguelBarruzTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeMultipantallaMiguelBarruzTheme {
                Navigation()
            }
        }
    }
}