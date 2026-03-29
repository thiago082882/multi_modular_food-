package com.example.multi_modular_food

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import br.thiago.RootNavigationGraph
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.KoinContext
@Composable
@Preview
fun App() {
    MaterialTheme {
        KoinContext {
            RootNavigationGraph()
        }
    }
}