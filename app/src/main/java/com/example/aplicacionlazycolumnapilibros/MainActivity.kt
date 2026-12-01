package com.example.aplicacionlazycolumnapilibros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.aplicacionlazycolumnapilibros.ui.screens.BookSearchScreen
import com.example.aplicacionlazycolumnapilibros.ui.theme.AplicacionLazyColumnApiLibrosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AplicacionLazyColumnApiLibrosTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BookSearchScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}