package com.example.movieapp.model

import com.example.movieapp.model.Resultpop
import com.google.gson.annotations.SerializedName

data class PopularityResponseModel(
    @SerializedName("page")
    val page: Int? = 0,
    @SerializedName("results")
    val results: List<Resultpop>? = listOf(),
    @SerializedName("total_pages")
    val totalPages: Int? = 0,
    @SerializedName("total_results")
    val totalResults: Int? = 0
)