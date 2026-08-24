package com.example.retrofiapp.domain.usecase

import com.example.retrofiapp.domain.model.GitRepo
import com.example.retrofiapp.domain.repository.GitRepository
class SearchRepositoriesUseCase(
    private val repository: GitRepository
) {
    suspend operator fun invoke(query: String): List<GitRepo> {
        if (query.isBlank()) return emptyList()
        return repository.searchRepositories(query)
    }
}
