package com.example.practicekmpaplication.domain.usecase.characterlist

import com.example.practicekmpaplication.domain.model.AppResult
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.repository.CharacterRepository

/**
 * Caso de uso: obtener la lista de personajes.
 *
 * Hoy solo delega en el repositorio, y aun así existe: el ViewModel nunca habla con
 * un repositorio directamente. Si mañana hay que ordenar o filtrar la lista, se hace
 * aquí sin cambiar el ViewModel.
 */
class GetCharactersUseCase(
    private val characterRepository: CharacterRepository,
) {
    suspend operator fun invoke(): AppResult<List<Character>> =
        characterRepository.getCharacters()
}
