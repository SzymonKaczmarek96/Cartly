package com.example.cartly.data.network

sealed interface NetworkResult {

    data class Success<T>(val data: T) : NetworkResult

    data class Error(val message: String) : NetworkResult
}


sealed interface CreateAccountResult {

    data object Success: CreateAccountResult

    data class Error(val message: String) : CreateAccountResult

    data object EmailAlreadyExists : CreateAccountResult

    data object Unauthorized : CreateAccountResult

    data object RateLimited : CreateAccountResult

    data object ServerError : CreateAccountResult

    data object NetworkError : CreateAccountResult

    data object UnknownError : CreateAccountResult
}
