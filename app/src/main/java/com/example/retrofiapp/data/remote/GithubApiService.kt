package com.example.retrofiapp.data.remote

import com.example.retrofiapp.data.remote.dto.GitResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface GithubApiService {
    @GET("search/repositories")
    suspend fun searchRepositories(
        @Query("q") query: String
    ): GitResponseDto
}
