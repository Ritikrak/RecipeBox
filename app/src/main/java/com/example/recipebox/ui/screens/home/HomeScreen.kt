package com.example.recipebox.ui.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BakeryDining
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipebox.data.RecipeData
import com.example.recipebox.model.Recipe
import com.example.recipebox.ui.components.CategoryChip
import com.example.recipebox.ui.components.RecipeHeroImage
import com.example.recipebox.ui.components.RecipeImage
import com.example.recipebox.ui.components.SearchBar
import com.example.recipebox.ui.theme.RecipeAccent
import com.example.recipebox.ui.theme.RecipeBoxTheme
import com.example.recipebox.ui.theme.RecipeCanvas
import com.example.recipebox.ui.theme.RecipeInk
import com.example.recipebox.ui.theme.RecipeMutedInk
import com.example.recipebox.ui.theme.RecipePeach

@Composable
fun HomeScreen(
    isLoading: Boolean,
    recipes: List<Recipe>,
    categories: List<String>,
    query: String,
    selectedCategory: String,
    selectedRecipeId: String?,
    favouriteIds: Set<String>,
    onQueryChange: (String) -> Unit,
    onCategoryClick: (String) -> Unit,
    onRecipeClick: (Recipe) -> Unit,
    onFavouriteClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    errorMessage: String? = null,
    onRetryClick: (() -> Unit)? = null,
    onClearFiltersClick: (() -> Unit)? = null,
) {
    val hasActiveFilter = query.isNotBlank() || (selectedCategory != "All")
    val showFeatured = !isLoading && errorMessage == null && !hasActiveFilter && recipes.size > 1
    val featuredRecipe = if (showFeatured) recipes.first() else null
    val gridRecipes = when {
        isLoading || errorMessage != null -> emptyList()
        featuredRecipe != null -> recipes.drop(1)
        else -> recipes
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas),
    ) {
        val isWide = maxWidth >= 600.dp
        val horizontalPadding = if (isWide) 24.dp else 16.dp

        RecipeGrid(
            recipes = gridRecipes,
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
                    key = "home-welcome-header",
                    span = { GridItemSpan(maxLineSpan) },
                ) {
                    HomeBrandingHeader(isWide = isWide)
                }

                item(
                    key = "home-search-bar",
                    span = { GridItemSpan(maxLineSpan) },
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        SearchBar(
                            query = query,
                            onQueryChange = onQueryChange,
                            placeholder = "Search desserts, flavours, categories",
                        )
                    }
                }

                if (categories.isNotEmpty()) {
                    item(
                        key = "home-category-chips",
                        span = { GridItemSpan(maxLineSpan) },
                    ) {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(vertical = 2.dp),
                        ) {
                            items(
                                items = categories,
                                key = { it },
                            ) { category ->
                                CategoryChip(
                                    category = category,
                                    selected = category == selectedCategory,
                                    onClick = { onCategoryClick(category) },
                                )
                            }
                        }
                    }
                }

                if (featuredRecipe != null) {
                    item(
                        key = "home-featured-section",
                        span = { GridItemSpan(maxLineSpan) },
                    ) {
                        Column(
                            modifier = Modifier.padding(top = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            SectionHeading(
                                title = "Featured Dessert",
                                badge = "Baker's pick",
                            )
                            FeaturedDessertCard(
                                recipe = featuredRecipe,
                                isFavourite = featuredRecipe.id in favouriteIds,
                                isSelected = featuredRecipe.id == selectedRecipeId,
                                isWide = isWide,
                                onClick = { onRecipeClick(featuredRecipe) },
                                onFavouriteClick = { onFavouriteClick(featuredRecipe.id) },
                            )
                        }
                    }
                }

                if (!isLoading && errorMessage == null && gridRecipes.isNotEmpty()) {
                    item(
                        key = "home-grid-heading",
                        span = { GridItemSpan(maxLineSpan) },
                    ) {
                        val sectionTitle = when {
                            query.isNotBlank() -> "Search Results"
                            selectedCategory != "All" -> selectedCategory
                            featuredRecipe != null -> "More Sweet Recipes"
                            else -> "All Recipes"
                        }
                        val countLabel = if (gridRecipes.size == 1) {
                            "1 recipe"
                        } else {
                            "${gridRecipes.size} recipes"
                        }
                        SectionHeading(
                            title = sectionTitle,
                            badge = countLabel,
                            modifier = Modifier.padding(top = 6.dp),
                        )
                    }
                }
            },
        ) {
            item(
                key = "home-state-panel",
                span = { GridItemSpan(maxLineSpan) },
            ) {
                when {
                    isLoading -> HomeLoadingState()
                    errorMessage != null -> HomeMessageState(
                        icon = Icons.Filled.ErrorOutline,
                        title = "Couldn't load recipes",
                        message = errorMessage,
                        actionLabel = if (onRetryClick != null) "Try again" else null,
                        onActionClick = onRetryClick,
                        primaryAction = true,
                    )
                    else -> HomeMessageState(
                        icon = Icons.Filled.SearchOff,
                        title = if (hasActiveFilter) "No desserts found" else "No recipes yet",
                        message = if (hasActiveFilter) {
                            "Try a different keyword or reset your category filter."
                        } else {
                            "Check back soon for fresh bakes and sweet ideas."
                        },
                        actionLabel = if (hasActiveFilter) "Clear filters" else null,
                        onActionClick = if (hasActiveFilter) {
                            {
                                if (onClearFiltersClick != null) {
                                    onClearFiltersClick()
                                } else {
                                    onQueryChange("")
                                    onCategoryClick("All")
                                }
                            }
                        } else {
                            null
                        },
                        primaryAction = false,
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeBrandingHeader(
    isWide: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 4.dp, bottom = 2.dp),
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
                    imageVector = Icons.Filled.BakeryDining,
                    contentDescription = null,
                    tint = RecipeInk,
                    modifier = Modifier.size(16.dp),
                )
            }
            Text(
                text = "RECIPEBOX",
                color = RecipeInk,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.4.sp,
            )
        }
        Text(
            text = "A little something sweet",
            color = RecipeInk,
            style = if (isWide) {
                MaterialTheme.typography.headlineMedium
            } else {
                MaterialTheme.typography.headlineSmall
            },
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 10.dp),
        )
        Text(
            text = "Simple pleasures, baked from scratch.",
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
private fun SectionHeading(
    title: String,
    badge: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = title,
            color = RecipeInk,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = badge,
            color = RecipeInk.copy(alpha = 0.78f),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Medium,
            maxLines = 1,
        )
    }
}

