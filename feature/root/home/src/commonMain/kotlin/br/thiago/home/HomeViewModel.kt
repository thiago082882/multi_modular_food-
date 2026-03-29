package br.thiago.home

import androidx.lifecycle.ViewModel
import br.thiago.shared.domain.RecipesRepository

class HomeViewModel(
    private val repository: RecipesRepository
): ViewModel() {
    fun getAllRecipes() = repository.getAllRecipes()
}