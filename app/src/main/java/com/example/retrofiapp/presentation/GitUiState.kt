package com.example.retrofiapp.presentation

import com.example.retrofiapp.domain.model.GitRepo

sealed interface GitUiState {
    data class Success(val repos: List<GitRepo>) : GitUiState
    data class Error(val message: String) : GitUiState
    data object Loading : GitUiState
}
