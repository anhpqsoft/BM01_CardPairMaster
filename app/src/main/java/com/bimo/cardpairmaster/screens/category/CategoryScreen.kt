package com.bimo.cardpairmaster.screens.category

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.bimo.cardpairmaster.navigation.ScreenRoutes
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.logEvent

@Composable
fun CategoryScreen(
    firebaseAnalytics: FirebaseAnalytics,
    onNavListener: (String) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Select a Category")
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT) {
                    param(FirebaseAnalytics.Param.ITEM_ID, "category_animal")
                    param(FirebaseAnalytics.Param.ITEM_NAME, "Animal Category")
                    param(FirebaseAnalytics.Param.CONTENT_TYPE, "category")
                }
                val route = ScreenRoutes.createGameRoute("animal")
                onNavListener.invoke(route)
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text(text = "Animals")
        }
        Button(
            onClick = {
                firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT) {
                    param(FirebaseAnalytics.Param.ITEM_ID, "category_car")
                    param(FirebaseAnalytics.Param.ITEM_NAME, "Car Category")
                    param(FirebaseAnalytics.Param.CONTENT_TYPE, "category")
                }
                val route = ScreenRoutes.createGameRoute("car")
                onNavListener.invoke(route)
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text(text = "Cars")
        }
        Button(
            onClick = {
                firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SELECT_CONTENT) {
                    param(FirebaseAnalytics.Param.ITEM_ID, "category_moto")
                    param(FirebaseAnalytics.Param.ITEM_NAME, "Motorcycle Category")
                    param(FirebaseAnalytics.Param.CONTENT_TYPE, "category")
                }
                val route = ScreenRoutes.createGameRoute("moto")
                onNavListener.invoke(route)
            },
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text(text = "Motorcycles")
        }
    }
}