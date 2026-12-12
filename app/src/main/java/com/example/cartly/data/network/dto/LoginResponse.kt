package com.example.cartly.data.network.dto

import android.os.Parcelable
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

@JsonClass(generateAdapter = true)
@Parcelize
data class LoginResponse(
    @Json(name = "token")
    val token: String,
    @Json(name = "refresh_token")
    val refreshToken: String
) : Parcelable
