package com.example.cartly.domain.repository

import com.example.cartly.data.network.CreateAccountResult
import com.example.cartly.data.network.NetworkResult

interface AuthRepository {

    suspend fun login(
        email: String,
        password: String,
    ): NetworkResult

    suspend fun authorize(): NetworkResult

    suspend fun refresh(): NetworkResult

    suspend fun verifyCode(code: String): NetworkResult

    suspend fun resendCode(): NetworkResult

    suspend fun createAccount(): CreateAccountResult
}