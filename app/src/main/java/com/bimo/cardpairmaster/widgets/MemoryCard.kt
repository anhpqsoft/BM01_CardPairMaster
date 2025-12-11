package com.bimo.cardpairmaster.widgets

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.bimo.cardpairmaster.R
import com.bimo.cardpairmaster.data.model.CardData

@Composable
fun MemoryCard(card: CardData, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .clickable(enabled = !card.isMatched) { onClick() }
            .padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .height(140.dp)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (card.isFaceUp || card.isMatched) {
                Image(
                    painter = painterResource(id = card.value),
                    contentDescription = "Card ${card.id}",
                    contentScale = ContentScale.Crop,
                )
            } else {
                Image(
                    painter = painterResource(id = R.drawable.card_default),
                    contentDescription = "Card Back",
                    contentScale = ContentScale.Crop,
                )
            }
        }
    }
}