package br.thiago.di

import br.thiago.details.DetailsViewModel
import br.thiago.home.HomeViewModel
import com.example.saved.SavedViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val koinModules = module {
    viewModel { HomeViewModel(repository = get()) }
    viewModel { DetailsViewModel(repository = get()) }
    viewModel { SavedViewModel(repository = get()) }
}