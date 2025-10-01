package com.example.comzentgithubrepo.adapter


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.comzentgithubrepo.databinding.ItemrepobindingBinding
import com.example.comzentgithubrepo.model.Repository

class RepoAdapter(private val onClick: (Repository) -> Unit) :
    ListAdapter<Repository, RepoAdapter.RepoViewHolder>(DiffCallback) {

    object DiffCallback : DiffUtil.ItemCallback<Repository>() {
        override fun areItemsTheSame(oldItem: Repository, newItem: Repository) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Repository, newItem: Repository) = oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepoViewHolder {
        val binding = ItemrepobindingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RepoViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: RepoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class RepoViewHolder( val binding: ItemrepobindingBinding, val onClick: (Repository) -> Unit) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(repo: Repository) {
            binding.nameTv.text = repo.name
            binding.descTv.text = repo.description
            binding.starsTv.text = "★ ${repo.stars}"
            Glide.with(binding.avatar).load(repo.avatarUrl).into(binding.avatar)
            binding.root.setOnClickListener { onClick(repo) }
        }
    }
}

