package com.example.multi_modular_food.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import androidx.navigation.toRoute
import com.example.multi_modular_food.domain.Person
import com.example.multi_modular_food.presentation.screen.root.bottom_bar.home.details.DetailsScreen
import com.example.multi_modular_food.presentation.screen.root.bottom_bar.home.HomeScreen
import com.example.multi_modular_food.presentation.screen.root.bottom_bar.profile.ProfileScreen
import kotlinx.serialization.json.Json
import kotlin.random.Random

@Composable
fun BottomBarNavGraph(
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        modifier = Modifier
            .padding(
                top = paddingValues.calculateTopPadding(),
                bottom = paddingValues.calculateBottomPadding()
            ),
        navController = navController,
        startDestination = Screen.BottomBarGraph

    ) {
navigation<Screen.BottomBarGraph>(
    startDestination = Screen.Home,
){
    composable<Screen.Home> {
        HomeScreen(
            navigateToDetails = {
                navController.navigate(
                    Screen.Details(
                        id = Random.nextInt(0, 100),
                        person = Person(
                            name = "John",
                            age = 20,
                            address = "New York"
                        ).serializable()

                    )
                )
            }
        )
    }
    composable<Screen.Details> {
        val route = it.toRoute<Screen.Details>()
        val id = route.id
        DetailsScreen(
            id = id,

        )

    }
    composable<Screen.Profile> {
        ProfileScreen()
    }

}

}
}

fun String.deserialize(): Person = Json.decodeFromString(this)