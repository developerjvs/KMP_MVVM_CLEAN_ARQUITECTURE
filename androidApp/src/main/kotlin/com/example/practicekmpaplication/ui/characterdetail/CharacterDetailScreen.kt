package com.example.practicekmpaplication.ui.characterdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.practicekmpaplication.R
import com.example.practicekmpaplication.domain.model.Character
import com.example.practicekmpaplication.domain.model.CharacterStatus
import com.example.practicekmpaplication.ui.common.toLabel
import com.example.practicekmpaplication.ui.common.toMessage
import com.example.practicekmpaplication.ui.components.CharacterImage
import com.example.practicekmpaplication.ui.components.FavoriteButton
import com.example.practicekmpaplication.ui.components.FavoriteErrorSnackbarEffect
import com.example.practicekmpaplication.ui.components.LoadingView
import com.example.practicekmpaplication.ui.components.MessageView
import com.example.practicekmpaplication.ui.theme.RickAndMortyTheme
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

/**
 * Pantalla **Detalle de personaje**.
 *
 * [CharacterDetailRoute] pide el ViewModel pasándole el id como parámetro de Koin
 * (`parametersOf(characterId)`); ver `di/UiModule.kt` en `sharedLogic`.
 */
@Composable
fun CharacterDetailRoute(
    characterId: Int,
    onBack: () -> Unit,
    viewModel: CharacterDetailViewModel = koinViewModel { parametersOf(characterId) },
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    CharacterDetailScreen(
        uiState = uiState,
        onBack = onBack,
        onFavoriteClick = viewModel::onFavoriteClick,
        onRetry = viewModel::retry,
        onFavoriteErrorShown = viewModel::onFavoriteErrorShown,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(
    uiState: CharacterDetailUiState,
    onBack: () -> Unit,
    onFavoriteClick: () -> Unit,
    onRetry: () -> Unit,
    onFavoriteErrorShown: () -> Unit,
) {
    val snackbarHostState = remember { SnackbarHostState() }
    FavoriteErrorSnackbarEffect(uiState.favoriteError, snackbarHostState, onFavoriteErrorShown)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(uiState.character?.name.orEmpty(), maxLines = 1, overflow = TextOverflow.Ellipsis)
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), stringResource(R.string.action_back))
                    }
                },
                actions = {
                    if (uiState.character != null) {
                        FavoriteButton(isFavorite = uiState.isFavorite, onClick = onFavoriteClick)
                    }
                },
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        val contentModifier = Modifier.padding(padding)
        // Copia local: el smart cast no funciona sobre propiedades de otro módulo (sharedLogic).
        val character = uiState.character
        when {
            uiState.isLoading -> LoadingView(contentModifier)
            character != null -> CharacterDetailContent(character, contentModifier)
            else -> MessageView(
                message = uiState.error?.toMessage().orEmpty(),
                onRetry = onRetry,
                modifier = contentModifier,
            )
        }
    }
}

@Composable
private fun CharacterDetailContent(character: Character, modifier: Modifier = Modifier) {
    Column(modifier = modifier.verticalScroll(rememberScrollState())) {
        CharacterImage(
            imageUrl = character.imageUrl,
            contentDescription = character.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f),
        )
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(character.name, style = MaterialTheme.typography.headlineMedium)
            DetailRow(stringResource(R.string.detail_status), character.status.toLabel())
            DetailRow(stringResource(R.string.detail_species), character.species)
            DetailRow(stringResource(R.string.detail_gender), character.gender)
            DetailRow(stringResource(R.string.detail_origin), character.origin)
            DetailRow(stringResource(R.string.detail_location), character.location)
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        Text(value, style = MaterialTheme.typography.bodyLarge)
        HorizontalDivider(Modifier.padding(top = 8.dp))
    }
}

@Preview
@Composable
private fun CharacterDetailScreenPreview() {
    RickAndMortyTheme {
        CharacterDetailScreen(
            uiState = CharacterDetailUiState(
                isLoading = false,
                character = Character(
                    1, "Rick Sanchez", CharacterStatus.ALIVE, "Human", "Male",
                    "Earth (C-137)", "Citadel of Ricks", "",
                ),
                isFavorite = true,
            ),
            onBack = {},
            onFavoriteClick = {},
            onRetry = {},
            onFavoriteErrorShown = {},
        )
    }
}