@Composable
private fun FeaturedDessertCard(
    recipe: Recipe,
    isFavourite: Boolean,
    isSelected: Boolean,
    isWide: Boolean,
    onClick: () -> Unit,
    onFavouriteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val border = when {
        isSelected -> BorderStroke(1.5.dp, RecipeAccent)
        isFavourite -> BorderStroke(1.dp, RecipeAccent.copy(alpha = 0.55f))
        else -> BorderStroke(1.dp, RecipePeach)
    }

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isSelected) 6.dp else 2.dp,
        ),
        border = border,
    ) {
        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 236.dp)
                    .height(IntrinsicSize.Min),
            ) {
                Box(
                    modifier = Modifier
                        .weight(0.46f)
                        .fillMaxHeight(),
                ) {
                    RecipeImage(
                        imageUrl = recipe.imageUrl,
                        contentDescription = recipe.title,
                        modifier = Modifier.fillMaxSize(),
                    )
                    FeaturedBadgePill(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(14.dp),
                    )
                }
                FeaturedCardDetails(
                    recipe = recipe,
                    isFavourite = isFavourite,
                    onFavouriteClick = onFavouriteClick,
                    modifier = Modifier
                        .weight(0.54f)
                        .fillMaxHeight()
                        .padding(horizontal = 20.dp, vertical = 18.dp),
                    showInlineFavourite = true,
                )
            }
        } else {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(196.dp),
                ) {
                    RecipeHeroImage(
                        imageUrl = recipe.imageUrl,
                        contentDescription = recipe.title,
                        height = 196.dp,
                        showBottomScrim = true,
                    )
                    FeaturedBadgePill(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(12.dp),
                    )
                    FavouriteIconBadge(
                        recipeTitle = recipe.title,
                        isFavourite = isFavourite,
                        onClick = onFavouriteClick,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp),
                    )
                }
                FeaturedCardDetails(
                    recipe = recipe,
                    isFavourite = isFavourite,
                    onFavouriteClick = onFavouriteClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    showInlineFavourite = false,
                )
            }
        }
    }
}

@Composable
private fun FeaturedBadgePill(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = RecipeAccent,
    ) {
        Text(
            text = "FEATURED",
            color = Color.White,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
        )
    }
}

@Composable
private fun FavouriteIconBadge(
    recipeTitle: String,
    isFavourite: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    IconButton(
        onClick = onClick,
        modifier = modifier,
    ) {
        Surface(
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.94f),
            shadowElevation = 2.dp,
            modifier = Modifier.size(36.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = if (isFavourite) {
                        Icons.Filled.Favorite
                    } else {
                        Icons.Filled.FavoriteBorder
                    },
                    contentDescription = if (isFavourite) {
                        "Remove $recipeTitle from favourites"
                    } else {
                        "Add $recipeTitle to favourites"
                    },
                    tint = if (isFavourite) RecipeAccent else RecipeInk,
                    modifier = Modifier.size(19.dp),
                )
            }
        }
    }
}

@Composable
private fun FeaturedCardDetails(
    recipe: Recipe,
    isFavourite: Boolean,
    onFavouriteClick: () -> Unit,
    showInlineFavourite: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = recipe.category.uppercase(),
                    color = RecipeAccent,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                if (showInlineFavourite) {
                    IconButton(onClick = onFavouriteClick) {
                        Icon(
                            imageVector = if (isFavourite) {
                                Icons.Filled.Favorite
                            } else {
                                Icons.Filled.FavoriteBorder
                            },
                            contentDescription = if (isFavourite) {
                                "Remove ${recipe.title} from favourites"
                            } else {
                                "Add ${recipe.title} to favourites"
                            },
                            tint = if (isFavourite) RecipeAccent else RecipeInk,
                        )
                    }
                }
            }
            Text(
                text = recipe.title,
                color = RecipeInk,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 4.dp),
            )
            Text(
                text = recipe.description,
                color = RecipeMutedInk,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            RecipeMetaLabel(
                icon = Icons.Filled.Schedule,
                text = recipe.cookingTime,
            )
            RecipeMetaLabel(
                icon = Icons.Filled.Group,
                text = "${recipe.servings} servings",
            )
        }
    }
}

