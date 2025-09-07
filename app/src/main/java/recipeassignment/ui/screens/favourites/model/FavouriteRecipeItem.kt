package recipeassignment.ui.screens.favourites.model

data class FavouriteRecipeItem(
    val id: Int,
    val title: String,
    val image: String,
    val readyInMinutes: String,
    val sourceUrl: String? = null
)