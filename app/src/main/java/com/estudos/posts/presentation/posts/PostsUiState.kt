package com.estudos.posts.presentation.posts

import com.estudos.posts.data.model.Post

sealed class PostsUiState {
    object Loading: PostsUiState()
    data class Success(val posts: List<Post>): PostsUiState()
    data class Error(val message: String): PostsUiState()
}