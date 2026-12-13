package com.example.composemultipantallamiguelbarruz.ui.albumDetalleScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.composemultipantallamiguelbarruz.domain.model.Album

@Composable
fun AlbumDetalleScreen(
    albumId : Int,
    albumDetalleViewModel: AlbumDetalleViewModel = hiltViewModel()
){
    val uiState by albumDetalleViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        albumDetalleViewModel.handleEvent(ListadoAlbumDetalleEvent.onSelectAlbumById(albumId))
    }

    AlbumContent(
        album = uiState.album,
    )
}

@Composable
fun AlbumContent(
    album: Album?,
){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Black,
        contentColor = MaterialTheme.colorScheme.contentColorFor(Color.Black)
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Album",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFBB86FC),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Row(
            ){
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = "Name: ",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = album?.title ?: "No name",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
            }
            Row(
            ){
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = "Year: ",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = album?.year ?: "Error",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
            }
            Row(
            ){
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = "Single: ",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = album?.single ?: "None",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
            }
            Row(
            ){
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = "Gender: ",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = album?.genre ?: "None",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
            }
            Row(
            ){
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = "Label: ",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
                )
                Text(
                    modifier = Modifier.wrapContentWidth(),
                    text = album?.label ?: "No label",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3700B3)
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
fun PreviewAlbumsScreen(){
    val album = Album(
        id = 0,
        title = "John Doe",
        year = "January/01/2020",
        single = "Yandy",
        genre = "Country",
        label = "RCA"
    )

    val uiState = AlbumDetalleState(album = album)
    AlbumContent(
        uiState.album
    )
}