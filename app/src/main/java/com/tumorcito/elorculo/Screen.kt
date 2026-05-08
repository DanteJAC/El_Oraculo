package com.tumorcito.elorculo

sealed class Screen(val route: String) {
    object Main : Screen("main")
    object MomentoPausa : Screen("momento_pausa")
    object Decididor : Screen("decididor/{type}") {
        fun createRoute(type: String) = "decididor/$type"
    }
    object Cupones : Screen("cupones")
}
