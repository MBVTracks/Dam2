package com.example.myapplication1miguelbarruz.ui.pantallaRegister

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myapplication1miguelbarruz.R
import com.example.myapplication1miguelbarruz.databinding.RegisterActivityBinding
import com.example.myapplication1miguelbarruz.ui.commons.UiEvent
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterActivity : AppCompatActivity() { //Gestiona la iteracción con la UI.
    private lateinit var binding: RegisterActivityBinding
    private val viewModel: RegisterViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) { //Principal.
        super.onCreate(savedInstanceState)
        binding = RegisterActivityBinding.inflate(layoutInflater).apply {
            setContentView(mainDetalle)
        }

        enableEdgeToEdge()

        intent.extras?.let {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainDetalle)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
        eventos()
        observarViewModel()
    }
    private fun eventos() {
        with(binding){
            button.setOnClickListener {
                viewModel.handleEvent(
                    ListadoRegisterActivityEvent.RegisterUser(
                        username = editTextText.text.toString(),
                        password = editTextText2.text.toString(),
                        mail = editTextText3.text.toString()
                    )
                )
            }
        }
    }
    private fun observarViewModel() {
        viewModel.uiState.observe(this@RegisterActivity) { state ->
            state?.let {
                state.event?.let { event ->
                    if (event is UiEvent.PopBackStack) {
                        this@RegisterActivity.finish()
                    } else if (event is UiEvent.ShowSnackbar) {
                        Toast.makeText(this@RegisterActivity, event.message, Toast.LENGTH_SHORT)
                            .show()
                    }
                    viewModel.eventoConsumido()
                }

                if (state.event == null) {
                    with(binding) {
                        editTextText.setText(state.user.username)
                        editTextText2.setText(state.user.password)
                        editTextText3.setText(state.user.mail)
                    }
                }
            }
        }
    }
}