package com.example.recipebox.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val RecipeDarkColorScheme = darkColorScheme(
    primary = RecipePeach,
    onPrimary = RecipeInk,
    primaryContainer = RecipeAccent,
    onPrimaryContainer = Color.White,
    secondary = RecipeMutedInk,
    onSecondary = Color.White,
    background = RecipeInk,
    onBackground = RecipeCanvas,
    surface = RecipeInk,
    onSurface = RecipeCanvas,
    surfaceVariant = Color(0xFF47362F),
    onSurfaceVariant = RecipePeach,
    outline = RecipeMutedInk,
    outlineVariant = Color(0xFF5A4840),
)

private val RecipeLightColorScheme = lightColorScheme(
    primary = RecipeAccent,
    onPrimary = Color.White,
    primaryContainer = RecipePeach,
    onPrimaryContainer = RecipeInk,
    secondary = RecipeInk,
    onSecondary = Color.White,
    secondaryContainer = RecipePeach,
    onSecondaryContainer = RecipeInk,
    background = RecipeCanvas,
    onBackground = RecipeInk,
    surface = Color.White,
    onSurface = RecipeInk,
    surfaceVariant = RecipePeach,
    onSurfaceVariant = RecipeMutedInk,
    outline = RecipeMutedInk,
    outlineVariant = RecipePeach,
)

@Composable
fun RecipeBoxTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> RecipeDarkColorScheme
        else -> RecipeLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
