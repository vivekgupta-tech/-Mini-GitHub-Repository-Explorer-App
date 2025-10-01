package com.example.comzentgithubrepo.model


import retrofit2.http.GET
import retrofit2.http.Query

data class SearchResponse(val items: List<RepoApiService>)
data class RepoApiService(
    val id: Long,
    val name: String,
    val description: String?,
    val stargazers_count: Int,
    val html_url: String,
    val owner: OwnerApi
)
data class OwnerApi(val login: String, val avatar_url: String)

interface GitHubApi {
    @GET("search/repositories")
    suspend fun searchRepositories(
        @Query("q") query: String,
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 30
    ): SearchResponse
}
