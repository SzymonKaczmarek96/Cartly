package com.example.cartly.data.repository

import android.util.Log
import com.example.cartly.Security.TokenStorage
import com.example.cartly.data.network.CreateAccountResult
import com.example.cartly.domain.repository.AuthRepository
import com.example.cartly.data.network.service.AuthApiService
import com.example.cartly.data.network.NetworkResult
import com.example.cartly.data.network.dto.LoginRequest
import com.example.cartly.data.network.dto.RefreshRequest
import com.example.cartly.data.network.dto.VerifyRequest
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authApiService: AuthApiService,
    private val tokenStorage: TokenStorage,
) : AuthRepository {

    override suspend fun login(
        email: String,
        password: String,
    ): NetworkResult {
        val loginRequest = LoginRequest(email, password)
        val response = try {
             authApiService.login(loginRequest)
        } catch (e: Exception) {
            Log.d("AuthRepositoryImpl", "Network error occurred: ${e.message}")
            return NetworkResult.Error("Network error occurred: ${e.message}")
        }

        if (response.isSuccessful) {
            Log.d("AuthRepositoryImpl", "Login successful")
            saveToken(response.body()?.token, response.body()?.refreshToken)
            return NetworkResult.Success(response.body())
        }
        Log.d("AuthRepositoryImpl", "Login failed")
        return NetworkResult.Error(response.errorBody()?.string() ?: "Unknown error")
    }

    override suspend fun authorize(): NetworkResult {
        val authorizeResponse = try {
            authApiService.authorize()
        } catch (e: Exception) {
            Log.d("AuthRepositoryImpl", "Network error occurred: ${e.message}")
            return NetworkResult.Error("Network error occurred: ${e.message}")
        }

        if (authorizeResponse.isSuccessful) {
            Log.d("AuthRepositoryImpl", "Authorization successful")
            return NetworkResult.Success(authorizeResponse.body())
        }
        Log.d("AuthRepositoryImpl", "Authorization failed")
        return NetworkResult.Error(authorizeResponse.errorBody()?.string() ?: "Unknown error")
    }

    override suspend fun refresh(): NetworkResult {
        val refreshToken = tokenStorage.getRefreshToken()
        if (!refreshToken.isNullOrEmpty()) {
            val refreshRequest = RefreshRequest(refreshToken)
            val response = try {
                authApiService.refresh(refreshRequest)
            } catch (e: Exception) {
                Log.d("AuthRepositoryImpl", "Network error occurred: ${e.message}")
                return NetworkResult.Error("Network error occurred: ${e.message}")
            }

            if (response.isSuccessful) {
                Log.d("AuthRepositoryImpl", "Refresh successful")
                saveToken(response.body()?.token, response.body()?.refreshToken)
                return NetworkResult.Success(response.body())
            }
        }
        Log.d("AuthRepositoryImpl", "Refresh failed")
        return NetworkResult.Error("Failed to refresh token")
    }

    override suspend fun verifyCode(code: String): NetworkResult {
        val verifyRequest = VerifyRequest(code = code)

       val response = try {
           authApiService.verifyCode(verifyRequest)
       } catch (e: Exception) {
           Log.d("AuthRepositoryImpl", "Network error occurred: ${e.message}")
           return NetworkResult.Error("Network error occurred: ${e.message}")
       }
        if(response.isSuccessful) {
            Log.d("AuthRepositoryImpl", "Code verification successful")
            return NetworkResult.Success(response.body())
        }
        Log.d("AuthRepositoryImpl", "Code verification failed")
        return NetworkResult.Error(response.errorBody()?.string() ?: "Unknown error")
    }

    override suspend fun resendCode(): NetworkResult {
        TODO("Not yet implemented")
    }

    override suspend fun createAccount(): CreateAccountResult {
        TODO("Not yet implemented")
    }

    private suspend fun saveToken(token: String?, refreshToken: String?) {
        if (!token.isNullOrEmpty() && !refreshToken.isNullOrEmpty()) {
            tokenStorage.saveToken(token, refreshToken)
        }
    }
}
