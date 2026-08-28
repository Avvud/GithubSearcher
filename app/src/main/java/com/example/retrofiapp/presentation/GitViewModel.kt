package com.example.retrofiapp.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.retrofiapp.ServiceLocator
import com.example.retrofiapp.domain.model.GitRepo
import com.example.retrofiapp.domain.usecase.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GitViewModel(
    private val searchRepositoriesUseCase: SearchRepositoriesUseCase,
    getFavoriteReposUseCase: GetFavoriteReposUseCase,
    private val addFavoriteRepoUseCase: AddFavoriteRepoUseCase,
    private val removeFavoriteRepoUseCase: RemoveFavoriteRepoUseCase
) : ViewModel() {

    var gitUiState: GitUiState by mutableStateOf(GitUiState.Loading)
        private set

    val favorites: StateFlow<List<GitRepo>> = getFavoriteReposUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    var repoName by mutableStateOf("kotlin")
        private set

    fun onRepoNameChange(value: String) {
        repoName = value
    }

    init {
        searchRepo()
    }

    fun searchRepo() {
        viewModelScope.launch {
            gitUiState = GitUiState.Loading
            gitUiState = try {
                val repos = searchRepositoriesUseCase(repoName)
                GitUiState.Success(repos)
            } catch (e: Exception) {
                GitUiState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }

    fun onEvent(event: GitEvent) {
        when (event) {
            is GitEvent.SaveRepo -> {
                viewModelScope.launch {
                    addFavoriteRepoUseCase(event.repo)
                }
            }
            is GitEvent.DeleteRepo -> {
                viewModelScope.launch {
                    removeFavoriteRepoUseCase(event.repo.id)
                }
            }
            is GitEvent.RetrieveRepo -> {
                // Not needed
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val repository = ServiceLocator.gitRepository
                GitViewModel(
                    searchRepositoriesUseCase = SearchRepositoriesUseCase(repository),
                    getFavoriteReposUseCase = GetFavoriteReposUseCase(repository),
                    addFavoriteRepoUseCase = AddFavoriteRepoUseCase(repository),
                    removeFavoriteRepoUseCase = RemoveFavoriteRepoUseCase(repository)
                )
            }
        }
    }
}
