package recipeassignment.ui.screens.recipeDetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipeassignment.R
import recipeassignment.ui.utils.BottomSheet
import recipeassignment.ui.utils.CustomImageButton
import recipeassignment.ui.utils.LazyColumnCustom


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(navController: NavController) {
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    Scaffold(
        topBar = {
            LargeTopAppBar(
                title = { Text("Shahi Paneer") },
                navigationIcon = {
                    CustomImageButton(
                        icon = Icons.AutoMirrored.Default.ArrowBack,
                        onClick = {}
                    )
                },
                actions = {
                    CustomImageButton(
                        icon = Icons.Default.FavoriteBorder,
                        onClick = {}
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
                Image(
                    painter = painterResource(R.drawable.image),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp),
                    contentScale = ContentScale.Crop
                )
            }

            item {
                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column { Text("Ready in"); Text("25 min", color = MaterialTheme.colorScheme.primary) }
                    Column { Text("Servings"); Text("6") }
                    Column { Text("Price/serving"); Text("₹156", color = MaterialTheme.colorScheme.primary) }
                }
                Spacer(Modifier.height(16.dp))
            }

            item {
                Text("Ingredients", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
                Row(modifier = Modifier.padding(start = 16.dp)) {
                    Text("🧅 Onion  ")
                    Text("🧀 Paneer  ")
                    Text("🧈 Butter  ")
                    Text("🌿 Ginger")
                }
                Spacer(Modifier.height(16.dp))
            }

            item {
                Text("Instructions", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(16.dp))
                Text(
                    "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed euismod, nunc at ultricies elementum...",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(Modifier.height(100.dp))
            }
        }
    }

    BottomSheet(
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
    )



            @Composable
            fun InfoCard(
                title: String,
                value: String,
                modifier: Modifier = Modifier,
                width: Dp = 120.dp,
                height: Dp = 80.dp,
                titleStyle: TextStyle = TextStyle(fontSize = 16.sp, color = Color.Gray),
                valueStyle: TextStyle = TextStyle(fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF6600)),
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

}
