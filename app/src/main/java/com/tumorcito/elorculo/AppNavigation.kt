package com.tumorcito.elorculo

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Main.route) {
        composable(Screen.Main.route) {
            MainScreen(
                onNavigateToPausa = { navController.navigate(Screen.MomentoPausa.route) },
                onNavigateToDecididor = { type -> navController.navigate(Screen.Decididor.createRoute(type)) },
                onNavigateToCupones = { navController.navigate(Screen.Cupones.route) }
            )
        }
        composable(Screen.MomentoPausa.route) {
            MomentoPausaScreen(onBack = { navController.popBackStack() })
        }
        composable(
            route = Screen.Decididor.route,
            arguments = listOf(navArgument("type") { type = NavType.StringType })
        ) { backStackEntry ->
            val type = backStackEntry.arguments?.getString("type") ?: "general"
            DecididorScreen(type = type, onBack = { navController.popBackStack() })
        }
        composable(Screen.Cupones.route) {
            CuponesScreen(onBack = { navController.popBackStack() })
        }
    }
}
