package com.example.retrofiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.retrofiapp.presentation.screen.RepoScreen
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
