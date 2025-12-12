package com.bimo.cardpairmaster.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.bimo.cardpairmaster.MainViewModel
import com.bimo.cardpairmaster.screens.category.CategoryScreen
import com.bimo.cardpairmaster.screens.finish.FinishScreen
import com.bimo.cardpairmaster.screens.game.GameScreen
import com.bimo.cardpairmaster.screens.home.HomeScreen
import com.bimo.cardpairmaster.screens.mode.ModeScreen
import com.bimo.cardpairmaster.screens.splash.SplashScreen
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun AppNavHost(
    navHostController: NavHostController,
    firebaseAnalytics: FirebaseAnalytics,
    modifier: Modifier = Modifier,
    startDestination: String = AppRoute.Splash.route,
    mainViewModel: MainViewModel,
) {
    NavHost(
        navController = navHostController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(AppRoute.Splash.route) {
            SplashScreen(firebaseAnalytics = firebaseAnalytics, onNavListener = {
                navHostController.navigate(AppRoute.Home.route) {
                    popUpTo(AppRoute.Splash.route) {
                        inclusive = true
                    }
                }
            })
        }
        composable(AppRoute.Home.route) {
            HomeScreen(firebaseAnalytics = firebaseAnalytics, onNavListener = { route ->
                when (route) {
                    null -> navHostController.navigate(AppRoute.Category.route)
                    else -> navHostController.navigate(route)
                }
            })
        }
        composable(AppRoute.Category.route) {
            CategoryScreen(
                firebaseAnalytics = firebaseAnalytics,
                onNavListener = {
                    navHostController.navigate(AppRoute.Mode.route)
                },
                mainViewModel = mainViewModel,
            )
        }
        composable(AppRoute.Mode.route) {
            ModeScreen(
                firebaseAnalytics = firebaseAnalytics,
                onNavListener = {
                    navHostController.navigate(AppRoute.Game.route)
                },
                mainViewModel = mainViewModel,
            )
        }
        composable(AppRoute.Game.route) {
            GameScreen(
                firebaseAnalytics = firebaseAnalytics,
                onNavListener = {
                    navHostController.navigate(AppRoute.Finish.route)
                },
                mainViewModel = mainViewModel,
            )
        }
        composable(AppRoute.Finish.route) {
            FinishScreen(
                firebaseAnalytics = firebaseAnalytics,
                onNavListener = {
                    navHostController.navigate(AppRoute.Game.route)
                },
                mainViewModel = mainViewModel,
            )
        }
    }
}