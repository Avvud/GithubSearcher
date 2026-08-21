package com.example.retrofiapp

import android.util.Log.e
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofiapp.Data.FavoriteRepositoryDao
import com.example.retrofiapp.Data.FavoriteRepositoryEntity
import com.example.retrofiapp.Data.GitApi
import com.example.retrofiapp.Model.GitEvent
import com.example.retrofiapp.Model.GitResponse
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface GitUiState {
    data class Success(val repo: GitResponse) : GitUiState
    data class Error(val error: HttpException) : GitUiState
    object Loading : GitUiState
}

class GitViewModel(private val dao: FavoriteRepositoryDao) : ViewModel() {
    var gitUiState: GitUiState by mutableStateOf(GitUiState.Loading)
        private set

    // Flow for favorites from the database
    val favorites: StateFlow<List<FavoriteRepositoryEntity>> = dao.getAllFavorites()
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
        searchRepo(repoName)
    }

    fun searchRepo(toString: String) {
        viewModelScope.launch {
            gitUiState = GitUiState.Loading
            gitUiState = try {
                val repolist = GitApi.retrofitService.getrepo(repoName)
                GitUiState.Success(repolist)
            } catch (e: HttpException) {
                GitUiState.Error(e)
            }
        }
    }



    fun onEvent(event: GitEvent) {
        when (event) {
            is GitEvent.SaveRepo -> {
                viewModelScope.launch {
                    val entity = FavoriteRepositoryEntity(
                        id = event.repo.id,
                        fullName = event.repo.fullName ?: "Unknown",
                        description = event.repo.description,
                        stars = event.repo.stars,
                        forks = event.repo.forks,
                        url = event.repo.url
                    )
                    dao.insertFavorite(entity)
                }
            }
            is GitEvent.DeleteRepo -> {
                viewModelScope.launch {
                    dao.deleteFavoriteById(event.repo.id)
                }
            }
            is GitEvent.RetrieveRepo -> {
                // This is actually not needed as favorites is a StateFlow
                // but we handle it if requested.
            }
        }
    }
}
