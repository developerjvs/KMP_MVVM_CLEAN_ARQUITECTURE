package com.example.practicekmpaplication.di

import com.example.practicekmpaplication.domain.usecase.characterdetail.GetCharacterDetailUseCase
import com.example.practicekmpaplication.domain.usecase.characterlist.GetCharactersUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.GetFavoriteIdsStreamUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.GetFavoritesStreamUseCase
import com.example.practicekmpaplication.domain.usecase.favorites.ToggleFavoriteUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

/**
 * Casos de uso.
 *
 * `factoryOf` crea una instancia **nueva cada vez** que alguien la pide: los casos de
 * uso no guardan estado, así que no hace falta compartirlos (a diferencia de `single`).
 */
val domainModule = module {
    factoryOf(::GetCharactersUseCase)
    factoryOf(::GetCharacterDetailUseCase)
    factoryOf(::GetFavoritesStreamUseCase)
    factoryOf(::GetFavoriteIdsStreamUseCase)
    factoryOf(::ToggleFavoriteUseCase)
}
