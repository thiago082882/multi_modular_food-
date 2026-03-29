package com.example.multi_modular_food.di


import br.thiago.di.koinModules
import br.thiago.shared.di.repositoryModule
import org.koin.core.context.startKoin

fun initializeKoin() {
    startKoin {
        modules(repositoryModule, koinModules)
    }
}