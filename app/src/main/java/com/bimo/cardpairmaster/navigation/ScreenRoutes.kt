package com.bimo.cardpairmaster.navigation

object ScreenRoutes {
    const val SPLASH = "splash_screen"
    const val HOME = "home_screen"
    const val CATEGORY = "category_screen"
    const val GAME = "game_screen"

    fun createGameRoute(category: String) = "$GAME/$category"

    const val KEY_ARGS_CATEGORY = "category"
    const val EMPTY_STRING = ""
}