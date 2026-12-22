package com.example.cartly.domain.usecase

import com.example.cartly.data.network.NetworkResult
import com.example.cartly.domain.model.User
import com.example.cartly.domain.repository.AuthRepository
import javax.inject.Inject

class CreateAccountUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(user: User) : NetworkResult {
        return NetworkResult.Error("Something went wrong")
    }
}