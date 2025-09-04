package com.example.movieapp.model


import com.google.gson.annotations.SerializedName

data class DatesX(
    @SerializedName("maximum")
    val maximum: String? = null,
    @SerializedName("minimum")
    val minimum: String? = null
)