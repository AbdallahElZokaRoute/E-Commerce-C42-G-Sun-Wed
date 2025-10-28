package com.route.data.models

import com.google.gson.annotations.SerializedName

data class ErrorModel(
    @field:SerializedName("statusMsg")
    val statusMsg: String? = null,
    @field:SerializedName("message")
    val message: String? = null
)
