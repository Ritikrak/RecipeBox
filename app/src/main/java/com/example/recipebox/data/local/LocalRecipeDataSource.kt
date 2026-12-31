package com.example.recipebox.data.local

import com.example.recipebox.data.RecipeData
import com.example.recipebox.model.Recipe

class LocalRecipeDataSource {
    suspend fun getRecipes(): List<Recipe> = RecipeData.recipes
}

