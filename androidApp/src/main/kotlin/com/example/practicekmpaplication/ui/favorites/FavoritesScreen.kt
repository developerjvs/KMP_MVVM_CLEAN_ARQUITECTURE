package com.example.practicekmpaplication.ui.favorites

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
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.ui.components.CharacterCard
import com.example.practicekmpaplication.ui.components.FavoriteErrorSnackbarEffect
import com.example.practicekmpaplication.ui.components.LoadingView
import com.example.practicekmpaplication.ui.components.MessageView
import com.example.practicekmpaplication.ui.theme.RickAndMortyTheme
import org.koin.compose.viewmodel.koinViewModel

/**
 * Pestaña **Favoritos**: los personajes guardados en Room. Funciona sin conexión.
 *
 * Igual que las demás pantallas: [FavoritesRoute] conecta el ViewModel y
 * [FavoritesScreen] solo dibuja.
 */
@Composable
fun FavoritesRoute(
    onCharacterClick: (Int) -> Unit,
    viewModel: FavoritesViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    FavoritesScreen(
        uiState = uiState,
        onCharacterClick = onCharacterClick,
        onFavoriteClick = viewModel::onFavoriteClick,
        onFavoriteErrorShown = viewModel::onFavoriteErrorShown,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    uiState: FavoritesUiState,
    onCharacterClick: (Int) -> Unit,
    onFavoriteClick: (Character) -> Unit,
    onFavoriteErrorShown: () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    FavoriteErrorSnackbarEffect(uiState.favoriteError, snackbarHostState, onFavoriteErrorShown)

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.favorites_title)) }) },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        val contentModifier = Modifier.padding(padding)
        when {
            uiState.isLoading -> LoadingView(contentModifier)
            uiState.favorites.isEmpty() -> MessageView(
                message = stringResource(R.string.favorites_empty),
                modifier = contentModifier,
            )
            else -> LazyColumn(
                modifier = contentModifier,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(uiState.favorites, key = { it.id }) { character ->
                    CharacterCard(
                        character = character,
                        isFavorite = true,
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
private fun FavoritesScreenEmptyPreview() {
    RickAndMortyTheme {
        FavoritesScreen(
            uiState = FavoritesUiState(isLoading = false),
            onCharacterClick = {},
            onFavoriteClick = {},
            onFavoriteErrorShown = {},
        )
    }
}
