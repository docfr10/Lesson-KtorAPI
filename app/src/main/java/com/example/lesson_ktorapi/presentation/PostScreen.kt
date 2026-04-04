package com.example.lesson_ktorapi.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PostScreen(
    viewModel: PostViewModel
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Ktor запросы") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item {
                    Button(onClick = { viewModel.getPosts() }) {
                        Text("GET")
                    }
                    Button(onClick = { viewModel.createPost() }) {
                        Text("POST")
                    }
                    Button(onClick = { viewModel.updatePost() }) {
                        Text("PUT")
                    }
                    Button(onClick = { viewModel.patchPost() }) {
                        Text("PATCH")
                    }
                    Button(onClick = { viewModel.deletePost() }) {
                        Text("DELETE")
                    }
                }
            }

            if (state.isLoading) {
                CircularProgressIndicator()
            }

            state.message?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            state.error?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
            }

            state.selectedPost?.let { post ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Результат последнего запроса",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(text = "ID: ${post.id}", modifier = Modifier.padding(top = 8.dp))
                        Text(text = "Title: ${post.title}", modifier = Modifier.padding(top = 8.dp))
                        Text(text = "Body: ${post.body}", modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }

            if (state.posts.isNotEmpty()) {
                Text(
                    text = "Первые 5 постов:",
                    style = MaterialTheme.typography.titleMedium
                )

                state.posts.take(5).forEach { post ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = post.title,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = post.body,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}