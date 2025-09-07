package recipeassignment.ui.screens.home.model

import android.app.appsearch.SearchResult
import com.recipe.data.entity.RecipeEntity

sealed class HomeUiEvents {
    data class NavigateToRecipeDetails(val route: String , val recipeId: Int): HomeUiEvents()
    data class OnSearchItemClick(val searchResult: RecipeEntity): HomeUiEvents()
}