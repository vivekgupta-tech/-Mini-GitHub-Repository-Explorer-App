package com.example.comzentgithubrepo.repositories

import androidx.lifecycle.LiveData
import com.example.comzentgithubrepo.dao.RepoDao
import com.example.comzentgithubrepo.model.GitHubApi
import com.example.comzentgithubrepo.model.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RepoRepository(private val api: GitHubApi, private val dao: RepoDao) {

    fun getCached(query: String): LiveData<List<Repository>> = dao.repoQuery(query)

    suspend fun searchAndCache(query: String): Result<List<Repository>> = withContext(Dispatchers.IO) {
        try {
            val response = api.searchRepositories(query)
            val entities = response.items.map { dto ->
                Repository(
                    id = dto.id,
                    name = dto.name,
                    owner = dto.owner.login,
                    avatarUrl = dto.owner.avatar_url,
                    stars = dto.stargazers_count,
                    description = dto.description,
                    htmlUrl = dto.html_url,
                    query = query
                )
            }
            dao.delete(query)
            dao.insertAll(entities)
            Result.success(entities)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
