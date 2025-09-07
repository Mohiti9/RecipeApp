package recipeassignment.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import recipeassignment.ui.screens.favourites.FavouritesScreen
import recipeassignment.ui.screens.home.HomeScreen
import recipeassignment.ui.screens.recipeDetails.RecipeDetailScreen

@Composable
fun AppNavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.Favorites.route) {
            FavouritesScreen(navController)
        }
        composable(Screen.RecipeDetails.route) {
            RecipeDetailScreen(navController)
        }
    }
}
