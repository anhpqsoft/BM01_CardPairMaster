package com.bimo.cardpairmaster.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.bimo.cardpairmaster.screens.category.CategoryScreen
import com.bimo.cardpairmaster.screens.game.GameScreen
import com.bimo.cardpairmaster.screens.home.HomeScreen
import com.bimo.cardpairmaster.screens.splash.SplashScreen
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun AppNavHost(
    navHostController: NavHostController,
    firebaseAnalytics: FirebaseAnalytics,
    modifier: Modifier = Modifier,
    startDestination: String = AppRoute.Splash.route,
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
            CategoryScreen(firebaseAnalytics = firebaseAnalytics, onNavListener = { route ->
                navHostController.navigate(route)
            })
        }
        composable(
            AppRoute.Game.route,
            arguments = listOf(navArgument(ScreenRoutes.KEY_ARGS_CATEGORY) { type = NavType.StringType })
        ) {
            val category = it.arguments?.getString(ScreenRoutes.KEY_ARGS_CATEGORY) ?: ScreenRoutes.EMPTY_STRING
            GameScreen(category = category)
        }
    }

}