package com.example.practicekmpaplication.ui.characterlist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.practicekmpaplication.R
import com.example.practicekmpaplication.domain.model.AppError
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.model.CharacterStatus
import com.example.practicekmpaplication.ui.common.toMessage
import com.example.practicekmpaplication.ui.components.CharacterCard
import com.example.practicekmpaplication.ui.components.FavoriteErrorSnackbarEffect
import com.example.practicekmpaplication.ui.components.LoadingView
import com.example.practicekmpaplication.ui.components.MessageView
import com.example.practicekmpaplication.ui.theme.RickAndMortyTheme
import org.koin.compose.viewmodel.koinViewModel

/**
 * Pantalla **Lista de personajes**, dividida en dos funciones:
 *
 * - [CharacterListRoute]: conoce el ViewModel. Lo pide a Koin (`koinViewModel()`),
 *   observa su estado y conecta las acciones.
 * - [CharacterListScreen]: sin estado. Solo recibe `uiState` y lambdas, así que se
 *   puede previsualizar y probar sin Koin ni red.
 *
 * Recibe la navegación como lambda ([onCharacterClick]); nunca el `NavController`.
 */
@Composable
fun CharacterListRoute(
    onCharacterClick: (Int) -> Unit,
    viewModel: CharacterListViewModel = koinViewModel(),
) {
    // collectAsStateWithLifecycle deja de observar cuando la app pasa a segundo plano.
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CharacterListScreen(
        uiState = uiState,
        onCharacterClick = onCharacterClick,
        onFavoriteClick = viewModel::onFavoriteClick,
        onRetry = viewModel::retry,
        onFavoriteErrorShown = viewModel::onFavoriteErrorShown,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(
    uiState: CharacterListUiState,
    onCharacterClick: (Int) -> Unit,
    onFavoriteClick: (Character) -> Unit,
    onRetry: () -> Unit,
    onFavoriteErrorShown: () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    FavoriteErrorSnackbarEffect(uiState.favoriteError, snackbarHostState, onFavoriteErrorShown)

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.characters_title)) }) },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        val contentModifier = Modifier.padding(padding)
        // Copia local: el smart cast no funciona sobre propiedades de otro módulo (sharedLogic).
        val error = uiState.error
        when {
            uiState.isLoading -> LoadingView(contentModifier)
            error != null -> MessageView(
                message = error.toMessage(),
                onRetry = onRetry,
                modifier = contentModifier,
            )
            else -> LazyColumn(
                modifier = contentModifier,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // `key` ayuda a Compose a reutilizar cada fila aunque cambie la lista.
                items(uiState.characters, key = { it.id }) { character ->
                    CharacterCard(
                        character = character,
                        isFavorite = character.id in uiState.favoriteIds,
                        onClick = { onCharacterClick(character.id) },
                        onFavoriteClick = { onFavoriteClick(character) },
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun CharacterListScreenPreview() {
    val characters = listOf(
        Character(1, "Rick Sanchez", CharacterStatus.ALIVE, "Human", "Male", "Earth", "Citadel", ""),
        Character(2, "Morty Smith", CharacterStatus.ALIVE, "Human", "Male", "Earth", "Earth", ""),
        Character(3, "Birdperson", CharacterStatus.DEAD, "Bird-Person", "Male", "Bird World", "Planet Squanch", ""),
    )
    RickAndMortyTheme {
        CharacterListScreen(
            uiState = CharacterListUiState(isLoading = false, characters = characters, favoriteIds = setOf(2)),
            onCharacterClick = {},
            onFavoriteClick = {},
            onRetry = {},
            onFavoriteErrorShown = {},
        )
    }
}

@Preview
@Composable
private fun CharacterListScreenErrorPreview() {
    RickAndMortyTheme {
        CharacterListScreen(
            uiState = CharacterListUiState(isLoading = false, error = AppError.Network),
            onCharacterClick = {},
            onFavoriteClick = {},
            onRetry = {},
            onFavoriteErrorShown = {},
        )
    }
}
