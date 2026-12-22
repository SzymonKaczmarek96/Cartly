package com.example.cartly.domain.model

import java.util.UUID
import java.time.Instant

data class CartItem(
    val id: UUID,
    val item: Item,
    val quantity: Int,
    val isPurchased: Boolean,
    val addedBy: UUID,
    val createAt: Instant,
    val updateAt: Instant,

)
