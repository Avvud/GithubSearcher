package com.example.retrofiapp.domain.repository

import com.example.retrofiapp.domain.model.GitRepo
import kotlinx.coroutines.flow.Flow

interface GitRepository {
    suspend fun searchRepositories(query: String): List<GitRepo>
    fun getFavorites(): Flow<List<GitRepo>>
    suspend fun addFavorite(repo: GitRepo)
    suspend fun removeFavorite(id: Long)
}
