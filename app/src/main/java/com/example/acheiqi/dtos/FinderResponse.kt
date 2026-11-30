package com.example.acheiqi.dtos

import com.google.gson.annotations.SerializedName

data class FinderResponse(
    @SerializedName("name")
    val name: String,

    @SerializedName("phone")
    val phone: String,

    @SerializedName("qiAffiliation")
    val qiAffiliation: String
)
