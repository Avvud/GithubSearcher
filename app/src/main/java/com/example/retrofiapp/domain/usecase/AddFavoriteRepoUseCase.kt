package com.example.retrofiapp.domain.usecase

import com.example.retrofiapp.domain.model.GitRepo
import com.example.retrofiapp.domain.repository.GitRepository
class AddFavoriteRepoUseCase(
    private val repository: GitRepository
) {
    suspend operator fun invoke(repo: GitRepo) {
        repository.addFavorite(repo)
    }
}
