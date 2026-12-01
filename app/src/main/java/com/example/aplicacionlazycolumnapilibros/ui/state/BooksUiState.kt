package com.example.aplicacionlazycolumnapilibros.ui.state

import com.example.aplicacionlazycolumnapilibros.data.model.BookDocDto

sealed interface BooksUiState {
    object Loading : BooksUiState
    data class Success(val books: List<BookDocDto>) : BooksUiState
    data class Error(val message: String) : BooksUiState
    object Empty : BooksUiState
}