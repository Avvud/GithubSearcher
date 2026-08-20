package com.example.retrofiapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.network.HttpException
import com.example.retrofiapp.Data.GitApi
import com.example.retrofiapp.Model.GitRepo
import com.example.retrofiapp.Model.GitResponse
import kotlinx.coroutines.launch
import okio.IOException

sealed interface GitUiState {
    data class Success(val repo: GitResponse) : GitUiState
    object Error : GitUiState
    object Loading : GitUiState
}


class GitViewModel : ViewModel() {
    var gitUiState: GitUiState by mutableStateOf(GitUiState.Loading)
        private set

    init {
        getrepos()
    }

    fun getrepos(){
        viewModelScope.launch {
            gitUiState = GitUiState.Loading
            gitUiState = try {
                var repolist = GitApi.retrofitService.getrepo("kotlin")
                GitUiState.Success(repolist)
            }
            catch (e: IOException){
                GitUiState.Error
            }
            catch (e: HttpException){
                GitUiState.Error
            }

        }
    }

}