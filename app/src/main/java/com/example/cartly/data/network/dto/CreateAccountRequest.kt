package com.example.cartly.data.network.dto

import java.util.UUID

data class CreateAccountRequest(
    val userId: UUID,
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String,
    val favoriteItemIds: Set<UUID>
)