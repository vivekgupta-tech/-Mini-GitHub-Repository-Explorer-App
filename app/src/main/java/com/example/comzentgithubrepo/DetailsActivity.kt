package com.example.comzentgithubrepo

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.comzentgithubrepo.databinding.ActivityDetailsBinding
import com.example.comzentgithubrepo.model.Repository
import androidx.core.net.toUri

class DetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Repo object ko intent se receive karo
        val repo = intent.getParcelableExtra<Repository>("repo")

        repo?.let {
            binding.repoName.text = it.name
            binding.repoDescription.text = it.description
            binding.repoStars.text = "⭐ ${it.stars}"
            Glide.with(this).load(it.avatarUrl).into(binding.repoOwnerAvatar)

            // Open in browser
            binding.openInBrowserButton.setOnClickListener { _ ->
                val intent = Intent(Intent.ACTION_VIEW, it.htmlUrl.toUri())
                startActivity(intent)
            }
        }
    }
}