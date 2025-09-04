package com.example.movieapp.model

import com.google.gson.annotations.SerializedName

data class TopResponseModel(
    @SerializedName("page")
    val page: Int? = 0,
    @SerializedName("results")
    val results: List<Resulttop>? = listOf(),
    @SerializedName("total_pages")
    val totalPages: Int? = 0,
    @SerializedName("total_results")
    val totalResults: Int? = 0
)