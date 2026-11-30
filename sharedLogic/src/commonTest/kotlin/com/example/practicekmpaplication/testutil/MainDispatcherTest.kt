package com.example.practicekmpaplication.testutil

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest

/**
 * Clase base para los tests de ViewModel.
 *
 * `viewModelScope` lanza las corrutinas en `Dispatchers.Main`, que en un test no existe.
 * Antes de cada test se sustituye por un dispatcher de prueba que ejecuta todo al
 * momento (`UnconfinedTestDispatcher`), y después se restaura.
 */
@OptIn(ExperimentalCoroutinesApi::class)
abstract class MainDispatcherTest {

    @BeforeTest
    fun setMainDispatcher() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
    }

    @AfterTest
    fun resetMainDispatcher() {
        Dispatchers.resetMain()
    }
}
