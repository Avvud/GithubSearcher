package com.example.retrofiapp.Data

import com.example.retrofiapp.Model.GitRepo

sealed interface GitEvent {
    data class SaveRepo(val repo: GitRepo): GitEvent
    data class DeleteRepo(val repo: GitRepo): GitEvent
}