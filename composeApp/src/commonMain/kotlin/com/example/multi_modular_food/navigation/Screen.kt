package com.example.multi_modular_food.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {

    @Serializable
    data object Root : Screen()
    @Serializable
    data object BottomBarGraph : Screen()
    @Serializable
    data object Home : Screen()
    @Serializable
    data class Details(
        val id: Int=0,
        val person : String
    ) : Screen()
    @Serializable
    object Settings : Screen()
    @Serializable
    data object  Profile : Screen()

}



