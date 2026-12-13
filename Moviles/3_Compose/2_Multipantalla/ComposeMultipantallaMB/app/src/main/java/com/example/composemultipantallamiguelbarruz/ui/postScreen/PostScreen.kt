package com.example.composemultipantallamiguelbarruz.ui.postScreen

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
import com.example.composemultipantallamiguelbarruz.domain.model.Post
import com.example.composemultipantallamiguelbarruz.domain.model.User

@Composable
fun PostScreen(
    userId : String,
    postsViewModel : PostsViewModel = hiltViewModel(),
){
    val uiState by postsViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        postsViewModel.handleEvent(ListadoPostsEvent.GetUserById(userId))
    }

    PostContent(
        user = uiState.user,
        posts = uiState.postList
    )
}

@Composable
fun PostContent(
    user: User?,
    posts: List<Post>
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
                        text = "Usuario",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFBB86FC),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        modifier = Modifier.wrapContentWidth(),
                        text = user?.name ?: "No name",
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
                        text = "Posts",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFBB86FC),
                        modifier = Modifier
                            .padding(top = 24.dp, bottom = 8.dp)
                    )
                }
            }

            items(posts, key = { post -> post.id!! }) { post ->
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    PostItem(post = post)
                }
            }
        }
    }
}

@Composable
fun PostItem(post: Post) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .widthIn(max = 300.dp),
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
                text = post.body ?: "Sin contenido",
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
fun PreviewPostScreen(){
    val user = User(id = 0, name = "John Doe")
    val post = Post(id = 0, body = "FTORP")

    val uiState = PostsState(user = user, postList = listOf(post))
    PostContent(
        uiState.user,
        uiState.postList
    )
}