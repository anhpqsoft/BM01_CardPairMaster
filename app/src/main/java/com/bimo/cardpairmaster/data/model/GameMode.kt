package com.bimo.cardpairmaster.data.model

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class GameMode(
    val fixed: Int,
    val padding: Dp,
    val margin: Dp,
    val heightBoxCardItem: Dp,
    val numberOfPairs: Int
) {
    EASY(fixed = 2, padding = 20.dp, margin = 8.dp, heightBoxCardItem = 100.dp, numberOfPairs = 4),
    NORMAL(fixed = 4, padding = 10.dp, margin = 4.dp, heightBoxCardItem = 80.dp, numberOfPairs = 8),
    HARD(fixed = 6, padding = 10.dp, margin = 2.dp, heightBoxCardItem = 60.dp, numberOfPairs = 18),
}