package com.example.lesson_ktorapi.data.model

import kotlinx.serialization.Serializable

@Serializable
data class PatchPostRequest(
    val title: String? = null,
    val body: String? = null
)