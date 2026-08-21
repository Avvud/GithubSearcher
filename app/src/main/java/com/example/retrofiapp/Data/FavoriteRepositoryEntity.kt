package com.example.retrofiapp.Data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FavoriteRepositoryEntity(
    @PrimaryKey
    val id: Long,

    val fullName: String,
    val description: String?,
    val forks: Int,
    val stars: Int,
    val url: String
)