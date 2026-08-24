package com.example.retrofiapp.domain.usecase

import com.example.retrofiapp.domain.repository.GitRepository
class RemoveFavoriteRepoUseCase(
    private val repository: GitRepository
) {
    suspend operator fun invoke(id: Long) {
        repository.removeFavorite(id)
    }
}
