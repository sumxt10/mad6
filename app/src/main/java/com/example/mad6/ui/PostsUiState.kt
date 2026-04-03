package com.example.mad6.ui

import com.example.mad6.model.Post

sealed class PostsUiState {
    data object Loading : PostsUiState()
    data class Success(val posts: List<Post>) : PostsUiState()
    data class Error(val message: String) : PostsUiState()
}

