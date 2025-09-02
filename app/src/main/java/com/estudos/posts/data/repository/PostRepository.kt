package com.estudos.posts.data.repository

import com.estudos.posts.data.model.Post
import com.estudos.posts.data.model.remote.ApiService
import com.estudos.posts.util.Result
class PostRepository(
    private val api: ApiService
) {
    suspend fun fetchPosts(): Result<List<Post>>{
        return try {
            val posts = api.getPosts()
            Result.Success(posts)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun fetchPost(id: Int) : Result<Post> {
        return try {
            val post = api.getPostById(id)
            Result.Success(post)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}