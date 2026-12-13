package com.example.composemultipantallamiguelbarruz.ui.usersScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import com.example.composemultipantallamiguelbarruz.domain.model.User

@Composable
fun UsersScreen(
    usersViewModel : UsersViewModel = hiltViewModel(),
    navigateToPost : (Int) -> Unit
){
    val uiState by usersViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit){
        usersViewModel.handleEvent(ListadoUsersEvent.onSelectUser)
    }

    UsersContent(
        users = uiState.userList,
        onNavigateToPost = navigateToPost
    )
}

@Composable
fun UsersContent(
    users: List<User>,
    onNavigateToPost : (Int) -> Unit
){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Black,
        contentColor = MaterialTheme.colorScheme.contentColorFor(Color.Black)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Text(
                text = "Usuarios",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFBB86FC),
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 16.dp, bottom = 16.dp)
            )
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(items = users, key = { user -> user.id }) { user ->
                    UserItem(
                        user = user,
                        onNavigateToPost = onNavigateToPost
                    )
                }
            }
        }
    }
}

@Composable
fun UserItem(
    user: User,
    onNavigateToPost: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .widthIn(max = 300.dp)
            .clickable { onNavigateToPost(user.id) },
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
                text = user.name ?: "No name",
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
fun PreviewUsersScreen(){
    val uiState = UsersState(listOf(User(id = 0, name = "Papi Tru")))
    UsersContent(uiState.userList, onNavigateToPost = {})
}