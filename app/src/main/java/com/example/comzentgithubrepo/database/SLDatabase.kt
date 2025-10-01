package com.example.comzentgithubrepo.database

import android.content.Context
import androidx.room.Room
import com.example.comzentgithubrepo.model.GitHubApi
import com.example.comzentgithubrepo.repositories.RepoRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SLDatabase {
    @Volatile
    private var database: RepoDatabase? = null
    private var api: GitHubApi? = null

    fun provideDatabase(context: Context): RepoDatabase {
        return database ?: synchronized(this) {
            database ?: Room.databaseBuilder(
                context.applicationContext,
                RepoDatabase::class.java,
                "repo.db"
            )
                //.fallbackToDestructiveMigration() // uncomment if needing destructive migration
                .build().also { database = it }
        }
    }

    fun provideApi(): GitHubApi {
        return api ?: synchronized(this) {
            api ?: run {
                val logging = HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
                val client = OkHttpClient.Builder().addInterceptor(logging).build()
                val retrofit = Retrofit.Builder()
                    .baseUrl("https://api.github.com/")
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                retrofit.create(GitHubApi::class.java).also { api = it }
            }
        }
    }

    fun provideRepository(context: Context): RepoRepository {
        val db = provideDatabase(context)
        return RepoRepository(provideApi(), db.repoDao())
    }
}
