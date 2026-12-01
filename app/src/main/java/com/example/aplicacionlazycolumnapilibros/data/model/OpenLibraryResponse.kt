package com.example.aplicacionlazycolumnapilibros.data.model

import com.google.gson.annotations.SerializedName

data class OpenLibraryResponse(
    @SerializedName("start") val start: Int = 0,
    @SerializedName("num_found") val numFound: Int = 0,
    @SerializedName("docs") val docs: List<BookDocDto> = emptyList()
)