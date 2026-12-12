package com.example.cartly.domain.usecase

import com.example.cartly.domain.repository.AuthRepository
import com.example.cartly.data.network.NetworkResult
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): NetworkResult {
        return authRepository.login(email, password)
    }
}