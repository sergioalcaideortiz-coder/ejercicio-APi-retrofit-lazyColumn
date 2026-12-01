package com.example.aplicacionlazycolumnapilibros.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.aplicacionlazycolumnapilibros.data.remote.RetrofitClient
import com.example.aplicacionlazycolumnapilibros.ui.components.BookItemCard
import com.example.aplicacionlazycolumnapilibros.ui.state.BooksUiState
import kotlinx.coroutines.launch

@Composable
fun BookSearchScreen(modifier: Modifier = Modifier) {
    var searchQuery by remember { mutableStateOf("") }
    var uiState by remember { mutableStateOf<BooksUiState>(BooksUiState.Empty) }
    val coroutineScope = rememberCoroutineScope()

    fun searchBooks(title: String) {
        val cleanQuery = title.trim()
        if (cleanQuery.isEmpty()) return

        coroutineScope.launch {
            uiState = BooksUiState.Loading
            try {
                val response = RetrofitClient.apiService.searchBooksByTitle(cleanQuery)
                uiState = if (response.docs.isEmpty()) {
                    BooksUiState.Empty
                } else {
                    BooksUiState.Success(response.docs)
                }
            } catch (e: Exception) {
                uiState = BooksUiState.Error(
                    "No se pudo conectar con OpenLibrary. Revisa tu conexión a Internet."
                )
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Buscar libro por título") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Button(
                onClick = { searchBooks(searchQuery) },
                enabled = searchQuery.isNotBlank()
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Buscar"
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (val state = uiState) {
                is BooksUiState.Loading -> {
                    CircularProgressIndicator()
                }
                is BooksUiState.Success -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(state.books) { book ->
                            BookItemCard(book = book)
                        }
                    }
                }
                is BooksUiState.Empty -> {
                    Text(
                        text = "No se encontraron libros con ese título.",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                is BooksUiState.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}