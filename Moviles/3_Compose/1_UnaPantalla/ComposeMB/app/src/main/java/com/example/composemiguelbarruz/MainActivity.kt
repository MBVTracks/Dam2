package com.example.composemiguelbarruz

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composemiguelbarruz.ui.theme.ComposeMiguelBarruzTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

val digitalFont = FontFamily(
    Font(R.font.ds_digi)
)

@Composable
fun MainScreen() {
    ComposeMiguelBarruzTheme {
        var puntosEquipo1 by remember { mutableIntStateOf(34) }
        var puntosEquipo2 by remember { mutableIntStateOf(18) }

        var boton1 by remember { mutableStateOf("+1") }
        var boton2 by remember { mutableStateOf("+2") }
        var boton3 by remember { mutableStateOf("+3") }

        val orientation = LocalConfiguration.current.orientation

        val onCambiarFaltas = {
            boton1 = "-1"
            boton2 = "-2"
            boton3 = "-3"
        }

        val onClick1Equipo1 = { puntosEquipo1 += 1 }
        val onClick2Equipo1 = { puntosEquipo1 += 2 }
        val onClick3Equipo1 = { puntosEquipo1 += 3 }
        val onClick1Equipo2 = { puntosEquipo2 += 1 }
        val onClick2Equipo2 = { puntosEquipo2 += 2 }
        val onClick3Equipo2 = { puntosEquipo2 += 3 }

        if (orientation == Configuration.ORIENTATION_PORTRAIT) {
            MainScreenPortrait(
                puntosEquipo1 = puntosEquipo1,
                puntosEquipo2 = puntosEquipo2,
                boton1 = boton1,
                boton2 = boton2,
                boton3 = boton3,
                onClick1Equipo1 = onClick1Equipo1,
                onClick2Equipo1 = onClick2Equipo1,
                onClick3Equipo1 = onClick3Equipo1,
                onClick1Equipo2 = onClick1Equipo2,
                onClick2Equipo2 = onClick2Equipo2,
                onClick3Equipo2 = onClick3Equipo2,
                onCambiarFaltas = onCambiarFaltas
            )
        } else {
            MainScreenLanded(
                puntosEquipo1 = puntosEquipo1,
                puntosEquipo2 = puntosEquipo2,
                boton1 = boton1,
                boton2 = boton2,
                boton3 = boton3,
                onClick1Equipo1 = onClick1Equipo1,
                onClick2Equipo1 = onClick2Equipo1,
                onClick3Equipo1 = onClick3Equipo1,
                onClick1Equipo2 = onClick1Equipo2,
                onClick2Equipo2 = onClick2Equipo2,
                onClick3Equipo2 = onClick3Equipo2,
                onCambiarFaltas = onCambiarFaltas
            )
        }
    }
}

@Composable
fun MainScreenPortrait(
    modifier: Modifier = Modifier,
    puntosEquipo1: Int,
    puntosEquipo2: Int,
    boton1: String,
    boton2: String,
    boton3: String,
    onClick1Equipo1: () -> Unit,
    onClick2Equipo1: () -> Unit,
    onClick3Equipo1: () -> Unit,
    onClick1Equipo2: () -> Unit,
    onClick2Equipo2: () -> Unit,
    onClick3Equipo2: () -> Unit,
    onCambiarFaltas: () -> Unit
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Header()

            Equipos(
                onClick1Equipo1 = onClick1Equipo1,
                onClick2Equipo1 = onClick2Equipo1,
                onClick3Equipo1 = onClick3Equipo1,
                onClick1Equipo2 = onClick1Equipo2,
                onClick2Equipo2 = onClick2Equipo2,
                onClick3Equipo2 = onClick3Equipo2,
                puntosEquipo1 = puntosEquipo1,
                puntosEquipo2 = puntosEquipo2,
                boton1 = boton1,
                boton2 = boton2,
                boton3 = boton3
            )

            Faltas(
                onClick = onCambiarFaltas,
                buton1 = boton1,
                buton2 = boton2,
                buton3 = boton3
            )
        }
    }
}

