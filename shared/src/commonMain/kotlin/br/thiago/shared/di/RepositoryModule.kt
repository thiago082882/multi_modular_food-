package br.thiago.shared.di

import br.thiago.shared.domain.RecipesRepository
import org.koin.dsl.module

val repositoryModule = module {
    single { RecipesRepository() }
}