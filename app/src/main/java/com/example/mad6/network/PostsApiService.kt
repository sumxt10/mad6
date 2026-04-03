package com.example.mad6.network

import com.example.mad6.model.Post
import retrofit2.Call
import retrofit2.http.GET

interface PostsApiService {
    @GET("posts")
    fun getPosts(): Call<List<Post>>
}

