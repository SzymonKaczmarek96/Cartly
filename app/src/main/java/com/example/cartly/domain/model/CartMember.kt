package com.example.cartly.domain.model

import java.util.UUID

data class CartMember(
    val userId: UUID,
    val role: CartRole
)
