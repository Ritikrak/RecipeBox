package com.example.recipebox.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.recipebox.ui.theme.RecipeBoxTheme

@Composable
fun RecipeHeroImage(
    imageUrl: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    height: Dp = 270.dp,
    contentScale: ContentScale = ContentScale.Crop,
    showBottomScrim: Boolean = false,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height),
    ) {
        RecipeImage(
            imageUrl = imageUrl,
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = Modifier.fillMaxSize(),
        )
        if (showBottomScrim) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Black.copy(alpha = 0.28f),
                            ),
                        ),
                    ),
            )
        }
    }
}

@Preview(name = "Recipe Hero Image")
@Composable
private fun RecipeHeroImagePreview() {
    RecipeBoxTheme {
        RecipeHeroImage(
            imageUrl = "",
            contentDescription = "Lemon Meringue Tart",
            showBottomScrim = true,
        )
    }
}
