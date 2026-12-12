package com.example.cartly.domain.usecase

import com.example.cartly.domain.repository.AuthRepository
import com.example.cartly.data.network.NetworkResult
import kotlinx.coroutines.delay
import javax.inject.Inject

class VerifyCodeUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(code: String): NetworkResult {
//       return authRepository.verifyCode(code)
        return NetworkResult.Success("Success")
    }
}