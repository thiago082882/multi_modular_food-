package br.thiago.home

import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class HomeViewModelTest {

    private lateinit var repository: FakeRecipesRepository
    private lateinit var viewModel: HomeViewModel

    @BeforeTest
    fun setup() {
        repository = FakeRecipesRepository()
        viewModel = HomeViewModel(repository)
    }

    @Test
    fun shouldReturnAllRecipes() {
        val result = viewModel.getAllRecipes()

        assertEquals(3, result.size)
    }

    @Test
    fun shouldReturnFirstRecipeCorrectly() {
        val result = viewModel.getAllRecipes()

        assertEquals(1, result.first().id)
        assertEquals("Fluffy Pancakes", result.first().title)
    }

    @Test
    fun shouldContainFavoriteRecipe() {
        val result = viewModel.getAllRecipes()

        assertTrue(result.any { it.isFavorite })
    }

    @Test
    fun shouldCallRepositoryWhenGettingAllRecipes() {
        viewModel.getAllRecipes()

        assertTrue(repository.getAllRecipesCalled)
    }
}