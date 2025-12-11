package com.bimo.cardpairmaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.bimo.cardpairmaster.navigation.AppNavHost
import com.bimo.cardpairmaster.ui.theme.CardPairMasterTheme
import com.google.firebase.analytics.FirebaseAnalytics

class MainActivity : ComponentActivity() {
    private lateinit var firebaseAnalytics: FirebaseAnalytics

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        firebaseAnalytics = FirebaseAnalytics.getInstance(this)

        setContent {
            CardPairMasterTheme {
                val navHostController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavHost(
                        navHostController = navHostController,
                        firebaseAnalytics = firebaseAnalytics,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
