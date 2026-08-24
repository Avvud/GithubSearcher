package com.example.retrofiapp.domain.usecase

import com.example.retrofiapp.domain.model.GitRepo
import com.example.retrofiapp.domain.repository.GitRepository
import kotlinx.coroutines.flow.Flow
class GetFavoriteReposUseCase(
    private val repository: GitRepository
) {
    operator fun invoke(): Flow<List<GitRepo>> {
        return repository.getFavorites()
    }
}
