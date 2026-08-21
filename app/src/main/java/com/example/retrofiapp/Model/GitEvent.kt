package com.example.retrofiapp.Model

sealed interface GitEvent {
    data class SaveRepo(val repo: GitRepo): GitEvent
    data class DeleteRepo(val repo: GitRepo): GitEvent

    data object RetrieveRepo : GitEvent

}