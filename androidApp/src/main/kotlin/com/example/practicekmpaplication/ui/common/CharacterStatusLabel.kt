package com.example.practicekmpaplication.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.example.practicekmpaplication.R
import com.example.practicekmpaplication.domain.model.CharacterStatus

/** Texto traducido del estado vital ("Vivo", "Muerto", "Desconocido"). */
@Composable
fun CharacterStatus.toLabel(): String = when (this) {
    CharacterStatus.ALIVE -> stringResource(R.string.status_alive)
    CharacterStatus.DEAD -> stringResource(R.string.status_dead)
    CharacterStatus.UNKNOWN -> stringResource(R.string.status_unknown)
}

/** Color del punto que acompaña al estado, como en la web de Rick and Morty. */
fun CharacterStatus.toColor(): Color = when (this) {
    CharacterStatus.ALIVE -> Color(0xFF55CC44)
    CharacterStatus.DEAD -> Color(0xFFD63D2E)
    CharacterStatus.UNKNOWN -> Color(0xFF9E9E9E)
}
