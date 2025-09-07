package recipeassignment.ui.screens.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import recipeassignment.navigation.Screen
import recipeassignment.ui.screens.home.model.Recipe
import recipeassignment.ui.utils.PopularRecipeCard
import recipeassignment.ui.utils.RecipeCard
import recipeassignment.ui.screens.home.HomeViewModel
import recipeassignment.ui.screens.home.model.HomeUiEvents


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
            homeViewModel.uiEvent.collect {events ->
                when(events){
                    is HomeUiEvents.NavigateToRecipeDetails -> {
                        navController.navigate(events.route)
                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    TopBarContent(
                        collapsedFraction = scrollBehavior.state.collapsedFraction
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    scrolledContainerColor = Color.White
                )
            )

        },
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
    ) { innerPadding ->

        LazyColumn(
            contentPadding = innerPadding,
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                PopularRecipe(
                    uiState.popularRecipes,
                    onRecipeClick = {
                        homeViewModel.onRecipeClick(
                            Screen.RecipeDetails.route
                        )
                    }
                )
            }
            itemsIndexed(uiState.allRecipes) { index, recipe ->
                RecipeCard(recipe)
            }
        }
    }
}

@Composable
private fun TopBarContent(collapsedFraction: Float) {
    // true when top bar is almost fully collapsed (you can fine-tune the threshold)
    val isCollapsed = collapsedFraction > 0.5f

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.Red)
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        AnimatedVisibility(visible = !isCollapsed) {
            Column {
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

        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text(text = "Search Any Recipe") },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                )
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .border(1.dp, Color.Blue, RoundedCornerShape(12.dp))
                .background(Color(0xFFF2F2F2))
                .padding(0.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                disabledBorderColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}


@Composable
private fun PopularRecipe(popularRecipes: List<Recipe>, onRecipeClick: () -> Unit) {
    Column {
        Text(
            text = "Popular Recipe",
            modifier = Modifier.padding(16.dp)
        )

        LazyRow {
            itemsIndexed(popularRecipes) { index, recipe ->
                PopularRecipeCard(recipe, onRecipeClick = onRecipeClick)
            }
        }
    }
}