package com.example.acheiqi.dtos

import com.google.gson.annotations.SerializedName

data class QiUnitsResponse(
    @SerializedName("qiUnits")
    val qiUnits: List<OptionResponse>
)