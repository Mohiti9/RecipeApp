package recipeassignment.ui.utils

import android.graphics.drawable.Icon
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipeassignment.ui.theme.BackgroundColorPrimary
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheet(
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
    buttonText: String,
    content: @Composable (() -> Unit),
    onButtonClick: () -> Unit,
    icon: ImageVector = Icons.Default.Close,
    iconArrangement: Arrangement.HorizontalOrVertical = Arrangement.Center
) {

    val coroutineScope = rememberCoroutineScope()


    ModalBottomSheet(
        modifier = Modifier.fillMaxWidth(),
        onDismissRequest = {},
        containerColor = Color.Transparent,
        sheetState = sheetState,
        dragHandle = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = iconArrangement
            ) {
                Image(
                    imageVector = icon,
                    contentDescription = "backArrow",
                    modifier = Modifier
                        .padding(start = 16.dp)
                        .background(Color.Black, CircleShape)
                        .padding(8.dp)
                        .clickable {
                            coroutineScope.launch {
                                sheetState.hide()
                            }
                        },
                    colorFilter = ColorFilter.tint(Color.White)
                )
            }
        }
    ) {
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier.background(BackgroundColorPrimary, RoundedCornerShape(16.dp))
        ) {

            content()

            ButtonWithIcon(buttonText, onButtonClick)
        }


    }


}


@Composable
private fun ButtonWithIcon(
    buttonText: String,
    onButtonClick: () -> Unit,

    ) {
    Button(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Red
        ),
        shape = RoundedCornerShape(8.dp),
        onClick = {
            onButtonClick()
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = buttonText,
                color = Color.White,
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )

            Image(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "arrow",
                colorFilter = ColorFilter.tint(BackgroundColorPrimary),
                modifier = Modifier.padding(start = 4.dp)
            )
        }
    }
}

