package com.example.retrofiapp.data.repository

import com.example.retrofiapp.data.local.FavoriteRepositoryDao
import com.example.retrofiapp.data.local.toDomain
import com.example.retrofiapp.data.local.toEntity
import com.example.retrofiapp.data.remote.GithubApiService
import com.example.retrofiapp.data.remote.dto.toDomain
import com.example.retrofiapp.domain.model.GitRepo
import com.example.retrofiapp.domain.repository.GitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException

class GitRepositoryImpl(
    private val apiService: GithubApiService,
    private val dao: FavoriteRepositoryDao
) : GitRepository {

    override suspend fun searchRepositories(query: String): List<GitRepo> {
        return try {
            apiService.searchRepositories(query).items.map { it.toDomain() }
        } catch (e: HttpException) {
            throw Exception("Network error: ${e.code()}")
        } catch (e: IOException) {
            throw Exception("No internet connection")
        } catch (e: Exception) {
            throw Exception("An unknown error occurred")
        }
    }

    override fun getFavorites(): Flow<List<GitRepo>> {
        return dao.getAllFavorites().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addFavorite(repo: GitRepo) {
        dao.insertFavorite(repo.toEntity())
    }

    override suspend fun removeFavorite(id: Long) {
        dao.deleteFavoriteById(id)
    }
}
