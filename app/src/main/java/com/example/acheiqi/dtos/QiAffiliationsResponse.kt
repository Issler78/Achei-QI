package com.example.acheiqi.dtos

import com.google.gson.annotations.SerializedName

data class QiAffiliationsResponse(
    @SerializedName("qiAffiliations")
    val qiAffiliations: List<OptionResponse>
)
