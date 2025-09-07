package recipeassignment.ui.screens.recipeDetails

import android.graphics.BitmapFactory
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import recipeassignment.ui.screens.recipeDetails.model.Equipment
import recipeassignment.ui.utils.CustomCircularImageWithText
import recipeassignment.ui.utils.CustomImageButton
import java.net.URL


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    navController: NavController,
    recipeId: Int,
    recipeDetailViewModel: RecipeDetailsScreenViewModel = hiltViewModel()
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    val uiState by recipeDetailViewModel.uiState.collectAsStateWithLifecycle()

   LaunchedEffect(Unit) {
       recipeDetailViewModel.loadRecipe(recipeId)
   }

    Scaffold(
        topBar = {
            LargeTopAppBar(
                title = { Text(uiState.recipeDetails?.title ?: "") },
                navigationIcon = {
                    CustomImageButton(
                        icon = Icons.AutoMirrored.Default.ArrowBack,
                        onClick = {navController.popBackStack()}
                    )
                },
                actions = {
                    CustomImageButton(
                        icon = if (recipeDetailViewModel.isRecipeFavoriteUiState.collectAsState().value) {
                            Icons.Default.Favorite       // filled heart
                        } else {
                            Icons.Default.FavoriteBorder // outlined heart
                        },
                        tint = if (recipeDetailViewModel.isRecipeFavoriteUiState.collectAsState().value) {
                            Color.Red   // marked favorite
                        } else {
                            Color.Gray  // default
                        },
                        onClick = {
                            uiState.recipeDetails?.id?.let { recipeId ->
                                recipeDetailViewModel.onFavoriteClick(recipeId)
                            }
                        }
                    )

                },
                scrollBehavior = scrollBehavior
            )
        },
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            item {
                // Header image



                /*AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(uiState.recipeDetails?.image)
                        .crossfade(true)
                        .listener(
                            onError = { request, throwable ->
                                Log.e("CoilError", "Image load failed: ${throwable.image}", )
                            },
                            onSuccess = { request, metadata ->
                                Log.d("CoilSuccess", "Image loaded successfully")
                            }
                        )
                        .build(),
                    contentDescription = uiState.recipeDetails?.title,
//                    placeholder = painterResource(R.drawable.placeholder),
                    error = painterResource(R.drawable.image),
                    contentScale = ContentScale.Crop,
                    modifier = ModifierA
                        .fillMaxWidth()
                        .height(240.dp)
                )*/

                uiState.recipeDetails?.image?.let {
                    NativeUrlImage(
                        it, modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp))
                }

                /*Image(
                    painter = painterResource(R.drawable.image),
                    contentDescription = null,

                )*/
            }

            item {
                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    InfoCard(title = "ReadyIn" , value = uiState.recipeDetails?.readyInMinutes.toString() + " min")
                    InfoCard(title = "Servings" , value = uiState.recipeDetails?.servings.toString() )
                    InfoCard(title = "Price/serving" , value = uiState.recipeDetails?.pricePerServing.toString() ?: "222")

                }
                Spacer(Modifier.height(16.dp))
            }

            item {
                Log.d("Ingredients", uiState.ingredients?.size.toString() ?: "Test")
                Text("Ingredients", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
                IngredientsLazyRow(uiState.ingredients ?: emptyList())
                Spacer(Modifier.height(16.dp))
            }

            item {
                Text("Instructions", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
                Text(
                    uiState.recipeDetails?.instructions ?: "",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(100.dp))
            }

            item {
                Log.d("EquipmentD", "${uiState.equipment?.size}" ?: "Test")
                Text("Equipment", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
                EquipmentLazyRow(uiState.equipment ?: emptyList())
                Spacer(Modifier.height(16.dp))
            }

            item {
                Text("Quick Summary", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
                Text(
                    uiState.recipeDetails?.summary ?: "",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(100.dp))
            }
        }
    }
}

@Composable
fun IngredientsLazyRow(ingredientsList : List<Equipment>) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        itemsIndexed(ingredientsList) { index , ingredient ->
            ingredient.image?.let {
                ingredient.title?.let { it1 ->
                    CustomCircularImageWithText(
                        imageRes = it,
                        label = it1
                    )
                }
            }
        }
    }

    /*BottomSheet(
        buttonText = "RAHUL",
        onButtonClick = {},
        content = {
            LazyColumnCustom(
                modifier = Modifier
                    .fillMaxWidth(),
                items = listOf(1, 2, 3,4,5,6,7,8,9,0,),
                content = { index, item ->
                    Text(text = "Number : $item")
                },
                emptyListContent = {}
            )

        }
    )*/





}


@Composable
fun EquipmentLazyRow(ingredientsList : List<Equipment>) {


    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        itemsIndexed(ingredientsList) { index , ingredient ->
            ingredient.image?.let {
                ingredient.title?.let { it1 ->
                    CustomCircularImageWithText(
                        imageRes = it,
                        label = it1
                    )
                }
            }
        }
    }
}


@Composable
fun InfoCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
    width: Dp = 120.dp,
    height: Dp = 80.dp,
    titleStyle: TextStyle = TextStyle(fontSize = 12.sp, color = Color.Gray),
    valueStyle: TextStyle = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF6600)),
    shape: androidx.compose.foundation.shape.CornerBasedShape = MaterialTheme.shapes.medium,
    elevation: Dp = 4.dp,
    backgroundColor: Color = MaterialTheme.colorScheme.surface,
    contentPadding: Dp = 8.dp
) {
    Card(
        modifier = modifier
            .width(width)
            .height(height),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(elevation)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = title, style = titleStyle)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, style = valueStyle)
        }
    }
}


@Composable
fun NativeUrlImage(url: String, modifier: Modifier = Modifier) {
    var bitmap by remember { mutableStateOf<android.graphics.Bitmap?>(null) }

    LaunchedEffect(url) {
        withContext(Dispatchers.IO) {
            try {
                val stream = URL(url).openStream()
                bitmap = BitmapFactory.decodeStream(stream)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    bitmap?.let {
        Image(
            bitmap = it.asImageBitmap(),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier
                .fillMaxWidth()
                .height(200.dp)
        )
    }
}
