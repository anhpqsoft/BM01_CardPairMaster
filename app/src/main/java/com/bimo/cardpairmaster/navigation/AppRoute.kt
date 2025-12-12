package com.bimo.cardpairmaster.navigation

sealed class AppRoute(val route: String) {
    data object Splash : AppRoute(ScreenRoutes.SPLASH)
    data object Home : AppRoute(ScreenRoutes.HOME)
    data object Category : AppRoute(ScreenRoutes.CATEGORY)
    data object Mode : AppRoute(ScreenRoutes.MODE)
    data object Game : AppRoute(ScreenRoutes.GAME)
    data object Finish : AppRoute(ScreenRoutes.FINISH)
}