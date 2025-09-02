package com.estudos.posts.presentation.posts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.estudos.posts.domain.GetPostsUseCase
import com.estudos.posts.presentation.posts.PostsUiState.*
import com.estudos.posts.util.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostsViewModel(
    private val getPostsUseCase: GetPostsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<PostsUiState>(PostsUiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        loadPosts()
    }

    fun loadPosts() {
      _uiState.value = PostsUiState.Loading
      viewModelScope.launch(Dispatchers.IO) {
          val result = getPostsUseCase()
          when (result) {
              is Result.Success -> {
                  _uiState.value = PostsUiState.Success(result.data)
              }
              is Result.Error -> {
               _uiState.value = PostsUiState.Error(
                   message = result.throwable.message ?: "Unknown error"
               )
              }
          }
      }
    }

}