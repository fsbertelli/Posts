package com.estudos.posts.presentation.posts

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.estudos.posts.data.model.Post
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collect

@Composable
fun PostsScreen(
    uiStateFlow: StateFlow<PostsUiState>,                          // Fluxo de estado vindo da ViewModel.
    onRetry: () -> Unit,
    onPostClick: (Post) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by uiStateFlow.collectAsState()

    when (uiState) {
        is PostsUiState.Loading -> LoadingView()
        is PostsUiState.Error -> ErrorView(
            message = (uiState as PostsUiState.Error).message,
            onRetry = onRetry
        )
        is PostsUiState.Success -> PostsList(
            posts = (uiState as PostsUiState.Success).posts,
            onPostClick = onPostClick
        )
    }
}

@Composable
private fun PostsList(posts: List<Post>, onPostClick: (Post) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(posts) { post ->
            PostItem(post = post, onClick = onPostClick)
        }
    }
}

@Composable
fun ErrorView(message: String, onRetry: () -> Unit) {
    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Ocorreu um erro: $message")
            Spacer(Modifier.height(8.dp))
            Button(onClick = onRetry){
                Text("Tentar novamente")
            }
        }
    }
}

@Composable
fun LoadingView() {
    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}