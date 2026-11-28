package com.example.cartly.Security

interface TokenStorage {

    suspend fun saveToken(token: String, refreshToken: String)

    suspend fun getAccessToken(): String?

    suspend fun getRefreshToken(): String?
}