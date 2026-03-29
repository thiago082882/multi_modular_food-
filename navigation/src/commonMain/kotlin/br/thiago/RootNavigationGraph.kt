package br.thiago


import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.thiago.root.RootScreen
import br.thiago.settings.SettingsScreen
import br.thiago.shared.navigation.Screen


@Composable
fun RootNavigationGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Screen.Root
    ) {
        composable<Screen.Root> {
            RootScreen(
                navigateToSettings = {
                    navController.navigate(Screen.Settings)
                }
            )
        }
        composable<Screen.Settings> {
            SettingsScreen(
                navigateBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}