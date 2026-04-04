package com.example.lesson_ktorapi.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UpdatePostRequest(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)