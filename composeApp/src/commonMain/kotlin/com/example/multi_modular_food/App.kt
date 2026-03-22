package com.example.multi_modular_food

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.multi_modular_food.navigation.RootNavGraph

@Composable
@Preview
fun App() {
    MaterialTheme {
        RootNavGraph(
            navController = rememberNavController()
        )

    }
}