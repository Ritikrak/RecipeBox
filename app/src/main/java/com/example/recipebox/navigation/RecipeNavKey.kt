package com.example.recipebox.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface RecipeNavKey : NavKey {
    @Serializable
    data object Home : RecipeNavKey

    @Serializable
    data object Favourites : RecipeNavKey

    @Serializable
    data class Detail(val recipeId: String) : RecipeNavKey
}

