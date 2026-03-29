package br.thiago.details

import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DetailsViewModelTest {

    private lateinit var repository: FakeRecipesRepository
    private lateinit var viewModel: DetailsViewModel

    @BeforeTest
    fun setup() {
        repository = FakeRecipesRepository()
        viewModel = DetailsViewModel(repository)
    }

    @Test
    fun shouldReturnSelectedRecipeById() {
        val result = viewModel.getSelectedRecipe(1)

        assertEquals(1, result.id)
        assertEquals("Fluffy Pancakes", result.title)
        assertFalse(result.isFavorite)
    }

    @Test
    fun shouldToggleFavoriteFromFalseToTrue() {
        val before = viewModel.getSelectedRecipe(1)
        assertFalse(before.isFavorite)

        viewModel.toggleFavorites(1)

        val after = viewModel.getSelectedRecipe(1)
        assertTrue(after.isFavorite)
    }

    @Test
    fun shouldToggleFavoriteFromTrueToFalse() {
        val before = viewModel.getSelectedRecipe(2)
        assertTrue(before.isFavorite)

        viewModel.toggleFavorites(2)

        val after = viewModel.getSelectedRecipe(2)
        assertFalse(after.isFavorite)
    }

    @Test
    fun shouldCallRepositoryWhenToggleFavoritesIsInvoked() {
        viewModel.toggleFavorites(1)

        assertTrue(repository.toggleFavoriteCalled)
    }


}