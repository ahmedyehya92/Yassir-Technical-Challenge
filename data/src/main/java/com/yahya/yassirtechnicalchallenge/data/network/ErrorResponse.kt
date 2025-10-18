package com.yahya.yassirtechnicalchallenge.data.network

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ErrorResponse(
    @SerializedName("error")
    private val error: String?,
) : Serializable {
    var errors: String?
        get() =  error
        set(value) {
            ""
        }
}