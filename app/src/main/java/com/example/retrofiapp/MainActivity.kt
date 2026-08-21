package com.example.retrofiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.retrofiapp.Composable.FavScreen
import com.example.retrofiapp.Composable.RepoCard
import com.example.retrofiapp.Data.AppDatabase
import com.example.retrofiapp.Model.GitEvent
import com.example.retrofiapp.Model.GitResponse
import com.example.retrofiapp.ui.theme.RetrofiappTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetrofiappTheme {
                RepoScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RepoScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val db = AppDatabase.getDatabase(context)
    val dao = db.favoriteRepositoryDao()

    val gitViewModel: GitViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return GitViewModel(dao) as T
            }
        }
    )

    val gitUiState = gitViewModel.gitUiState
    val favorites by gitViewModel.favorites.collectAsState()
    val favoriteIds = favorites.map { it.id }.toSet()

    var showFavorites by remember { mutableStateOf(value = false) }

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
            Column{
                    OutlinedTextField(
                        value = gitViewModel.repoName,
                        onValueChange = { gitViewModel.onRepoNameChange(it) },
                        label = { Text("Label") },
                        modifier=modifier.padding(horizontal = 16.dp)
                    )
                    Button(
                        onClick = {
                            gitViewModel.searchRepo(
                            )
                        },
                        modifier=modifier.padding(horizontal = 16.dp)
                    ) {
                        Text("Search")
                    }

                if (showFavorites) {
                    FavScreen(
                        favorites = favorites,
                        favoriteIds = favoriteIds,
                        onEvent = gitViewModel::onEvent,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    when (gitUiState) {
                        is GitUiState.Loading -> LoadingScreen(modifier = Modifier.fillMaxSize())
                        is GitUiState.Success -> ResultScreen(
                            repo = gitUiState.repo,
                            favoriteIds = favoriteIds,
                            onEvent = gitViewModel::onEvent,
                            modifier = Modifier.fillMaxSize()
                        )

                        is GitUiState.Error -> ErrorScreen(
                            retryAction = { gitViewModel.searchRepo() },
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
fun ErrorScreen(retryAction: () -> Unit, modifier: Modifier = Modifier) {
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
            text = "An error occurred while fetching repositories.",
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
    repo: GitResponse,
    favoriteIds: Set<Long>,
    onEvent: (GitEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    if (repo.items.isEmpty()) {
        Box(modifier = modifier, contentAlignment = Alignment.Center) {
            Text("No repositories available")
        }
    } else {
        LazyColumn(
            modifier = modifier,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(repo.items) { item ->
                RepoCard(
                    repo = item,
                    isFavorite = favoriteIds.contains(item.id),
                    onEvent = onEvent
                )
            }
        }
    }
}
