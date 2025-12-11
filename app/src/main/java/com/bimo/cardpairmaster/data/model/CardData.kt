package com.bimo.cardpairmaster.data.model

import java.util.UUID

data class CardData(
    val id: UUID = UUID.randomUUID(),
    val value: Int,
    var isFaceUp: Boolean = false,
    var isMatched: Boolean = false
)
