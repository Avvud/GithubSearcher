package com.example.retrofiapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.retrofiapp.domain.model.GitRepo

@Entity(tableName = "favorites")
data class FavoriteRepositoryEntity(
    @PrimaryKey
    val id: Long,
    val fullName: String?,
    val description: String?,
    val forks: Int,
    val stars: Int,
    val url: String
)

fun FavoriteRepositoryEntity.toDomain(): GitRepo {
    return GitRepo(
        id = id,
        fullName = fullName ?: "Unknown",
        description = description,
        forks = forks,
        stars = stars,
        url = url
    )
}

fun GitRepo.toEntity(): FavoriteRepositoryEntity {
    return FavoriteRepositoryEntity(
        id = id,
        fullName = fullName,
        description = description,
        forks = forks,
        stars = stars,
        url = url
    )
}
