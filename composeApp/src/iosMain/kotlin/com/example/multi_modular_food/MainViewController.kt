package com.example.multi_modular_food

import androidx.compose.ui.window.ComposeUIViewController
import com.example.multi_modular_food.di.initializeKoin


fun MainViewController() = ComposeUIViewController(
    configure = { initializeKoin() }
) { App() }