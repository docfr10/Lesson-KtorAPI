package com.example.lesson_ktorapi.presentation

import com.example.lesson_ktorapi.domain.model.Post

data class PostUiState(
    val isLoading: Boolean = false,
    val posts: List<Post> = emptyList(),
    val selectedPost: Post? = null,
    val message: String? = null,
    val error: String? = null
)