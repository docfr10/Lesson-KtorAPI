package com.example.lesson_ktorapi.domain.repository

import com.example.lesson_ktorapi.domain.model.Post
import com.example.lesson_ktorapi.domain.util.Resource

interface PostRepository {
    suspend fun getPosts(): Resource<List<Post>>
    suspend fun createPost(): Resource<Post>
    suspend fun updatePost(id: Int): Resource<Post>
    suspend fun patchPost(id: Int): Resource<Post>
    suspend fun deletePost(id: Int): Resource<String>
}