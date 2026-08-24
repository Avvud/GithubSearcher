package com.example.retrofiapp.domain.model

data class GitRepo(
    val id: Long,
    val fullName: String,
    val description: String?,
    val stars: Int,
    val forks: Int,
    val url: String
)
