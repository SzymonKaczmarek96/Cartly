package com.example.cartly.data.network.dto

import android.os.Parcelable
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

@JsonClass(generateAdapter = true)
@Parcelize
data class AuthorizeResponse(
    @Json(name = "message")
    val message: String,
    @Json(name = "is_authorized")
    val isAuthorized: Boolean = false
) : Parcelable
