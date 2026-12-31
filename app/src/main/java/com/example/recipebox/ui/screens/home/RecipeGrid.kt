package com.example.recipebox.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyGridScope
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.recipebox.data.RecipeData
import com.example.recipebox.model.Recipe
import com.example.recipebox.ui.components.RecipeCard
import com.example.recipebox.ui.theme.RecipeBoxTheme

@Composable
fun RecipeGrid(
    recipes: List<Recipe>,
    selectedRecipeId: String?,
    favouriteIds: Set<String>,
    onRecipeClick: (Recipe) -> Unit,
    onFavouriteClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(bottom = 16.dp),
    state: LazyGridState = rememberLazyGridState(),
    headerContent: (LazyGridScope.() -> Unit)? = null,
    emptyContent: (LazyGridScope.() -> Unit)? = null,
) {
    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 600.dp
        val minCellSize = if (isWide) 200.dp else 160.dp
        val horizontalSpacing = if (isWide) 16.dp else 12.dp
        val verticalSpacing = if (isWide) 18.dp else 14.dp

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = minCellSize),
            state = state,
            modifier = Modifier.fillMaxSize(),
            contentPadding = contentPadding,
            horizontalArrangement = Arrangement.spacedBy(horizontalSpacing),
            verticalArrangement = Arrangement.spacedBy(verticalSpacing),
        ) {
            headerContent?.invoke(this)
            if ((recipes.isEmpty()) && (emptyContent != null)) {
                emptyContent.invoke(this)
            } else {
                items(
                    items = recipes,
                    key = { it.id },
                ) { recipe ->
                    RecipeCard(
                        recipe = recipe,
                        isFavourite = recipe.id in favouriteIds,
                        isSelected = recipe.id == selectedRecipeId,
                        onClick = { onRecipeClick(recipe) },
                        onFavouriteClick = { onFavouriteClick(recipe.id) },
                    )
                }
            }
        }
    }
}

@Preview(name = "Recipe Grid (Phone)", widthDp = 412, heightDp = 640)
@Composable
private fun RecipeGridPhonePreview() {
    RecipeBoxTheme {
        RecipeGrid(
            recipes = RecipeData.recipes.take(4),
            selectedRecipeId = RecipeData.recipes[1].id,
            favouriteIds = setOf(RecipeData.recipes[0].id, RecipeData.recipes[2].id),
            onRecipeClick = {},
            onFavouriteClick = {},
            contentPadding = PaddingValues(16.dp),
        )
    }
}
