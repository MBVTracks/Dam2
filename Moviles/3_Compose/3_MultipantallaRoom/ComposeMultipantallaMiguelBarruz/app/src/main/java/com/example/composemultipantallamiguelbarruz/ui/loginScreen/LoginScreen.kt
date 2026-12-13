package com.example.composemultipantallamiguelbarruz.ui.loginScreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.composemultipantallamiguelbarruz.ui.common.BottomBar
import com.example.composemultipantallamiguelbarruz.ui.navigation.appDestinationList

@Composable
fun LoginScreen(
    navigateToArtists : () -> Unit
){
    LoginContent(onNavigateToArtist =  navigateToArtists)

}

@Composable
fun LoginContent(
    onNavigateToArtist : () -> Unit
){
    var user = rememberSaveable { mutableStateOf("") }
    var pass = rememberSaveable { mutableStateOf("") }
    val message = rememberSaveable { mutableStateOf("") }

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color.Black,
        contentColor = MaterialTheme.colorScheme.contentColorFor(Color.Black))
    { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = user.value,
                onValueChange = { userName ->
                    user.value = userName},
                label = {
                    Text(
                        text = "User:",
                        color = Color(0xFF3700B3), // Morado oscuro
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                modifier = Modifier
                    .border(
                        BorderStroke(2.dp, Color(0xFF3700B3)), // Borde morado oscuro
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFBB86FC), // Morado
                    unfocusedContainerColor = Color(0xFFBB86FC), // Morado claro
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.Gray,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )
            TextField(
                value = pass.value,
                onValueChange = { password ->
                    pass.value = password},
                label = {
                    Text(
                        text = "Password:",
                        color = Color(0xFF3700B3), // Morado oscuro
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                modifier = Modifier
                    .border(
                        BorderStroke(2.dp, Color(0xFF3700B3)), // Borde morado oscuro
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFBB86FC), // Morado
                    unfocusedContainerColor = Color(0xFFBB86FC), // Morado claro
                    focusedLabelColor = Color.White,
                    unfocusedLabelColor = Color.Gray,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                visualTransformation = PasswordVisualTransformation()
            )
            Spacer(modifier = Modifier.padding(top = 16.dp)) // Espaciado extra

            Button(
                onClick = {
                    if (user.value.equals("quevedo2dam") && pass.value.equals("2dam")) {
                        message.value = "Bienvenido"
                        onNavigateToArtist()
                    } else {
                        message.value = "Usuario o contraseña incorrecta."
                    }
                },
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .padding(vertical = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3700B3),
                    contentColor = Color(0xFFBB86FC)
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Login",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            if (message.value.isNotBlank()) {
                Text(
                    text = message.value,
                    fontSize = 16.sp,
                    color = Color.White,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
)
@Composable
fun PreviewLoginScreen(){
    LoginContent(onNavigateToArtist = {})
}