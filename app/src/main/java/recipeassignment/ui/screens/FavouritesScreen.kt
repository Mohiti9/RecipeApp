package recipeassignment.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import recipeassignment.ui.utils.RecipeCard


@Composable
fun FavouritesScreen() {

    Scaffold(
        topBar = {
            Text(text = "Favourite Recipes")
        }
    ) { paddingValues ->

        LazyColumn (
            modifier = Modifier.padding(paddingValues)
        ){
            items(10){
                RecipeCard()
            }
        }
    }
}