@Composable
private fun RecipeMetaLabel(
    icon: ImageVector,
    text: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = RecipeAccent,
            modifier = Modifier.size(16.dp),
        )
        Text(
            text = text,
            color = RecipeMutedInk,
            style = MaterialTheme.typography.labelLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun HomeLoadingState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        CircularProgressIndicator(
            color = RecipeAccent,
            trackColor = RecipePeach,
        )
        Text(
            text = "Loading desserts...",
            color = RecipeMutedInk,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun HomeMessageState(
    icon: ImageVector,
    title: String,
    message: String,
    actionLabel: String?,
    onActionClick: (() -> Unit)?,
    primaryAction: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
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
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 28.dp),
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
                        imageVector = icon,
                        contentDescription = null,
                        tint = RecipeInk,
                        modifier = Modifier.size(26.dp),
                    )
                }
                Text(
                    text = title,
                    color = RecipeInk,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = message,
                    color = RecipeMutedInk,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                )
                if (actionLabel != null && onActionClick != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    if (primaryAction) {
                        Button(
                            onClick = onActionClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RecipeAccent,
                                contentColor = Color.White,
                            ),
                        ) {
                            Text(actionLabel)
                        }
                    } else {
                        OutlinedButton(
                            onClick = onActionClick,
                            border = BorderStroke(1.dp, RecipeAccent),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = RecipeAccent,
                            ),
                        ) {
                            Text(actionLabel)
                        }
                    }
                }
            }
        }
    }
}

@Preview(name = "Home Screen (Phone)", widthDp = 412, heightDp = 915)
@Composable
private fun HomeScreenPhonePreview() {
    RecipeBoxTheme {
        HomeScreen(
            isLoading = false,
            recipes = RecipeData.recipes.take(5),
            categories = listOf("All", "Tart", "Chocolate", "Cheesecake", "Cake"),
            query = "",
            selectedCategory = "All",
            selectedRecipeId = null,
            favouriteIds = setOf(RecipeData.recipes.first().id, RecipeData.recipes[1].id),
            onQueryChange = {},
            onCategoryClick = {},
            onRecipeClick = {},
            onFavouriteClick = {},
        )
    }
}

@Preview(name = "Home Screen (Tablet)", widthDp = 840, heightDp = 900)
@Composable
private fun HomeScreenTabletPreview() {
    RecipeBoxTheme {
        HomeScreen(
            isLoading = false,
            recipes = RecipeData.recipes.take(7),
            categories = listOf("All", "Tart", "Chocolate", "Cheesecake", "Cake", "No-bake"),
            query = "",
            selectedCategory = "All",
            selectedRecipeId = RecipeData.recipes[2].id,
            favouriteIds = setOf(RecipeData.recipes.first().id),
            onQueryChange = {},
            onCategoryClick = {},
            onRecipeClick = {},
            onFavouriteClick = {},
        )
    }
}

@Preview(name = "Home Screen (Loading)", widthDp = 412, heightDp = 700)
@Composable
private fun HomeScreenLoadingPreview() {
    RecipeBoxTheme {
        HomeScreen(
            isLoading = true,
            recipes = emptyList(),
            categories = listOf("All"),
            query = "",
            selectedCategory = "All",
            selectedRecipeId = null,
            favouriteIds = emptySet(),
            onQueryChange = {},
            onCategoryClick = {},
            onRecipeClick = {},
            onFavouriteClick = {},
        )
    }
}

@Preview(name = "Home Screen (Error)", widthDp = 412, heightDp = 700)
@Composable
private fun HomeScreenErrorPreview() {
    RecipeBoxTheme {
        HomeScreen(
            isLoading = false,
            recipes = emptyList(),
            categories = listOf("All"),
            query = "",
            selectedCategory = "All",
            selectedRecipeId = null,
            favouriteIds = emptySet(),
            errorMessage = "Unable to load recipes right now. Please try again.",
            onRetryClick = {},
            onQueryChange = {},
            onCategoryClick = {},
            onRecipeClick = {},
            onFavouriteClick = {},
        )
    }
}

@Preview(name = "Home Screen (Empty)", widthDp = 412, heightDp = 700)
@Composable
private fun HomeScreenEmptyPreview() {
    RecipeBoxTheme {
        HomeScreen(
            isLoading = false,
            recipes = emptyList(),
            categories = listOf("All", "Tart", "Chocolate"),
            query = "Matcha",
            selectedCategory = "All",
            selectedRecipeId = null,
            favouriteIds = emptySet(),
            onQueryChange = {},
            onCategoryClick = {},
            onRecipeClick = {},
            onFavouriteClick = {},
        )
    }
}
