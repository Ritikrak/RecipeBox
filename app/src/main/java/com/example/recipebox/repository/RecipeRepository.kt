package com.example.recipebox.repository

import com.example.recipebox.data.local.LocalRecipeDataSource
import com.example.recipebox.model.Recipe

class RecipeRepository(
    private val localDataSource: LocalRecipeDataSource = LocalRecipeDataSource()
) {
    suspend fun getRecipes(): List<Recipe> = localDataSource.getRecipes()
}

