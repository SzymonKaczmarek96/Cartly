package com.example.cartly.network

import com.example.cartly.network.dto.AuthorizeResponse
import com.example.cartly.network.dto.LoginRequest
import com.example.cartly.network.dto.LoginResponse
import com.example.cartly.network.dto.RefreshRequest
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
}
