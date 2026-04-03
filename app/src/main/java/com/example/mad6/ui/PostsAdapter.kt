package com.example.mad6.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mad6.R
import com.example.mad6.model.Post

class PostsAdapter(
    private val onPostClick: (Post) -> Unit
) : RecyclerView.Adapter<PostsAdapter.PostViewHolder>() {

    private val items: MutableList<Post> = mutableListOf()

    fun submitPosts(posts: List<Post>) {
        items.clear()
        items.addAll(posts)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view, onPostClick)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class PostViewHolder(
        itemView: View,
        private val onPostClick: (Post) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {
        private val metaTextView: TextView = itemView.findViewById(R.id.postMeta)
        private val titleTextView: TextView = itemView.findViewById(R.id.postTitle)
        private val bodyTextView: TextView = itemView.findViewById(R.id.postBody)

        fun bind(post: Post) {
            metaTextView.text = itemView.context.getString(R.string.post_meta, post.id, post.userId)
            titleTextView.text = post.title
            bodyTextView.text = post.body
            itemView.setOnClickListener { onPostClick(post) }
        }
    }
}

