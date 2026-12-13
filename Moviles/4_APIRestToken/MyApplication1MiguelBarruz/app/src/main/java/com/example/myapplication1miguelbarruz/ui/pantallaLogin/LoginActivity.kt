package com.example.myapplication1miguelbarruz.ui.pantallaLogin

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication1miguelbarruz.R
import com.example.myapplication1miguelbarruz.databinding.LoginActivityBinding
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent
import com.example.myapplication1miguelbarruz.ui.pantallaHome.HomeActivity
import com.example.myapplication1miguelbarruz.ui.pantallaRegister.RegisterActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class LoginActivity : AppCompatActivity(){
    private lateinit var binding: LoginActivityBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = LoginActivityBinding.inflate(layoutInflater).apply {
            setContentView(loginActivity)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login_activity)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        eventos()
        observarViewModel()
    }
    private fun eventos() {
        with(binding){
            button2?.setOnClickListener {
                viewModel.handleEvent(
                    ListadoLoginActivityEvent.OnLogin(
                        username = editTextText4?.text.toString(),
                        password = editTextTextPassword?.text.toString()
                    )
                )
            }
            button3?.setOnClickListener {
                navigateToRegister()
            }
        }
    }
    private fun observarViewModel() {
        viewModel.uiState.observe(this@LoginActivity) { state ->
            state?.let {
                if (state.isLogged)
                    navegateToHome()
                state.event?.let { event ->
                    if (event is UiEvent.PopBackStack) {
                        this@LoginActivity.finish()
                    } else if (event is UiEvent.ShowSnackbar) {
                        Toast.makeText(this@LoginActivity, event.message, Toast.LENGTH_SHORT)
                            .show()
                    }

                    viewModel.eventoConsumido()
                }

                if (state.event == null) {
                    with(binding) {
                        editTextText4?.setText(state.user.username)
                        editTextTextPassword?.setText(state.user.password)
                    }
                }
            }
        }
    }
    private fun navigateToRegister() {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
    }
    private fun navegateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }
}