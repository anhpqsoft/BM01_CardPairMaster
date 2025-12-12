package com.bimo.cardpairmaster.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.bimo.cardpairmaster.data.model.CardData

@Composable
fun CardGrid(
    cards: List<CardData>,
    isBlockGesture: Boolean,
    fixed: Int = 2,
    padding: Dp = 20.dp,
    margin: Dp = 8.dp,
    height: Dp = 100.dp,
    onCardClick: (CardData) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(fixed),
        modifier = Modifier.padding(padding),
        verticalArrangement = Arrangement.spacedBy(margin),
        horizontalArrangement = Arrangement.spacedBy(margin)
    ) {
        items(cards, key = { it.id }) { card ->
            MemoryCard(height = height, card = card, isBlockGesture = isBlockGesture, onClick = { onCardClick(card) })
        }
    }
}
