package com.example.cartly.data.network.dto

import android.os.Parcelable
import com.squareup.moshi.JsonClass
import kotlinx.parcelize.Parcelize

@JsonClass(generateAdapter = true)
@Parcelize
data class RefreshRequest(
    val refreshToken: String
) : Parcelable
