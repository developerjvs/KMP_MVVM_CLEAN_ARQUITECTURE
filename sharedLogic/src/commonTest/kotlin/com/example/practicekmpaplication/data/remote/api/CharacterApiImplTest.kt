package com.example.practicekmpaplication.data.remote.api

import com.example.practicekmpaplication.testutil.characterJson
import com.example.practicekmpaplication.testutil.mockHttpClient
import com.example.practicekmpaplication.testutil.testCharacterDto
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * Tests de [CharacterApiImpl]. Un `MockEngine` de Ktor responde con JSON de ejemplo, sin red.
 */
class CharacterApiImplTest {

    private val jsonHeaders = headersOf(HttpHeaders.ContentType, "application/json")

    @Test
    fun getCharacters_pide_la_ruta_correcta_y_lee_el_JSON() = runTest {
        var requestedUrl = ""
        val api = CharacterApiImpl(
            mockHttpClient { request ->
                requestedUrl = request.url.toString()
                respond("""{ "info": { "count": 2 }, "results": [${characterJson(1)}, ${characterJson(2)}] }""", HttpStatusCode.OK, jsonHeaders)
            }
        )

        val response = api.getCharacters()

        assertEquals("https://rickandmortyapi.com/api/character", requestedUrl)
        assertEquals(listOf(testCharacterDto(id = 1), testCharacterDto(id = 2)), response.results)
    }

    @Test
    fun getCharacter_pide_el_personaje_por_id() = runTest {
        var requestedUrl = ""
        val api = CharacterApiImpl(
            mockHttpClient { request ->
                requestedUrl = request.url.toString()
                respond(characterJson(7), HttpStatusCode.OK, jsonHeaders)
            }
        )

        val character = api.getCharacter(7)

        assertEquals("https://rickandmortyapi.com/api/character/7", requestedUrl)
        assertEquals(testCharacterDto(id = 7), character)
    }
}
