package com.example.retrofiapp.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.retrofiapp.domain.model.GitRepo
import com.example.retrofiapp.presentation.GitEvent
import com.example.retrofiapp.presentation.GitUiState
import com.example.retrofiapp.presentation.GitViewModel
import com.example.retrofiapp.presentation.components.RepoCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepoScreen(
    modifier: Modifier = Modifier,
    viewModel: GitViewModel = viewModel(factory = GitViewModel.Factory)
) {
    val gitUiState = viewModel.gitUiState
    val favorites by viewModel.favorites.collectAsState()
    val favoriteIds = favorites.map { it.id }.toSet()

    var showFavorites by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (showFavorites) "Favorite Repos" else "GitHub Repos") },
                actions = {
                    IconButton(onClick = { showFavorites = !showFavorites }) {
                        Icon(
                            imageVector = if (showFavorites) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Toggle Favorites",
                            tint = if (showFavorites) Color.Red else Color.Unspecified
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Surface(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            Column {
                if (!showFavorites) {
                    OutlinedTextField(
                        value = viewModel.repoName,
                        onValueChange = { viewModel.onRepoNameChange(it) },
                        label = { Text("Search Repository") },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                    )
                    Button(
                        onClick = { viewModel.searchRepo() },
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Search")
                    }
                }

                if (showFavorites) {
                    FavScreen(
                        favorites = favorites,
                        favoriteIds = favoriteIds,
                        onEvent = viewModel::onEvent,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    when (gitUiState) {
                        is GitUiState.Loading -> LoadingScreen(modifier = Modifier.fillMaxSize())
                        is GitUiState.Success -> ResultScreen(
                            repos = gitUiState.repos,
                            favoriteIds = favoriteIds,
                            onEvent = viewModel::onEvent,
                            modifier = Modifier.fillMaxSize()
                        )
                        is GitUiState.Error -> ErrorScreen(
                            message = gitUiState.message,
                            retryAction = { viewModel.searchRepo() },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorScreen(
    message: String,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.Error,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(48.dp)
        )
        Text(
            text = message,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge
        )
        Button(onClick = retryAction) {
            Text("Retry")
        }
    }
}

@Composable
fun ResultScreen(
    repos: List<GitRepo>,
    favoriteIds: Set<Long>,
    onEvent: (GitEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    if (repos.isEmpty()) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Text("No repositories found")
        }
    } else {
        LazyColumn(
            modifier = modifier,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(repos) { repo ->
                RepoCard(
                    repo = repo,
                    isFavorite = favoriteIds.contains(repo.id),
                    onEvent = onEvent
                )
            }
        }
    }
}
