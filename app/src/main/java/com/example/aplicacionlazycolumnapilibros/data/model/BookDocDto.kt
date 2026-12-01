package com.example.aplicacionlazycolumnapilibros.data.model

import com.google.gson.annotations.SerializedName
data class BookDocDto(
    @SerializedName("key") val key: String = "",
    @SerializedName("title") val title: String = "Sin título",
    @SerializedName("author_name") val authorName: List<String>? = null,
    @SerializedName("first_publish_year") val firstPublishYear: Int? = null,
    @SerializedName("edition_count") val editionCount: Int? = null,
    @SerializedName("cover_i") val coverId: Int? = null
)