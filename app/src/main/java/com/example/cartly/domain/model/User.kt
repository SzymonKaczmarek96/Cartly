package com.example.cartly.domain.model

import java.util.UUID

data class User(
    val userId: UUID = UUID.randomUUID(),
    val firstName: String,
    val lastName: String,
    val email: String,
    val password: String,
    val favoriteItemIds: Set<UUID>
)