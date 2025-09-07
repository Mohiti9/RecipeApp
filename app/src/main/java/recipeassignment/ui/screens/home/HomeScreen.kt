package recipeassignment.ui.screens.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import com.example.recipeassignment.R
import com.example.recipeassignment.ui.theme.BackgroundColorPrimary
import com.example.recipeassignment.ui.theme.BorderColor
import recipeassignment.navigation.Screen
import recipeassignment.ui.screens.home.model.BottomSheetState
import recipeassignment.ui.screens.home.model.HomeUiEvents
import recipeassignment.ui.screens.home.model.Recipe
import recipeassignment.ui.screens.recipeDetails.InfoCard
import recipeassignment.ui.screens.recipeDetails.NativeUrlImage
import recipeassignment.ui.utils.BottomSheet
import recipeassignment.ui.utils.CustomImageButton
import recipeassignment.ui.utils.PopularRecipeCard
import recipeassignment.ui.utils.RecipeCard


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    homeViewModel: HomeViewModel = hiltViewModel()
) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(Unit) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            homeViewModel.uiEvent.collect { events ->
                when (events) {
                    is HomeUiEvents.NavigateToRecipeDetails -> {
                        navController.navigate(Screen.RecipeDetails.createRoute(events.recipeId))
                    }

                    is HomeUiEvents.OnSearchItemClick -> {
                        homeViewModel.updateBottomSheet(BottomSheetState.SearchBottomSheet(events.searchResult))
                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    GreetingContent(scrollBehavior.state.collapsedFraction)
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    scrolledContainerColor = Color.White
                ),
                scrollBehavior = scrollBehavior
            )

        },
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
    ) { innerPadding ->

        LazyColumn(
            contentPadding = innerPadding,
            modifier = Modifier.fillMaxSize()
        ) {

            stickyHeader {
                TopBarSearchBox(
                    searchQuery = uiState.searchQuery,
                    onSearchQueryChanged = { homeViewModel.onSearchQueryChanged(it) },
                )
            }

            if (uiState.searchQuery.isEmpty()) {
                item {
                    PopularRecipe(
                        uiState.popularRecipes,
                        onRecipeClick = {
                            homeViewModel.onRecipeClick(
                                Screen.RecipeDetails.route,
                                recipeId = it
                            )
                        }
                    )
                }
                itemsIndexed(uiState.allRecipes) { index, recipe ->
                    RecipeCard(recipe) {
                        homeViewModel.onRecipeClick(Screen.RecipeDetails.route, it)
                    }
                }
            }

            itemsIndexed(uiState.searchResult) { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { homeViewModel.onSearchItemClick(item) }
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.search_start_image),
                        contentDescription = "Recipe Icon",
                        modifier = Modifier
                            .size(24.dp)
                            .padding(end = 8.dp)
                    )
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }

    when (val state = uiState.bottomSheetState) {
        is BottomSheetState.IngredientBottomSheet -> {
            BottomSheet(
                buttonText = "Get Similar Recipe",
                icon = Icons.AutoMirrored.Filled.ArrowBack,
                onButtonClick = {
                    homeViewModel.updateBottomSheet(BottomSheetState.SimilarRecipeBottomSheet(state.recipe))
                },
                onIconClick = {
                    homeViewModel.updateBottomSheet(BottomSheetState.SearchBottomSheet(state.recipe))
                },
                content = {
                    Text(text = "Similar Recipe")
                }
            )
        }

        is BottomSheetState.SearchBottomSheet -> {
            BottomSheet(
                buttonText = "Get Ingredients",
                icon = Icons.Default.Close,
                iconArrangement = Arrangement.Center,
                onButtonClick = {
                    homeViewModel.updateBottomSheet(BottomSheetState.IngredientBottomSheet(state.recipe))
                },
                onIconClick = {
                    homeViewModel.updateBottomSheet(null)
                },
                content = {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, top = 22.dp, end = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = state.recipe.title,
                            color = Color.Black,
                            style = MaterialTheme.typography.titleLarge,
                            fontSize = 24.sp,
                            modifier = Modifier,

                        )

                        CustomImageButton(
                            icon = Icons.Default.FavoriteBorder,
                            border = BorderStroke(1.dp, BorderColor)
                        ) {

                        }
                    }

                    state.recipe.image?.let {
                        NativeUrlImage(
                            it, modifier = Modifier
                                .fillMaxWidth()
                                .height(240.dp)
                                .padding(top = 22.dp)
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        InfoCard(
                            title = "ReadyIn",
                            value = state.recipe.readyInMinutes.toString() + " min"
                        )
                        InfoCard(title = "Servings", value = state.recipe.servings.toString())
                        InfoCard(
                            title = "Price/serving",
                            value = state.recipe.pricePerServing.toString() ?: "222"
                        )

                    }
                }
            )
        }

        is BottomSheetState.SimilarRecipeBottomSheet -> {
            BottomSheet(
                icon = Icons.AutoMirrored.Filled.ArrowBack,
                onIconClick = {
                    homeViewModel.updateBottomSheet(BottomSheetState.IngredientBottomSheet(state.recipe))
                },
                content = {
                    Text(text = "Search result")
                }
            )
        }

        else -> Unit
    }

}

@Composable
private fun GreetingContent(collapsedFraction: Float) {
    val isCollapsed = collapsedFraction > 0.5f

    AnimatedVisibility(visible = !isCollapsed) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = "Hey Mohit",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Start
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Discover tasty and healthy recipes",
                style = MaterialTheme.typography.titleSmall
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}


@Composable
private fun TopBarSearchBox(
    searchQuery: String,
    onSearchQueryChanged: (String) -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .background(Color.White)
            .padding(
                top = WindowInsets.statusBars.asPaddingValues()
                    .calculateTopPadding(),
                start = 16.dp,
                end = 16.dp,
                bottom = 8.dp
            )
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) {
                focusManager.clearFocus()
            }
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { onSearchQueryChanged(it) },
            placeholder = { Text("Search Any Recipe") },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Search")
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .border(1.dp, Color.Gray, RoundedCornerShape(12.dp))
                .background(Color(0xFFF2F2F2)),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFEA580C),
                unfocusedBorderColor = Color.Transparent,
                disabledBorderColor = Color.Transparent,
                focusedContainerColor = Color(0xFFFEF7F3),
                unfocusedContainerColor = Color.White
            )
        )
    }
}

@Composable
private fun PopularRecipe(popularRecipes: List<Recipe>, onRecipeClick: (recipeId: Int) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BackgroundColorPrimary)
    ) {
        if (popularRecipes.isNotEmpty()) {
            Text(
                text = "Popular Recipe",
                modifier = Modifier.padding(16.dp)
            )
        }
        LazyRow {
            itemsIndexed(popularRecipes) { index, recipe ->
                PopularRecipeCard(recipe, onRecipeClick = { onRecipeClick(recipe.id) })
            }
        }
    }
}