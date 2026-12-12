package com.example.cartly.domain.usecase

import com.example.cartly.data.network.NetworkResult
import javax.inject.Inject

class ResendCodeUseCase @Inject constructor(){

    suspend operator fun invoke(): NetworkResult {
        return NetworkResult.Error("123")
    }
}