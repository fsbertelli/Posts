package com.estudos.posts

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.estudos.posts.data.model.Post
import com.estudos.posts.data.model.remote.RetrofitModule
import com.estudos.posts.data.repository.PostRepository
import com.estudos.posts.domain.GetPostsUseCase
import com.estudos.posts.presentation.posts.PostsScreen
import com.estudos.posts.presentation.posts.PostsViewModel
import com.estudos.posts.presentation.posts.detail.PostDetailScreen

enum class Screen {
    LIST,
    DETAIL
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostsApp() {

    val api = remember { RetrofitModule.api }
    val repository = remember { PostRepository(api) }
    val getPostsUseCase = remember { GetPostsUseCase(repository) }
    val viewModel = remember { PostsViewModel(getPostsUseCase) }

    var currentScreen by remember { mutableStateOf(Screen.LIST) }
    var selectedPost by remember { mutableStateOf<Post?>(null) }

    MaterialTheme {
        Surface {
            when (currentScreen) {
                Screen.LIST ->
                    Scaffold(
                        topBar = { TopAppBar(title = { Text("Posts") }) }
                    ) { padding ->
                        PostsScreen(
                            uiStateFlow = viewModel.uiState,
                            onRetry = { viewModel.loadPosts() },
                            onPostClick = { post ->
                                selectedPost = post
                                currentScreen = Screen.DETAIL
                            },
                            modifier = Modifier.padding(padding)
                        )
                    }

                Screen.DETAIL -> {
                    selectedPost?.let { post ->
                        PostDetailScreen(
                            post = post,
                            onBack = { currentScreen = Screen.LIST }
                        )
                    }
                }
            }
        }
    }
}