package recipeassignment.ui.screens.home.model

sealed class HomeUiEvents {
    data class NavigateToRecipeDetails(val route: String): HomeUiEvents()
    data class NavigateToFavourite(val route: String): HomeUiEvents()
}