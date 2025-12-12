package com.bimo.cardpairmaster.widgets

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.bimo.cardpairmaster.R
import com.bimo.cardpairmaster.data.model.CardData

@Composable
fun MemoryCard(
    card: CardData,
    isBlockGesture: Boolean,
    onClick: () -> Unit,
    height: Dp = 100.dp,
) {
    val rotation by animateFloatAsState(
        targetValue = if (card.isFaceUp || card.isMatched) 180f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = ""
    )

    val isFrontVisible = rotation > 90f

    Card(
        modifier = Modifier
            .padding(4.dp)
            .clickable(enabled = !card.isMatched && !isBlockGesture) { onClick() }
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
    ) {
        Box(
            modifier = Modifier
                .height(height)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (isFrontVisible) {
                if (card.imageUrl.isEmpty())
                    Image(
                        painter = painterResource(id = card.value),
                        contentDescription = "Card ${card.id}",
                        contentScale = ContentScale.Crop,
                    )
                else
                    AsyncImage(
                        model = card.imageUrl,
                        contentDescription = null,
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
