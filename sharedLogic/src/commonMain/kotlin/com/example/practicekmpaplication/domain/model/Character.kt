package com.example.practicekmpaplication.domain.model

/**
 * Personaje de Rick and Morty tal y como lo entiende la app (modelo de dominio).
 *
 * Es Kotlin puro: no sabe nada de JSON, de Room ni de Compose. Los datos que llegan
 * de la API (`CharacterDto`) o de la base de datos (`FavoriteCharacterEntity`) se
 * convierten a este modelo en la capa `data`, mediante los mappers.
 */
data class Character(
    val id: Int,
    val name: String,
    val status: CharacterStatus,
    val species: String,
    val gender: String,
    val origin: String,
    val location: String,
    val imageUrl: String,
)
