package com.bimo.cardpairmaster.screens.mode

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bimo.cardpairmaster.MainViewModel
import com.bimo.cardpairmaster.data.model.GameMode
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun ModeScreen(
    firebaseAnalytics: FirebaseAnalytics,
    onNavListener: () -> Unit,
    mainViewModel: MainViewModel,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Mode")
        Button(
            onClick = {
                mainViewModel.mode = GameMode.EASY
                onNavListener.invoke()
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Easy")
        }
        Button(
            onClick = {
                mainViewModel.mode = GameMode.NORMAL
                onNavListener.invoke()
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Normal")
        }
        Button(
            onClick = {
                mainViewModel.mode = GameMode.HARD
                onNavListener.invoke()
            },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Hard")
        }
    }
}