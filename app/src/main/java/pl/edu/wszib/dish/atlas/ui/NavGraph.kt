package pl.edu.wszib.dish.atlas.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            DishListScreen(navController)
        }
        composable("details/{dishId}") { backStackEntry ->
            val dishId = backStackEntry.arguments?.getString("dishId")?.toIntOrNull() ?: 0
            if (dishId != 0) {
                DishDetailScreen(dishId, navController)
            }
        }
    }
}