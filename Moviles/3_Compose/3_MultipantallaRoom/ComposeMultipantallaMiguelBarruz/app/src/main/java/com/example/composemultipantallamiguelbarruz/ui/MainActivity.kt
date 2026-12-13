package com.example.composemultipantallamiguelbarruz.ui

import android.os.Bundle
import android.view.View
import android.view.ViewTreeObserver
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.composemultipantallamiguelbarruz.ui.navigation.Navigation
import com.example.composemultipantallamiguelbarruz.ui.splashScreen.SplashViewModel
import com.example.composemultipantallamiguelbarruz.ui.theme.ComposeMultipantallaMiguelBarruzTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()

        super.onCreate(savedInstanceState)

        val viewModel: SplashViewModel by viewModels()
        splashScreen.setKeepOnScreenCondition{
            !viewModel.isReady.value
        }
        enableEdgeToEdge()
        setContent {
            ComposeMultipantallaMiguelBarruzTheme {
                Navigation()
            }
        }
    }
}