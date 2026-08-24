package com.example.retrofiapp.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.retrofiapp.domain.model.GitRepo
import com.example.retrofiapp.presentation.GitEvent
import com.example.retrofiapp.presentation.components.RepoCard

@Composable
fun FavScreen(
    favorites: List<GitRepo>,
    favoriteIds: Set<Long>,
    onEvent: (GitEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(favorites) { repo ->
            RepoCard(
                repo = repo,
                isFavorite = favoriteIds.contains(repo.id),
                onEvent = onEvent
            )
        }
    }
}
