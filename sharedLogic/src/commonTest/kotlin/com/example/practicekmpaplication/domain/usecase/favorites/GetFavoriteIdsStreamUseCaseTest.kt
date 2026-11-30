package com.example.practicekmpaplication.domain.usecase.favorites

import com.example.practicekmpaplication.fake.FakeFavoriteRepository
import com.example.practicekmpaplication.testutil.testCharacter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests de [GetFavoriteIdsStreamUseCase]. Usa fakes (ver `fake/`) en lugar de dependencias reales.
 */
class GetFavoriteIdsStreamUseCaseTest {

    @Test
    fun convierte_los_favoritos_en_un_conjunto_de_ids() = runTest {
        val repository = FakeFavoriteRepository(listOf(testCharacter(id = 1), testCharacter(id = 7)))

        val ids = GetFavoriteIdsStreamUseCase(repository)().first()

        assertEquals(setOf(1, 7), ids)
    }
}
