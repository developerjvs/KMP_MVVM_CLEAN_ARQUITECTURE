package com.example.practicekmpaplication.data.repository

import androidx.sqlite.SQLiteException
import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.CharacterStatus
import com.example.practicekmpaplication.fake.FakeFavoriteLocalDataSource
import com.example.practicekmpaplication.testutil.testCharacter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests de [FavoriteRepositoryImpl]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class FavoriteRepositoryImplTest {

    private val dataSource = FakeFavoriteLocalDataSource()

    private fun TestScope.repository() =
        FavoriteRepositoryImpl(dataSource, StandardTestDispatcher(testScheduler))

    @Test
    fun un_favorito_guardado_se_lee_igual_que_se_guardo() = runTest {
        val repository = repository()
        val morty = testCharacter(id = 2, name = "Morty Smith", status = CharacterStatus.DEAD)

        repository.addFavorite(morty)

        assertEquals(listOf(morty), repository.getFavoritesStream().first())
        assertEquals(AppResult.Success(morty), repository.getFavorite(2))
    }

    @Test
    fun getFavorite_devuelve_null_si_no_es_favorito() = runTest {
        assertEquals(AppResult.Success(null), repository().getFavorite(99))
    }

    @Test
    fun removeFavorite_lo_quita_de_la_lista() = runTest {
        val repository = repository()
        repository.addFavorite(testCharacter(id = 1))

        repository.removeFavorite(1)

        assertEquals(emptyList(), repository.getFavoritesStream().first())
    }

    @Test
    fun un_error_de_SQLite_se_convierte_en_AppError_Database() = runTest {
        dataSource.exception = SQLiteException("disco lleno")

        assertEquals(AppResult.Error(AppError.Database), repository().addFavorite(testCharacter()))
    }
}
