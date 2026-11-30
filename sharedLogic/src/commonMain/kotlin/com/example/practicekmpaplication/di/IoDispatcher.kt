package com.example.practicekmpaplication.di

import org.koin.core.qualifier.named

/**
 * Nombre (qualifier) con el que Koin registra el dispatcher de entrada/salida.
 *
 * Hace falta porque podría haber varios `CoroutineDispatcher` registrados; el nombre
 * indica cuál se quiere: `get(IoDispatcher)`.
 */
val IoDispatcher = named("IoDispatcher")
