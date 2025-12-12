package com.bimo.cardpairmaster.data.model

import java.util.UUID

data class CardData(
    val id: UUID = UUID.randomUUID(),
    val value: Int,
    val imageUrl: String = "",
    var isFaceUp: Boolean = false,
    var isMatched: Boolean = false
)
