package com.example.cartly.data.network

import com.example.cartly.domain.repository.AuthRepository
import com.example.cartly.data.network.dto.LoginResponse
import jakarta.inject.Inject
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import javax.inject.Provider

class TokenAuthenticator @Inject constructor(
    private val authRepositoryProvider: Provider<AuthRepository>
) : Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        if (response.priorResponse != null) {
            return null
        }

        val authRepository = authRepositoryProvider.get()
        val result = runBlocking { authRepository.refresh() }

        return when (result) {
            is NetworkResult.Success<*> -> {
                val responseBody = result.data as? LoginResponse
                val newToken = responseBody?.token

                if (newToken != null) {
                    response.request.newBuilder()
                        .header("Authorization", "Bearer $newToken")
                        .build()
                } else {
                    null
                }
            }
            is NetworkResult.Error -> null
        }
    }
}