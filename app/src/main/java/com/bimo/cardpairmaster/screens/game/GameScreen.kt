package com.bimo.cardpairmaster.screens.game

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import com.bimo.cardpairmaster.MainViewModel
import com.bimo.cardpairmaster.R
import com.bimo.cardpairmaster.widgets.CardGrid
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun GameScreen(
    firebaseAnalytics: FirebaseAnalytics,
    onNavListener: () -> Unit,
    mainViewModel: MainViewModel,
) {
    val context = LocalContext.current

    LaunchedEffect(key1 = mainViewModel.category) {
        mainViewModel.initGame(context)
    }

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
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            CardGrid(
                cards = mainViewModel.cards,
                isBlockGesture = mainViewModel.isBlockGesture,
                fixed = mainViewModel.mode.fixed,
                padding = mainViewModel.mode.padding,
                margin = mainViewModel.mode.margin,
                height = mainViewModel.mode.heightBoxCardItem,
            ) { clickedCard ->
                mainViewModel.onCardClicked(clickedCard)
            }
        }
    }
}
