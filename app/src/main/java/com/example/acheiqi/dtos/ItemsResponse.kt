package com.example.acheiqi.dtos

import com.google.gson.annotations.SerializedName

data class ItemsResponse(
    @SerializedName("items")
    val items: List<ItemResponse>
)