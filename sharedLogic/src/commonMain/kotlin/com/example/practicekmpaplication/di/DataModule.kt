package com.example.practicekmpaplication.di

import com.example.practicekmpaplication.data.datasource.CharacterRemoteDataSource
import com.example.practicekmpaplication.data.datasource.CharacterRemoteDataSourceImpl
import com.example.practicekmpaplication.data.datasource.FavoriteLocalDataSource
import com.example.practicekmpaplication.data.datasource.FavoriteLocalDataSourceImpl
import com.example.practicekmpaplication.data.repository.CharacterRepositoryImpl
import com.example.practicekmpaplication.data.repository.FavoriteRepositoryImpl
import com.example.practicekmpaplication.domain.repository.CharacterRepository
import com.example.practicekmpaplication.domain.repository.FavoriteRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Capa `data`: aquí se **une cada interfaz con su implementación**.
 *
 * Es el único sitio de la app que sabe que `CharacterRepository` es en realidad un
 * `CharacterRepositoryImpl`. El dominio y la interfaz solo ven las interfaces.
 */
val dataModule = module {
    single<CoroutineDispatcher>(IoDispatcher) { Dispatchers.IO }

    // Fuentes de datos
    singleOf(::CharacterRemoteDataSourceImpl) { bind<CharacterRemoteDataSource>() }
    singleOf(::FavoriteLocalDataSourceImpl) { bind<FavoriteLocalDataSource>() }

    // Repositorios. Se escriben con lambda porque el dispatcher se pide por su nombre.
    single<CharacterRepository> { CharacterRepositoryImpl(get(), get(IoDispatcher)) }
    single<FavoriteRepository> { FavoriteRepositoryImpl(get(), get(IoDispatcher)) }
}
