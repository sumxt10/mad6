package com.example.mad6

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mad6.data.PostsRepository
import com.example.mad6.model.Post
import com.example.mad6.ui.PostsAdapter
import com.example.mad6.ui.PostsUiState

class MainActivity : AppCompatActivity() {

    private val repository = PostsRepository()
    private val postsAdapter = PostsAdapter(::openPostDetail)

    private lateinit var postsRecyclerView: RecyclerView
    private lateinit var loadingProgressBar: ProgressBar
    private lateinit var errorContainer: View
    private lateinit var errorTextView: TextView
    private lateinit var postCountTextView: TextView
    private lateinit var retryButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        postsRecyclerView = findViewById(R.id.postsRecyclerView)
        loadingProgressBar = findViewById(R.id.loadingProgressBar)
        errorContainer = findViewById(R.id.errorContainer)
        errorTextView = findViewById(R.id.errorTextView)
        postCountTextView = findViewById(R.id.postCountTextView)
        retryButton = findViewById(R.id.retryButton)

        postsRecyclerView.apply {
            adapter = postsAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }

        retryButton.setOnClickListener {
            fetchPosts()
        }

        fetchPosts()
    }

    private fun fetchPosts() {
        renderState(PostsUiState.Loading)
        repository.fetchPosts { result ->
            result
                .onSuccess { posts ->
                    renderState(PostsUiState.Success(posts))
                }
                .onFailure { throwable ->
                    val message = throwable.localizedMessage ?: getString(R.string.error_loading_posts)
                    renderState(PostsUiState.Error(message))
                }
        }
    }

    private fun renderState(state: PostsUiState) {
        when (state) {
            is PostsUiState.Loading -> {
                loadingProgressBar.visibility = View.VISIBLE
                postsRecyclerView.visibility = View.GONE
                errorContainer.visibility = View.GONE
                postCountTextView.text = getString(R.string.posts_count_zero)
            }

            is PostsUiState.Success -> {
                loadingProgressBar.visibility = View.GONE
                errorContainer.visibility = View.GONE
                postsRecyclerView.visibility = View.VISIBLE
                postsAdapter.submitPosts(state.posts)
                postCountTextView.text = getString(R.string.posts_count, state.posts.size)
            }

            is PostsUiState.Error -> {
                loadingProgressBar.visibility = View.GONE
                postsRecyclerView.visibility = View.GONE
                errorContainer.visibility = View.VISIBLE
                errorTextView.text = getString(R.string.error_loading_posts_with_reason, state.message)
                postCountTextView.text = getString(R.string.posts_count_zero)
            }
        }
    }

    private fun openPostDetail(post: Post) {
        startActivity(PostDetailActivity.createIntent(this, post))
    }
}