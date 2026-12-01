package com.example.aplicacionlazycolumnapilibros.data.remote

import com.example.aplicacionlazycolumnapilibros.data.model.OpenLibraryResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenLibraryApiService {
    @GET("search.json")
    suspend fun searchBooksByTitle(
        @Query("title") title: String,
        @Query("limit") limit: Int = 100
    ): OpenLibraryResponse
}