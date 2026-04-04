package com.example.lesson_ktorapi.data.repository

import com.example.lesson_ktorapi.data.model.CreatePostRequest
import com.example.lesson_ktorapi.data.model.PatchPostRequest
import com.example.lesson_ktorapi.data.model.PostDto
import com.example.lesson_ktorapi.data.model.UpdatePostRequest
import com.example.lesson_ktorapi.data.network.ApiClient
import com.example.lesson_ktorapi.domain.model.Post
import com.example.lesson_ktorapi.domain.util.Resource
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import java.io.IOException

class PostRepositoryImpl : PostRepository {
    override suspend fun getPosts(): Resource<List<Post>> = try {
        val dtoList: List<PostDto> = ApiClient.client
            .get(urlString = "${ApiClient.BASE_URL}/posts")
            .body()

        Resource.Success(data = dtoList.map { it.toDomain() })
    } catch (e: IOException) {
        Resource.Error("Ошибка сети: ${e.message}")
    } catch (e: Exception) {
        Resource.Error("Ошибка GET: ${e.message}")
    }

    override suspend fun createPost(): Resource<Post> = try {
        val request = CreatePostRequest(
            userId = 1,
            title = "Новый пост",
            body = "Пост создан через POST"
        )

        val dto: PostDto = ApiClient.client
            .post(urlString = "${ApiClient.BASE_URL}/posts") { setBody(request) }
            .body()

        Resource.Success(data = dto.toDomain())
    } catch (e: IOException) {
        Resource.Error("Ошибка сети: ${e.message}")
    } catch (e: Exception) {
        Resource.Error("Ошибка POST: ${e.message}")
    }

    override suspend fun updatePost(id: Int): Resource<Post> = try {
        val request = UpdatePostRequest(
            userId = 1,
            id = id,
            title = "Полностью обновлённый пост",
            body = "Это результат PUT-запроса"
        )

        val dto: PostDto = ApiClient.client
            .put(urlString = "${ApiClient.BASE_URL}/posts/$id") { setBody(request) }
            .body()

        Resource.Success(data = dto.toDomain())
    } catch (e: IOException) {
        Resource.Error("Ошибка сети: ${e.message}")
    } catch (e: Exception) {
        Resource.Error("Ошибка PUT: ${e.message}")
    }

    override suspend fun patchPost(id: Int): Resource<Post> = try {
        val request = PatchPostRequest(
            title = "Частично обновлённый заголовок"
        )

        val dto: PostDto = ApiClient.client
            .patch(urlString = "${ApiClient.BASE_URL}/posts/$id") {
                setBody(request)
            }
            .body()

        Resource.Success(data = dto.toDomain())
    } catch (e: IOException) {
        Resource.Error("Ошибка сети: ${e.message}")
    } catch (e: Exception) {
        Resource.Error("Ошибка PATCH: ${e.message}")
    }

    override suspend fun deletePost(id: Int): Resource<String> = try {
        val responseText = ApiClient.client
            .delete(urlString = "${ApiClient.BASE_URL}/posts/$id")
            .bodyAsText()

        Resource.Success(data = "DELETE выполнен. Ответ сервера: $responseText")
    } catch (e: IOException) {
        Resource.Error("Ошибка сети: ${e.message}")
    } catch (e: Exception) {
        Resource.Error("Ошибка DELETE: ${e.message}")
    }

    private fun PostDto.toDomain(): Post = Post(id = id, title = title, body = body)
}