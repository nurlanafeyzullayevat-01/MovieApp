package com.example.movieapp.model

import com.example.movieapp.model.Dates
import com.example.movieapp.model.Resultnow
import com.google.gson.annotations.SerializedName

data class NowResponseModel(
    @SerializedName("dates")
    val dates: Dates? = Dates(),
    @SerializedName("page")
    val page: Int? = 0,
    @SerializedName("results")
    val results: List<Resultnow>? = listOf(),
    @SerializedName("total_pages")
    val totalPages: Int? = 0,
    @SerializedName("total_results")
    val totalResults: Int? = 0
)