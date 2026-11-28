package com.example.cartly.domain.repository

import com.example.cartly.network.NetworkResult

interface AuthRepository {

    suspend fun login(
        email: String,
        password: String,
    ): NetworkResult

    suspend fun authorize(): NetworkResult

    suspend fun refresh(): NetworkResult
}