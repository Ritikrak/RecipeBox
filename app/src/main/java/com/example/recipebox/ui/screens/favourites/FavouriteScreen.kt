package com.example.recipebox.ui.screens.favourites

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipebox.data.RecipeData
import com.example.recipebox.model.Recipe
import com.example.recipebox.ui.screens.home.RecipeGrid
import com.example.recipebox.ui.theme.RecipeBoxTheme
import com.example.recipebox.ui.theme.RecipeCanvas
import com.example.recipebox.ui.theme.RecipeInk
import com.example.recipebox.ui.theme.RecipeMutedInk
import com.example.recipebox.ui.theme.RecipePeach

@Composable
fun FavouriteScreen(
    recipes: List<Recipe>,
    favouriteIds: Set<String>,
    selectedRecipeId: String?,
    onRecipeClick: (Recipe) -> Unit,
    onFavouriteClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas),
    ) {
        val isWide = maxWidth >= 600.dp
        val horizontalPadding = if (isWide) 24.dp else 16.dp

        RecipeGrid(
            recipes = recipes,
            selectedRecipeId = selectedRecipeId,
            favouriteIds = favouriteIds,
            onRecipeClick = onRecipeClick,
            onFavouriteClick = onFavouriteClick,
            contentPadding = PaddingValues(
                start = horizontalPadding,
                end = horizontalPadding,
                top = if (isWide) 16.dp else 8.dp,
                bottom = 24.dp,
            ),
            headerContent = {
                item(
                    key = "favourites-header",
                    span = { GridItemSpan(maxLineSpan) },
                ) {
                    FavouritesHeader(
                        count = recipes.size,
                        isWide = isWide,
                    )
                }
            },
            emptyContent = {
                item(
                    key = "favourites-empty",
                    span = { GridItemSpan(maxLineSpan) },
                ) {
                    FavouritesEmptyState()
                }
            },
        )
    }
}

@Composable
private fun FavouritesHeader(
    count: Int,
    isWide: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 6.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(RecipePeach),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = null,
                    tint = RecipeInk,
                    modifier = Modifier.size(15.dp),
                )
            }
            Text(
                text = "SAVED COLLECTION",
                color = RecipeInk,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.4.sp,
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(
                text = "My favourites",
                color = RecipeInk,
                style = if (isWide) {
                    MaterialTheme.typography.headlineMedium
                } else {
                    MaterialTheme.typography.headlineSmall
                },
                fontWeight = FontWeight.Bold,
            )
            if (count > 0) {
                Surface(
                    shape = CircleShape,
                    color = RecipePeach,
                ) {
                    Text(
                        text = if (count == 1) "1 saved" else "$count saved",
                        color = RecipeInk,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
            }
        }
        Text(
            text = "The desserts you loved, all in one place.",
            color = RecipeInk.copy(alpha = 0.78f),
            style = if (isWide) {
                MaterialTheme.typography.bodyLarge
            } else {
                MaterialTheme.typography.bodyMedium
            },
            modifier = Modifier.padding(top = 4.dp),
        )
    }
}

@Composable
private fun FavouritesEmptyState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 420.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            border = BorderStroke(1.dp, RecipePeach),
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(RecipePeach),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.FavoriteBorder,
                        contentDescription = null,
                        tint = RecipeInk,
                        modifier = Modifier.size(26.dp),
                    )
                }
                Text(
                    text = "No favourites yet",
                    color = RecipeInk,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = "Tap the heart on any dessert to save it here for quick access.",
                    color = RecipeMutedInk,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Preview(name = "Favourites (Phone)", widthDp = 412, heightDp = 760)
@Composable
private fun FavouriteScreenPhonePreview() {
    RecipeBoxTheme {
        val favs = RecipeData.recipes.take(3)
        FavouriteScreen(
            recipes = favs,
            favouriteIds = favs.map { it.id }.toSet(),
            selectedRecipeId = null,
            onRecipeClick = {},
            onFavouriteClick = {},
        )
    }
}

@Preview(name = "Favourites (Tablet)", widthDp = 840, heightDp = 760)
@Composable
private fun FavouriteScreenTabletPreview() {
    RecipeBoxTheme {
        val favs = RecipeData.recipes.take(4)
        FavouriteScreen(
            recipes = favs,
            favouriteIds = favs.map { it.id }.toSet(),
            selectedRecipeId = favs[1].id,
            onRecipeClick = {},
            onFavouriteClick = {},
        )
    }
}

@Preview(name = "Favourites (Empty)", widthDp = 412, heightDp = 640)
@Composable
private fun FavouriteScreenEmptyPreview() {
    RecipeBoxTheme {
        FavouriteScreen(
            recipes = emptyList(),
            favouriteIds = emptySet(),
            selectedRecipeId = null,
            onRecipeClick = {},
            onFavouriteClick = {},
        )
    }
}
