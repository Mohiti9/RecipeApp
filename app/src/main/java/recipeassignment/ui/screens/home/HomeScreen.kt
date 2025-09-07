package recipeassignment.ui.screens.home

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import com.example.recipeassignment.R
import com.recipe.data.entity.RecipeEntity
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
    val searchQuery by homeViewModel.searchQuery.collectAsState()
    val searchResults by homeViewModel.searchResults.collectAsState()

    LaunchedEffect(Unit) {
        lifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            homeViewModel.uiEvent.collect {events ->
                when(events){
                    is HomeUiEvents.NavigateToRecipeDetails -> {
                        navController.navigate(Screen.RecipeDetails.createRoute(events.recipeId))

                    }
                }
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    /*TopBarContent(
                        collapsedFraction = scrollBehavior.state.collapsedFraction
                    )*/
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
                    searchQuery = searchQuery,
                    searchResults = searchResults,
                    onSearchQueryChanged = { homeViewModel.onSearchQueryChanged(it) }
                )
            }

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
                RecipeCard(recipe)
            }
        }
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


/*@Composable
private fun TopBarSearchBox(searchQuery : String , onSearchQueryChanged: (String) -> Unit = {}) {
    Box(
        modifier = Modifier
            .background(Color.White) // so it looks like part of top bar
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = {onSearchQueryChanged(it)},
            placeholder = { Text("Search Any Recipe") },
            leadingIcon = {
                Icon(Icons.Default.Search, contentDescription = "Search")
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .border(1.dp, Color.Blue, RoundedCornerShape(12.dp))
                .background(Color(0xFFF2F2F2)),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                disabledBorderColor = Color.Transparent
            )
        )
    }
}*/

@Composable
private fun TopBarSearchBox(
    searchQuery: String,
    searchResults: List<RecipeEntity>,
    onSearchQueryChanged: (String) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .background(Color.White) // stays pinned with white background
            .padding(
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding(), // ✅ pushes below status bar
                start = 16.dp,
                end = 16.dp,
                bottom = 8.dp
    )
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

        // 🔹 Show results below search field
        if (searchQuery.isNotEmpty() && searchResults.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .background(Color.White) // prevents overlap with list
            ) {
                searchResults.forEach { recipe ->
                    Log.d("SearchRecipeName", recipe.title)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { /* handle click */ }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // 🔹 Static image (replace with your own resource if you want)
                        Image(
                            painter = painterResource(id = R.drawable.search_start_image),
                            contentDescription = "Recipe Icon",
                            modifier = Modifier
                                .size(24.dp)
                                .padding(end = 8.dp)
                        )

                        // 🔹 Recipe Title
                        Text(
                            text = recipe.title,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

            }
        }
    }
}


@Composable
private fun TopBarContent(collapsedFraction: Float) {
    val isCollapsed = collapsedFraction > 0.5f

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .background(Color.White)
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

        // 🚨 Always visible Search Box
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
                .background(Color(0xFFF2F2F2)),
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
private fun PopularRecipe(popularRecipes: List<Recipe>, onRecipeClick: (recipeId : Int) -> Unit) {
    Column {
        Text(
            text = "Popular Recipe",
            modifier = Modifier.padding(16.dp)
        )

        LazyRow {
            itemsIndexed(popularRecipes) { index, recipe ->
                PopularRecipeCard(recipe, onRecipeClick = { onRecipeClick(recipe.id) })
            }
        }
    }
}