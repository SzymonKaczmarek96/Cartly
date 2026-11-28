package com.example.cartly.network

sealed interface NetworkResult {

    data class Success<T>(val data: T) : NetworkResult

    data class Error(val message: String) : NetworkResult
}