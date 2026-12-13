package com.example.composemultipantallamiguelbarruz.ui.albumScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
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
import com.example.composemultipantallamiguelbarruz.domain.model.Artist

@Composable
fun AlbumScreen(
    artistId : Int,
    albumViewModel: AlbumViewModel = hiltViewModel(),
    navigateToAlbum: (Int) -> Unit
){
    val uiState by albumViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        albumViewModel.handleEvent(ListadoAlbumEvent.onSelectArtist(artistId))
    }

    AlbumsContent(
        artist = uiState.artist,
        albums = uiState.albumList,
        onNavigateToAlbum = navigateToAlbum
    )
}

@Composable
fun AlbumsContent(
    artist: Artist?,
    albums: List<Album>,
    onNavigateToAlbum: (Int) -> Unit
){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Black,
        contentColor = MaterialTheme.colorScheme.contentColorFor(Color.Black)
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 60.dp, bottom = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Artista",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFBB86FC),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        modifier = Modifier.wrapContentWidth(),
                        text = artist?.name ?: "No name",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3700B3)
                    )

                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    HorizontalDivider(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        thickness = 1.dp,
                        color = Color.Gray
                    )
                    Text(
                        text = "Albums",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFBB86FC),
                        modifier = Modifier
                            .padding(top = 24.dp, bottom = 8.dp)
                    )
                }
            }

            items(albums, key = { album -> album.id?: 0 }) { album ->
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    AlbumItem(
                        album = album,
                        onNavigateToAlbum = onNavigateToAlbum
                    )
                }
            }
        }
    }
}

@Composable
fun AlbumItem(
    album: Album,
    onNavigateToAlbum: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .widthIn(max = 300.dp)
            .clickable { onNavigateToAlbum(album.id ?: 0) },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFBB86FC)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = album.title?: "Sin contenido",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF3700B3)
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
)
@Composable
fun PreviewAlbumsScreen(){
    val artist = Artist(id = 0, name = "John Doe")
    val album = Album(id = 0, title = "FTORP")

    val uiState = AlbumState(artist = artist, albumList = listOf(album))
    AlbumsContent(
        uiState.artist,
        uiState.albumList,
        onNavigateToAlbum = {}
    )
}