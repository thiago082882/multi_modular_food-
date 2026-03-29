package br.thiago.details

import br.thiago.shared.domain.Recipe
import br.thiago.shared.domain.RecipesRepository

class FakeRecipesRepository : RecipesRepository() {

    var toggleFavoriteCalled = false
        private set

    private val fakeRecipes = mutableListOf(
        Recipe(
            id = 0,
            image = "image_0",
            title = "Spaghetti Carbonara",
            description = "Classic Italian pasta dish",
            category = "Pasta",
            preparationTime = 25,
            ingredients = "Spaghetti, Eggs, Parmesan",
            instructions = "Cook and mix",
            isFavorite = false
        ),
        Recipe(
            id = 1,
            image = "image_1",
            title = "Fluffy Pancakes",
            description = "Soft and fluffy pancakes",
            category = "Breakfast",
            preparationTime = 20,
            ingredients = "Flour, Milk, Eggs",
            instructions = "Mix and fry",
            isFavorite = false
        ),
        Recipe(
            id = 2,
            image = "image_2",
            title = "Chicken Tacos",
            description = "Spicy chicken tacos",
            category = "Mexican",
            preparationTime = 30,
            ingredients = "Chicken, Taco Shells",
            instructions = "Cook and assemble",
            isFavorite = true
        )
    )

    override fun getSelectedRecipe(id: Int): Recipe {
        return fakeRecipes.first { it.id == id }
    }

    override fun toggleFavorite(recipeId: Int) {
        toggleFavoriteCalled = true

        val index = fakeRecipes.indexOfFirst { it.id == recipeId }
        if (index != -1) {
            val recipe = fakeRecipes[index]
            fakeRecipes[index] = recipe.copy(isFavorite = !recipe.isFavorite)
        }
    }
}