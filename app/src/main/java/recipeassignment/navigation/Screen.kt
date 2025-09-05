package recipeassignment.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Favorites : Screen("favorites")

    companion object {
        val allTabs = listOf(Home, Favorites)
    }
}
