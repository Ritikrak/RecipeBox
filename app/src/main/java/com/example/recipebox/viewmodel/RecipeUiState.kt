package com.example.recipebox.viewmodel

import com.example.recipebox.model.Recipe

data class RecipeUiState(
    val isLoading: Boolean = true,
    val recipes: List<Recipe> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String = "All",
    val favouriteIds: Set<String> = emptySet(),
    val errorMessage: String? = null,
) {
    val categories: List<String>
        get() = listOf("All") + recipes.map { it.category }.distinct()

    val visibleRecipes: List<Recipe>
        get() {
            val trimmedQuery = searchQuery.trim()
            return recipes.filter { recipe ->
                val matchesQuery = trimmedQuery.isEmpty() ||
                    recipe.title.contains(trimmedQuery, ignoreCase = true) ||
                    recipe.description.contains(trimmedQuery, ignoreCase = true) ||
                    recipe.category.contains(trimmedQuery, ignoreCase = true) ||
                    recipe.ingredients.any { it.name.contains(trimmedQuery, ignoreCase = true) }
                val matchesCategory = (selectedCategory == "All") || (recipe.category == selectedCategory)
                matchesQuery && matchesCategory
            }
        }

    val favouriteRecipes: List<Recipe>
        get() = recipes.filter { it.id in favouriteIds }
}
