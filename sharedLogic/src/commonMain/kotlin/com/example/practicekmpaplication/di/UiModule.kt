package com.example.practicekmpaplication.di

import com.example.practicekmpaplication.ui.characterdetail.CharacterDetailViewModel
import com.example.practicekmpaplication.ui.characterlist.CharacterListViewModel
import com.example.practicekmpaplication.ui.favorites.FavoritesViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * ViewModels.
 *
 * `viewModelOf` / `viewModel` los ligan al ciclo de vida de la pantalla: sobreviven a
 * un giro de pantalla y se destruyen al salir de ella.
 *
 * El detalle necesita el id del personaje, que no está registrado en Koin: llega como
 * **parámetro** desde la pantalla (`parametersOf(id)`) y se lee con `params.get()`.
 */
val uiModule = module {
    viewModelOf(::CharacterListViewModel)
    viewModelOf(::FavoritesViewModel)
    viewModel { params ->
        CharacterDetailViewModel(
            characterId = params.get(),
            getCharacterDetail = get(),
            getFavoriteIds = get(),
            toggleFavorite = get(),
        )
    }
}
