package com.example.lesson_ktorapi.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CreatePostRequest(
    val userId: Int,
    val title: String,
    val body: String
)