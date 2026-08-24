package com.example.retrofiapp.data.remote.dto

import com.example.retrofiapp.domain.model.GitRepo
import com.google.gson.annotations.SerializedName

data class GitRepoDto(
    val id: Long,
    @SerializedName("full_name") val fullName: String?,
    val description: String?,
    @SerializedName("stargazers_count") val stars: Int,
    val forks: Int,
    @SerializedName("html_url") val url: String
)

fun GitRepoDto.toDomain(): GitRepo {
    return GitRepo(
        id = id,
        fullName = fullName ?: "Unknown",
        description = description,
        stars = stars,
        forks = forks,
        url = url
    )
}
