package com.bimo.cardpairmaster.screens.game

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.bimo.cardpairmaster.R
import com.bimo.cardpairmaster.data.model.CardData
import com.bimo.cardpairmaster.widgets.CardGrid
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.collections.plus

@Composable
fun GameScreen(modifier: Modifier = Modifier, category: String) {
    val cardValues = remember(category) {
        when (category) {
            "animal" -> listOf(
                R.drawable.animal_01,
                R.drawable.animal_02,
                R.drawable.animal_03,
                R.drawable.animal_04,
            )
            "car" -> listOf(
                R.drawable.animal_01,
                R.drawable.animal_02,
                R.drawable.animal_03,
                R.drawable.animal_04,
            )
            "moto" -> listOf(
                R.drawable.animal_01,
                R.drawable.animal_02,
                R.drawable.animal_03,
                R.drawable.animal_04,
            )
            else -> listOf(
                R.drawable.animal_01,
                R.drawable.animal_02,
                R.drawable.animal_03,
                R.drawable.animal_04,
            )
        }
    }

    val initialCards: MutableList<CardData> = remember(category) {
        (cardValues + cardValues)
            .shuffled()
            .map { CardData(value = it) }
            .toMutableStateList()
    }

    var cards by remember { mutableStateOf<List<CardData>>(initialCards) }
    var isBlockGesture by remember { mutableStateOf(false) }
    var flippedCards by remember { mutableStateOf<List<CardData>>(emptyList()) }
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CardGrid(cards = cards) { clickedCard ->
                if (clickedCard.isFaceUp || clickedCard.isMatched || flippedCards.size == 2 || isBlockGesture) {
                    return@CardGrid // Ignore clicks on already face-up/matched cards or when two cards are already flipped
                }

                val updatedCards = cards.toMutableList()
                val cardIndex = updatedCards.indexOfFirst { it.id == clickedCard.id }
                if (cardIndex != -1) {
                    updatedCards[cardIndex] = clickedCard.copy(isFaceUp = true)
                    cards = updatedCards.toMutableStateList()
                }

                val newFlippedCards = flippedCards + updatedCards[cardIndex]

                if (newFlippedCards.size == 2) {
                    isBlockGesture = true
                    coroutineScope.launch {
                        delay(1000L) // Show cards for 1 second

                        val first = newFlippedCards[0]
                        val second = newFlippedCards[1]

                        if (first.value == second.value) {
                            // Match found
                            val updatedCardsAfterMatch = cards.map { card: CardData ->
                                if (card.id == first.id || card.id == second.id) {
                                    card.copy(isMatched = true)
                                } else {
                                    card
                                }
                            }.toMutableStateList()
                            cards = updatedCardsAfterMatch
                        } else {
                            // No match, flip back
                            val updatedCardsAfterNoMatch = cards.map { card: CardData ->
                                if (card.id == first.id || card.id == second.id) {
                                    card.copy(isFaceUp = false)
                                } else {
                                    card
                                }
                            }.toMutableStateList()
                            cards = updatedCardsAfterNoMatch
                        }
                        isBlockGesture = false
                        flippedCards = emptyList() // Reset flipped cards
                    }
                } else {
                    flippedCards = newFlippedCards
                }
            }
        }
    }
}