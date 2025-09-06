package recipeassignment.ui.screens.home.model

import androidx.compose.runtime.Immutable

@Immutable
data class HomeUiState(
 val popularRecipes : List<Recipe> = emptyList(),
 val allRecipes : List<Recipe> = emptyList()
)