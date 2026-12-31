package com.example.recipebox.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipebox.repository.RecipeRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RecipeViewModel(
    private val repository: RecipeRepository = RecipeRepository(),
) : ViewModel() {
    private val _uiState = MutableStateFlow(RecipeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadRecipes()
    }

    fun retry() {
        loadRecipes()
    }

    private fun loadRecipes() {
        _uiState.update { it.copy(isLoading = true, errorMessage = null) }
        viewModelScope.launch {
            runCatching { withContext(Dispatchers.IO) { repository.getRecipes() } }
                .onSuccess { recipes ->
                    _uiState.update { it.copy(isLoading = false, recipes = recipes, errorMessage = null) }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Unable to load recipes",
                        )
                    }
                }
        }
    }

    fun setSearchQuery(query: String) = _uiState.update { it.copy(searchQuery = query) }

    fun selectCategory(category: String) = _uiState.update { it.copy(selectedCategory = category) }

    fun toggleFavourite(recipeId: String) = _uiState.update { state ->
        val next = state.favouriteIds.toMutableSet()
        if (!next.add(recipeId)) next.remove(recipeId)
        state.copy(favouriteIds = next)
    }
}
