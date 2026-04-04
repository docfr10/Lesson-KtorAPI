package com.example.lesson_ktorapi.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lesson_ktorapi.data.repository.PostRepositoryImpl
import com.example.lesson_ktorapi.domain.util.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostViewModel : ViewModel() {
    private val repository = PostRepositoryImpl()

    private val _uiState = MutableStateFlow(PostUiState())
    val uiState: StateFlow<PostUiState> = _uiState.asStateFlow()

    init {
        getPosts()
    }

    fun getPosts() {
        execute(
            request = { repository.getPosts() },
            onSuccess = { posts ->
                _uiState.value = _uiState.value.copy(
                    posts = posts,
                    selectedPost = null,
                    message = "GET: загружено ${posts.size} постов",
                    error = null
                )
            }
        )
    }

    fun createPost() {
        execute(
            request = { repository.createPost() },
            onSuccess = { post ->
                _uiState.value = _uiState.value.copy(
                    selectedPost = post,
                    message = "POST: пост создан",
                    error = null
                )
            }
        )
    }

    fun updatePost() {
        execute(
            request = { repository.updatePost(id = 1) },
            onSuccess = { post ->
                _uiState.value = _uiState.value.copy(
                    selectedPost = post,
                    message = "PUT: пост полностью обновлён",
                    error = null
                )
            }
        )
    }

    fun patchPost() {
        execute(
            request = { repository.patchPost(id = 1) },
            onSuccess = { post ->
                _uiState.value = _uiState.value.copy(
                    selectedPost = post,
                    message = "PATCH: пост частично обновлён",
                    error = null
                )
            }
        )
    }

    fun deletePost() {
        execute(
            request = { repository.deletePost(id = 1) },
            onSuccess = { result ->
                _uiState.value = _uiState.value.copy(
                    selectedPost = null,
                    message = result,
                    error = null
                )
            }
        )
    }

    private fun <T> execute(
        request: suspend () -> Resource<T>,
        onSuccess: (T) -> Unit
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            when (val result = request()) {
                is Resource.Success -> {
                    onSuccess(result.data)
                    _uiState.value = _uiState.value.copy(isLoading = false)
                }

                is Resource.Error -> {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }

                Resource.Loading -> Unit
            }
        }
    }
}