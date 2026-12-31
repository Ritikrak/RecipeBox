package com.example.recipebox.ui.screens.detail

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FormatListNumbered
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.example.recipebox.data.RecipeData
import com.example.recipebox.model.Recipe
import com.example.recipebox.ui.components.IngredientItem
import com.example.recipebox.ui.components.InstructionItem
import com.example.recipebox.ui.components.RecipeHeroImage
import com.example.recipebox.ui.theme.RecipeAccent
import com.example.recipebox.ui.theme.RecipeBoxTheme
import com.example.recipebox.ui.theme.RecipeCanvas
import com.example.recipebox.ui.theme.RecipeInk
import com.example.recipebox.ui.theme.RecipeMutedInk
import com.example.recipebox.ui.theme.RecipePeach

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RecipeDetailScreen(
    recipe: Recipe,
    modifier: Modifier = Modifier,
    isFavourite: Boolean = false,
    onFavouriteClick: () -> Unit = {},
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onRetryClick: (() -> Unit)? = null,
) {
    when {
        isLoading -> {
            DetailLoadingState(modifier = modifier)
            return
        }
        errorMessage != null -> {
            DetailErrorState(
                message = errorMessage,
                onRetryClick = onRetryClick,
                modifier = modifier,
            )
            return
        }
    }

    val context = LocalContext.current
    val scrollState = rememberScrollState()

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas),
        contentAlignment = Alignment.TopCenter,
    ) {
        val isWide = maxWidth >= 600.dp
        val heroHeight = if (isWide) 340.dp else 280.dp
        val outerHorizontalPadding = if (isWide) 24.dp else 12.dp
        val outerVerticalPadding = if (isWide) 16.dp else 8.dp
        val contentPadding = if (isWide) 28.dp else 20.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = outerHorizontalPadding, vertical = outerVerticalPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Surface(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                shadowElevation = 2.dp,
                border = BorderStroke(1.dp, RecipePeach.copy(alpha = 0.7f)),
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(heroHeight),
                    ) {
                        RecipeHeroImage(
                            imageUrl = recipe.imageUrl,
                            contentDescription = recipe.title,
                            height = heroHeight,
                            showBottomScrim = true,
                        )
                        Surface(
                            shape = CircleShape,
                            color = RecipeAccent,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(16.dp),
                        ) {
                            Text(
                                text = recipe.category.uppercase(),
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 1.1.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            )
                        }
                        DetailFavouriteButton(
                            recipeTitle = recipe.title,
                            isFavourite = isFavourite,
                            onClick = onFavouriteClick,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(10.dp),
                        )
                    }

                    recipe.imageAttribution?.let { attribution ->
                        val attributionUrl = recipe.imageAttributionUrl?.takeIf { it.isNotBlank() }
                        Text(
                            text = attribution,
                            color = RecipeMutedInk,
                            style = MaterialTheme.typography.labelSmall,
                            textDecoration = if (attributionUrl != null) TextDecoration.Underline else TextDecoration.None,
                            modifier = Modifier
                                .align(Alignment.End)
                                .then(
                                    if (attributionUrl != null) {
                                        Modifier.clickable {
                                            runCatching {
                                                val intent = Intent(
                                                    Intent.ACTION_VIEW,
                                                    attributionUrl.toUri(),
                                                )
                                                context.startActivity(intent)
                                            }
                                        }
                                    } else {
                                        Modifier
                                    },
                                )
                                .padding(horizontal = contentPadding, vertical = 8.dp),
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                start = contentPadding,
                                end = contentPadding,
                                top = if (recipe.imageAttribution != null) 12.dp else 22.dp,
                                bottom = 28.dp,
                            ),
                    ) {
                        Text(
                            text = recipe.title,
                            color = RecipeInk,
                            style = if (isWide) {
                                MaterialTheme.typography.headlineLarge
                            } else {
                                MaterialTheme.typography.headlineMedium
                            },
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = recipe.description,
                            color = RecipeMutedInk,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(top = 8.dp),
                        )

                        FlowRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 18.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            MetadataChip(
                                icon = Icons.Filled.Schedule,
                                label = recipe.cookingTime,
                            )
                            MetadataChip(
                                icon = Icons.Filled.Group,
                                label = if (recipe.servings == 1) {
                                    "1 serving"
                                } else {
                                    "${recipe.servings} servings"
                                },
                            )
                            MetadataChip(
                                icon = Icons.Filled.Restaurant,
                                label = if (recipe.ingredients.size == 1) {
                                    "1 ingredient"
                                } else {
                                    "${recipe.ingredients.size} ingredients"
                                },
                            )
                            MetadataChip(
                                icon = Icons.Filled.FormatListNumbered,
                                label = if (recipe.instructions.size == 1) {
                                    "1 step"
                                } else {
                                    "${recipe.instructions.size} steps"
                                },
                            )
                        }

                        HorizontalDivider(
                            color = RecipePeach,
                            modifier = Modifier.padding(vertical = 24.dp),
                        )

                        DetailSectionHeader(
                            title = "Ingredients",
                            subtitle = "Everything you’ll need",
                            countText = "${recipe.ingredients.size} items",
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        if (recipe.ingredients.isEmpty()) {
                            Text(
                                text = "No ingredients listed for this recipe.",
                                color = RecipeMutedInk,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                        } else {
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = RecipeCanvas,
                                border = BorderStroke(1.dp, RecipePeach),
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Column(
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                                ) {
                                    recipe.ingredients.forEachIndexed { index, ingredient ->
                                        IngredientItem(ingredient = ingredient)
                                        if (index < recipe.ingredients.lastIndex) {
                                            HorizontalDivider(
                                                color = RecipePeach.copy(alpha = 0.7f),
                                                modifier = Modifier.padding(start = 19.dp),
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(28.dp))

                        DetailSectionHeader(
                            title = "Method",
                            subtitle = "Take it one step at a time",
                            countText = if (recipe.instructions.size == 1) {
                                "1 step"
                            } else {
                                "${recipe.instructions.size} steps"
                            },
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        if (recipe.instructions.isEmpty()) {
                            Text(
                                text = "No instructions listed for this recipe.",
                                color = RecipeMutedInk,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                        } else {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                recipe.instructions.forEachIndexed { index, instruction ->
                                    InstructionItem(instruction = instruction)
                                    if (index < recipe.instructions.lastIndex) {
                                        HorizontalDivider(
                                            color = RecipePeach.copy(alpha = 0.6f),
                                            modifier = Modifier.padding(start = 43.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun DetailFavouriteButton(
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
            shadowElevation = 3.dp,
            modifier = Modifier.size(40.dp),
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
                    modifier = Modifier.size(21.dp),
                )
            }
        }
    }
}

@Composable
private fun MetadataChip(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = RecipePeach,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = RecipeInk,
                modifier = Modifier.size(16.dp),
            )
            Text(
                text = label,
                color = RecipeInk,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun DetailSectionHeader(
    title: String,
    subtitle: String,
    countText: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = RecipeInk,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = subtitle,
                color = RecipeMutedInk,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
        Surface(
            shape = CircleShape,
            color = RecipePeach,
        ) {
            Text(
                text = countText,
                color = RecipeInk,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
        }
    }
}

@Composable
private fun DetailLoadingState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.padding(24.dp),
        ) {
            CircularProgressIndicator(
                color = RecipeAccent,
                trackColor = RecipePeach,
            )
            Text(
                text = "Loading recipe...",
                color = RecipeInk.copy(alpha = 0.78f),
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

@Composable
private fun DetailErrorState(
    message: String,
    onRetryClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(RecipeCanvas)
            .padding(24.dp),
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
                        imageVector = Icons.Filled.ErrorOutline,
                        contentDescription = null,
                        tint = RecipeInk,
                        modifier = Modifier.size(26.dp),
                    )
                }
                Text(
                    text = "Couldn't load recipe",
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
                if (onRetryClick != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Button(
                        onClick = onRetryClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = RecipeAccent,
                            contentColor = Color.White,
                        ),
                    ) {
                        Text("Try again")
                    }
                }
            }
        }
    }
}

@Preview(name = "Recipe Detail (Phone)", widthDp = 412, heightDp = 915)
@Composable
private fun RecipeDetailPhonePreview() {
    RecipeBoxTheme {
        RecipeDetailScreen(
            recipe = RecipeData.recipes.first(),
            isFavourite = false,
            onFavouriteClick = {},
        )
    }
}

@Preview(name = "Recipe Detail (Tablet)", widthDp = 840, heightDp = 960)
@Composable
private fun RecipeDetailTabletPreview() {
    RecipeBoxTheme {
        RecipeDetailScreen(
            recipe = RecipeData.recipes.first { it.imageAttribution != null },
            isFavourite = true,
            onFavouriteClick = {},
        )
    }
}

@Preview(name = "Recipe Detail (Loading)", widthDp = 412, heightDp = 640)
@Composable
private fun RecipeDetailLoadingPreview() {
    RecipeBoxTheme {
        RecipeDetailScreen(
            recipe = RecipeData.recipes.first(),
            isLoading = true,
        )
    }
}

@Preview(name = "Recipe Detail (Error)", widthDp = 412, heightDp = 640)
@Composable
private fun RecipeDetailErrorPreview() {
    RecipeBoxTheme {
        RecipeDetailScreen(
            recipe = RecipeData.recipes.first(),
            errorMessage = "We couldn't find the details for this recipe.",
            onRetryClick = {},
        )
    }
}
