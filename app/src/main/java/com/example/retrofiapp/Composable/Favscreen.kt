package com.example.retrofiapp.Composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.retrofiapp.Data.FavoriteRepositoryEntity
import com.example.retrofiapp.Model.GitEvent
import com.example.retrofiapp.Model.GitRepo

@Composable
fun FavScreen(
    favorites: List<FavoriteRepositoryEntity>,
    favoriteIds: Set<Long>,
    onEvent: (GitEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(favorites) { entity ->
            val repo = GitRepo(
                id = entity.id,
                fullName = entity.fullName,
                description = entity.description,
                stars = entity.stars,
                forks = entity.forks,
                //url = entity.url
            )
            RepoCard(
                repo = repo,
                isFavorite = favoriteIds.contains(repo.id),
                onEvent = onEvent
            )
        }
    }
}
