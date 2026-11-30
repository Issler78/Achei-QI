package com.example.acheiqi.dtos

import com.google.gson.annotations.SerializedName

data class ItemResponse(
    @SerializedName("id")
    val id: String,

    @SerializedName("title")
    val title: String,

    @SerializedName("description")
    val description: String?,

    @SerializedName("imageUrl")
    val imageUrl: String,

    @SerializedName("location")
    val location: String,

    @SerializedName("date")
    val date: String,

    @SerializedName("category")
    val category: String,

    @SerializedName("qiUnit")
    val qiUnit: String,

    @SerializedName("finder")
    val finder: FinderResponse
)