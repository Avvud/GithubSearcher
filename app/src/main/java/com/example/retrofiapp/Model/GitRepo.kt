package com.example.retrofiapp.Model

import com.google.gson.annotations.SerializedName


data class GitResponse(
    val items: List<GitRepo>
)

data class GitRepo(
    val id: Long, // GitHub IDs are numbers
    @SerializedName("full_name") val fullName: String?, // Example of matching field name
    val description: String?,
    @SerializedName("stargazers_count") val stars: Int,
    val forks: Int,
    //@SerializedName("html_url")val url: String

)