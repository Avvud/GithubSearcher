package com.example.retrofiapp.Composable

import android.R.attr.text
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.retrofiapp.Model.GitEvent
import com.example.retrofiapp.Model.GitRepo
import androidx.core.net.toUri

@Composable
fun RepoCard(
    repo: GitRepo,
    isFavorite: Boolean,
    onEvent: (GitEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = repo.fullName ?: "Unknown",
                style = MaterialTheme.typography.headlineSmall
            )
            Text(
                text = repo.description ?: "",
                style = MaterialTheme.typography.bodySmall
            )

            val context = LocalContext.current
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick ={
                val intent = Intent(
                    Intent.ACTION_VIEW,
                    repo.url.toUri()
                )
                context.startActivity(intent)
                },
                shape = ButtonDefaults.shape,
                colors = ButtonDefaults.buttonColors(),

            ) {

                Text("Open Git Repo")
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = Color(0xFFFFD700)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${repo.stars} stars",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "${repo.forks} forks",
                    style = MaterialTheme.typography.bodyMedium,
                )
                IconButton(onClick = {
                    if (isFavorite) {
                        onEvent(GitEvent.DeleteRepo(repo))
                    } else {
                        onEvent(GitEvent.SaveRepo(repo))
                    }
                }) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                        tint = if (isFavorite) Color.Red else Color.Gray
                    )
                }
            }
        }
    }
}
