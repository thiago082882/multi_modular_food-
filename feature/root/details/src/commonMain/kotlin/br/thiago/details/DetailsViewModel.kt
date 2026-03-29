package br.thiago.details

import androidx.lifecycle.ViewModel
import br.thiago.shared.domain.RecipesRepository


class DetailsViewModel(
    private val repository: RecipesRepository
): ViewModel() {
    fun getSelectedRecipe(id: Int) = repository.getSelectedRecipe(id)
    fun toggleFavorites(id: Int) = repository.toggleFavorite(id)
}