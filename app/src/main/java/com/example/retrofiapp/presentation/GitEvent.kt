package com.example.retrofiapp.presentation

import com.example.retrofiapp.domain.model.GitRepo

sealed interface GitEvent {
    data class SaveRepo(val repo: GitRepo) : GitEvent
    data class DeleteRepo(val repo: GitRepo) : GitEvent
    data object RetrieveRepo : GitEvent
}
