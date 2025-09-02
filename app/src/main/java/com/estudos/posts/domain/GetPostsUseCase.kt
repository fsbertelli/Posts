package com.estudos.posts.domain

import com.estudos.posts.data.model.Post
import com.estudos.posts.data.repository.PostRepository
import com.estudos.posts.util.Result

class GetPostsUseCase (
    private val repository: PostRepository
){
    suspend operator fun invoke(): Result<List<Post>> {
        return repository.fetchPosts()
    }
}