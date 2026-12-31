package com.example.recipebox.model

data class Recipe(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val cookingTime: String,
    val servings: Int,
    val imageUrl: String,
    val ingredients: List<Ingredient>,
    val instructions: List<Instruction>,
    val imageAttribution: String? = null,
    val imageAttributionUrl: String? = null
)

