package com.example.acheiqi.dtos

import com.google.gson.annotations.SerializedName

data class OptionResponse(
    @SerializedName("value")
    val value: String,

    @SerializedName("label")
    val label: String
)
