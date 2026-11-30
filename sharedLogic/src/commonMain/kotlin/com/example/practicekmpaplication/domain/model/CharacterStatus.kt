package com.example.practicekmpaplication.domain.model

/**
 * Estado vital de un personaje.
 *
 * La API lo envía como texto ("Alive", "Dead", "unknown"). Convertirlo a un enum en el
 * mapper permite que el resto de la app trabaje con valores seguros en vez de cadenas.
 */
enum class CharacterStatus {
    ALIVE,
    DEAD,
    UNKNOWN,
}
