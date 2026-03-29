package com.example.saved

import androidx.lifecycle.ViewModel
import br.thiago.shared.domain.RecipesRepository


class SavedViewModel(
    private val repository: RecipesRepository
): ViewModel() {
    fun getSavedRecipes() = repository.getSavedRecipes()
}