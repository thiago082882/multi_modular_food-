package br.thiago.home

import androidx.compose.runtime.mutableStateListOf
import br.thiago.shared.domain.Recipe
import br.thiago.shared.domain.RecipesRepository

class FakeRecipesRepository : RecipesRepository() {

    var getAllRecipesCalled = false
        private set

    private val fakeRecipes = mutableStateListOf(
        Recipe(
            id = 1,
            image = "",
            title = "Fluffy Pancakes",
            description = "Soft and fluffy pancakes",
            category = "Breakfast",
            preparationTime = 20,
            ingredients = "Flour, Eggs, Milk",
            instructions = "Mix and cook",
            isFavorite = false
        ),
        Recipe(
            id = 2,
            image = "",
            title = "Pizza",
            description = "Classic cheese pizza",
            category = "Dinner",
            preparationTime = 25,
            ingredients = "Dough, Cheese, Tomato Sauce",
            instructions = "Bake in oven",
            isFavorite = true
        ),
        Recipe(
            id = 3,
            image = "",
            title = "Burger",
            description = "Juicy burger",
            category = "Fast Food",
            preparationTime = 15,
            ingredients = "Beef, Bread, Cheese",
            instructions = "Grill and assemble",
            isFavorite = false
        )
    )

    override fun getAllRecipes() = fakeRecipes.also {
        getAllRecipesCalled = true
    }
}