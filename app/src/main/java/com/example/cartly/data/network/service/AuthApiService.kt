package com.example.cartly.data.network.service

import com.example.cartly.data.network.dto.AuthorizeResponse
import com.example.cartly.data.network.dto.LoginRequest
import com.example.cartly.data.network.dto.LoginResponse
import com.example.cartly.data.network.dto.RefreshRequest
import com.example.cartly.data.network.dto.VerifyRequest
import com.example.cartly.data.network.dto.VerifyResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApiService {

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("api/auth/authorize")
    suspend fun authorize(): Response<AuthorizeResponse>

    @POST("api/auth/refresh")
    suspend fun refresh(@Body request: RefreshRequest): Response<LoginResponse>

    @POST("api/auth/verify")
    suspend fun verifyCode(@Body verify: VerifyRequest): Response<VerifyResponse>
}