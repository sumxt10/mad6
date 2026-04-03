package com.example.mad6.data

import com.example.mad6.model.Post
import com.example.mad6.network.ApiClient
import com.example.mad6.network.PostsApiService
import java.io.IOException
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PostsRepository(
    private val apiService: PostsApiService = ApiClient.postsApiService
) {
    fun fetchPosts(onResult: (Result<List<Post>>) -> Unit) {
        apiService.getPosts().enqueue(object : Callback<List<Post>> {
            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>) {
                if (response.isSuccessful) {
                    val posts = response.body().orEmpty()
                    onResult(Result.success(posts))
                } else {
                    onResult(
                        Result.failure(
                            IOException("Request failed with code ${response.code()} ${response.message()}")
                        )
                    )
                }
            }

            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                onResult(Result.failure(t))
            }
        })
    }
}

