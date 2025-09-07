package recipeassignment.ui.utils

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.recipeassignment.R
import com.example.recipeassignment.ui.theme.TextColorSecondary
import com.example.recipeassignment.ui.theme.BackgroundColorPrimary
import com.example.recipeassignment.ui.theme.BorderColorSecondary
import recipeassignment.ui.screens.home.model.Recipe
import recipeassignment.ui.screens.recipeDetails.NativeUrlImage

@Composable
fun PopularRecipeCard(
    recipe: Recipe,
    onRecipeClick:()-> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
            .size(width = 160.dp, height = 140.dp)
            .padding(8.dp)
            .clickable{
                onRecipeClick()
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            // Background image
            /*AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(recipe.image)
                    .crossfade(true)
                    .build(),
                contentDescription = recipe.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )*/

            NativeUrlImage(
                recipe.image, modifier = Modifier
                    .fillMaxSize())


            // Gradient overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f)),
                            startY = 100f
                        )
                    )
            )

            // Texts at bottom
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(8.dp)
            ) {
                Text(
                    text = recipe.name,
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = Color.White.copy(alpha = 0.8f)
                    )
                )
                Text(
                    text = "Ready in ${recipe.timeToReady}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White.copy(alpha = 0.8f)
                    )
                )
            }
        }
    }
}


@Composable
fun RecipeCard(
    recipe: Recipe,
    modifier: Modifier = Modifier,
    onRecipeClick: (recipeId : Int) -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.fillMaxWidth()
            .size(width = 160.dp, height = 140.dp)
            .padding(8.dp),
        onClick = {onRecipeClick(recipe.id)},
        colors = CardDefaults.cardColors(
            containerColor = BackgroundColorPrimary
        ),
        border = BorderStroke(1.dp, BorderColorSecondary),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Background image

            /*AsyncImage(
                model = recipe.image,  // URL string
                contentDescription = recipe.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.weight(0.5f)
            )*/

            recipe.image?.let {
                NativeUrlImage(
                    it, modifier = Modifier
                        .weight(0.5f))
            }
            /*Image(
                painter = painterResource(id = R.drawable.image), // replace with Coil for URL
                contentDescription = recipe.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.weight(0.5f)
            )*/

            // Texts at bottom
            Column(
                modifier = Modifier.weight(1f)
                    .padding(8.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = recipe.name,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Start
                    )
                )
                Text(
                    text = "Ready in ${recipe.timeToReady}",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextColorSecondary.copy(alpha = 0.8f),
                        textAlign = TextAlign.Start
                    )
                )
            }
        }
    }
}