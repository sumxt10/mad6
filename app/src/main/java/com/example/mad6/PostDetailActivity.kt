package com.example.mad6

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mad6.R
import com.example.mad6.model.Post

class PostDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val detailLayoutId = resources.getIdentifier("activity_post_detail", "layout", packageName)
        if (detailLayoutId == 0) {
            finish()
            return
        }
        setContentView(detailLayoutId)

        ViewCompat.setOnApplyWindowInsetsListener(requireView("postDetailRoot")) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val postId = intent.getIntExtra(EXTRA_POST_ID, -1)
        val userId = intent.getIntExtra(EXTRA_USER_ID, -1)
        val title = intent.getStringExtra(EXTRA_TITLE).orEmpty()
        val body = intent.getStringExtra(EXTRA_BODY).orEmpty()

        requireTextView("detailMetaTextView").text = getString(R.string.post_meta, postId, userId)
        requireTextView("detailTitleTextView").text = title
        requireTextView("detailBodyTextView").text = body
    }

    private fun requireView(name: String): View {
        val id = resources.getIdentifier(name, "id", packageName)
        return findViewById(id)
    }

    private fun requireTextView(name: String): TextView {
        val id = resources.getIdentifier(name, "id", packageName)
        return findViewById(id)
    }

    companion object {
        private const val EXTRA_POST_ID = "extra_post_id"
        private const val EXTRA_USER_ID = "extra_user_id"
        private const val EXTRA_TITLE = "extra_title"
        private const val EXTRA_BODY = "extra_body"

        fun createIntent(context: Context, post: Post): Intent {
            return Intent(context, PostDetailActivity::class.java).apply {
                putExtra(EXTRA_POST_ID, post.id)
                putExtra(EXTRA_USER_ID, post.userId)
                putExtra(EXTRA_TITLE, post.title)
                putExtra(EXTRA_BODY, post.body)
            }
        }
    }
}