@Composable
fun MainScreenLanded(
    modifier: Modifier = Modifier,
    puntosEquipo1: Int,
    puntosEquipo2: Int,
    boton1: String,
    boton2: String,
    boton3: String,
    onClick1Equipo1: () -> Unit,
    onClick2Equipo1: () -> Unit,
    onClick3Equipo1: () -> Unit,
    onClick1Equipo2: () -> Unit,
    onClick2Equipo2: () -> Unit,
    onClick3Equipo2: () -> Unit,
    onCambiarFaltas: () -> Unit
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Header()

            Equipos(
                onClick1Equipo1 = onClick1Equipo1,
                onClick2Equipo1 = onClick2Equipo1,
                onClick3Equipo1 = onClick3Equipo1,
                onClick1Equipo2 = onClick1Equipo2,
                onClick2Equipo2 = onClick2Equipo2,
                onClick3Equipo2 = onClick3Equipo2,
                puntosEquipo1 = puntosEquipo1,
                puntosEquipo2 = puntosEquipo2,
                boton1 = boton1,
                boton2 = boton2,
                boton3 = boton3
            )

            Faltas(
                onClick = onCambiarFaltas,
                buton1 = boton1,
                buton2 = boton2,
                buton3 = boton3
            )
        }
    }
}

@Composable
fun Header(modifier: Modifier = Modifier) {
    if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT){
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(
                modifier = modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                    border = BorderStroke(4.dp, Color.White),
                    modifier = modifier
                        .width(40.dp)
                        .align(Alignment.CenterVertically),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Play",
                        tint = Color.White,
                        modifier = modifier.size(40.dp)
                    )
                }
                Text(
                    text = "10:00",
                    color = Color.Red,
                    fontSize = 60.sp,
                    fontFamily = digitalFont,
                )
                Text(
                    text = "1.º",
                    fontSize = 30.sp,
                    modifier = modifier.align(Alignment.CenterVertically)
                )
            }
        }
    }else{
        Row(
            modifier = modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(
                modifier = modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                    border = BorderStroke(4.dp, Color.White),
                    modifier = modifier
                        .width(40.dp)
                        .align(Alignment.CenterVertically),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = "Play",
                        tint = Color.White,
                        modifier = modifier.size(40.dp)
                    )
                }
                Text(
                    text = "10:00",
                    color = Color.Red,
                    fontSize = 60.sp,
                    fontFamily = digitalFont,
                )
                Text(
                    text = "1.º",
                    fontSize = 30.sp,
                    modifier = modifier.align(Alignment.CenterVertically)
                )
                Button(
                    onClick = {},
                    modifier = modifier
                        .width(100.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                ) {
                    Text(
                        text = "EDITAR",
                        fontSize = 15.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun Puntos(
    onClick1: () -> Unit,
    onClick2: () -> Unit,
    onClick3: () -> Unit,
    boton1: String,
    boton2: String,
    boton3: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onClick1,
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier
                .width(40.dp),
            contentPadding = PaddingValues(0.dp) // Elimina el relleno interno del botón
        ) {
            Text(
                text = boton1,
                fontSize = 25.sp,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
        Button(
            onClick = onClick2,
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier
                .width(40.dp),
            contentPadding = PaddingValues(0.dp) // Elimina el relleno interno del botón
        ) {
            Text(
                text = boton2,
                fontSize = 25.sp,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
        Button(
            onClick = onClick3,
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            modifier = Modifier
                .width(40.dp),
            contentPadding = PaddingValues(0.dp) // Elimina el relleno interno del botón
        ) {
            Text(
                text = boton3,
                fontSize = 25.sp,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
        }
    }
}

@Composable
fun Equipos(
    onClick1Equipo1: () -> Unit,
    onClick2Equipo1: () -> Unit,
    onClick3Equipo1: () -> Unit,
    onClick1Equipo2: () -> Unit,
    onClick2Equipo2: () -> Unit,
    onClick3Equipo2: () -> Unit,
    puntosEquipo1: Int,
    puntosEquipo2: Int,
    boton1: String,
    boton2: String,
    boton3: String
){
    if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Puntos(
                    onClick1Equipo1,
                    onClick2Equipo1,
                    onClick3Equipo1,
                    boton1,
                    boton2,
                    boton3
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    text = "Equipo 1",
                    fontSize = 40.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = puntosEquipo1.toString(),
                    fontFamily = digitalFont,
                    fontSize = 80.sp,
                    color = Color.Green
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "X",
                modifier = Modifier
                    .padding(20.dp)
                    .align(Alignment.CenterVertically),
                fontSize = 40.sp
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Puntos(
                    onClick1Equipo2,
                    onClick2Equipo2,
                    onClick3Equipo2,
                    boton1,
                    boton2,
                    boton3
                )
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    text = "Equipo 2",
                    fontSize = 40.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = puntosEquipo2.toString(),
                    fontFamily = digitalFont,
                    fontSize = 80.sp,
                    textAlign = TextAlign.Center,
                    color = Color.Green
                )
            }
        }
    }else{
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column {
                Puntos(
                    onClick1Equipo1,
                    onClick2Equipo1,
                    onClick3Equipo1,
                    boton1,
                    boton2,
                    boton3
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    text = "Equipo 1",
                    fontSize = 40.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = puntosEquipo1.toString(),
                    fontFamily = digitalFont,
                    fontSize = 80.sp,
                    color = Color.Green
                )
            }
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Bottom) {
                Text(
                    text = "X",
                    modifier = Modifier
                        .padding(60.dp)
                        .align(Alignment.End),
                    fontSize = 40.sp
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    text = "Equipo 2",
                    fontSize = 40.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = puntosEquipo2.toString(),
                    fontFamily = digitalFont,
                    fontSize = 80.sp,
                    textAlign = TextAlign.Center,
                    color = Color.Green
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Puntos(
                    onClick1Equipo2,
                    onClick2Equipo2,
                    onClick3Equipo2,
                    boton1,
                    boton2,
                    boton3
                )
            }
        }
    }
}

@Composable
fun Faltas(
    onClick: () -> Unit,
    buton1: String,
    buton2: String,
    buton3: String
){
    if (LocalConfiguration.current.orientation == Configuration.ORIENTATION_PORTRAIT){
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Faltas",
                modifier = Modifier
                    .padding(20.dp)
                    .align(Alignment.CenterVertically),
                fontSize = 40.sp,
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    modifier = Modifier
                        .width(40.dp),
                    contentPadding = PaddingValues(0.dp) // Elimina el relleno interno del botón
                ) {
                    Text(
                        text = "+",
                        fontSize = 25.sp,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                }
                Text(
                    text = "0",
                    fontFamily = digitalFont,
                    fontSize = 50.sp,
                    textAlign = TextAlign.Center,
                    color = Color.Yellow
                )
                Text(
                    text = "X",
                    fontSize = 30.sp,
                    modifier = Modifier.padding(10.dp)
                )
                Text(
                    text = "0",
                    fontFamily = digitalFont,
                    fontSize = 50.sp,
                    textAlign = TextAlign.Center,
                    color = Color.Yellow
                )
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    modifier = Modifier
                        .width(40.dp),
                    contentPadding = PaddingValues(0.dp) // Elimina el relleno interno del botón
                ) {
                    Text(
                        text = "+",
                        fontSize = 25.sp,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ){
            Button(
                onClick = onClick,
                modifier = Modifier
                    .width(100.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
            ) {
                Text(
                    text = "EDITAR",
                    fontSize = 15.sp,
                    color = Color.White
                )
            }
            Button(
                onClick = {},
                modifier = Modifier
                    .width(100.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
            ) {
                Text(
                    text = "COMPARTIR",
                    fontSize = 15.sp,
                    color = Color.White
                )
            }
        }
    }else{
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Faltas",
                modifier = Modifier
                    .align(Alignment.CenterVertically),
                fontSize = 40.sp,
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {},
                modifier = Modifier
                    .width(100.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
            ) {
                Text(
                    text = "COMPARTIR",
                    fontSize = 15.sp,
                    color = Color.White
                )
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        modifier = Modifier
                            .width(40.dp),
                        contentPadding = PaddingValues(0.dp) // Elimina el relleno interno del botón
                    ) {
                        Text(
                            text = "+",
                            fontSize = 25.sp,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                    }
                    Text(
                        text = "0",
                        fontFamily = digitalFont,
                        fontSize = 50.sp,
                        textAlign = TextAlign.Center,
                        color = Color.Yellow
                    )
                    Text(
                        text = "X",
                        fontSize = 30.sp,
                        modifier = Modifier.padding(10.dp)
                    )
                    Text(
                        text = "0",
                        fontFamily = digitalFont,
                        fontSize = 50.sp,
                        textAlign = TextAlign.Center,
                        color = Color.Yellow
                    )
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        modifier = Modifier
                            .width(40.dp),
                        contentPadding = PaddingValues(0.dp) // Elimina el relleno interno del botón
                    ) {
                        Text(
                            text = "+",
                            fontSize = 25.sp,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                    }
                }
            }
            Spacer(Modifier.width(100.dp))
        }
    }
}

@Preview(showBackground = true,
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun MainScreenPortraitPrev() {
    ComposeMiguelBarruzTheme {
        MainScreen()
    }
}

@Preview(showBackground = true,
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    device = Devices.TABLET
)
@Composable
fun MainScreenLandedPrev() {
    ComposeMiguelBarruzTheme {
        MainScreen()
    }
}