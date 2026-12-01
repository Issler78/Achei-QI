package com.example.acheiqi.dtos

import com.google.gson.annotations.SerializedName

data class CategoriesResponse(
    @SerializedName("categories")
    val categories: List<OptionResponse>
)
