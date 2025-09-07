package recipeassignment.ui.screens.home.model

sealed class HomeUiEvents {
    data class NavigateToRecipeDetails(val route: String , val recipeId: Int): HomeUiEvents()
}