package com.nextmacrosystem.mikasa.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.nextmacrosystem.mikasa.presentation.screens.HomeScreen
import com.nextmacrosystem.mikasa.presentation.screens.InteriorDecorationScreen

@Composable
fun NavigationHost(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Screen.Home)

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        // ⬅️ Define la acción para el botón de retroceso (pop from stack).
        onBack = { backStack.removeLastOrNull() },

        entryProvider = entryProvider {
            // Caso 1: Mapear la clave Home al composable HomeScreen
            entry<Screen.Home> {
                HomeScreen(
                    onNavigateToNewScreen = { newScreen ->
                        backStack.add(newScreen)
                    }
                )
            }

            // Caso 2: Mapear la clave InteriorDecoration a la pantalla de destino.
            entry<Screen.InteriorDecoration> {
                InteriorDecorationScreen()
            }

            // Si necesitaras un destino por defecto (opcional):
            // else -> NavEntry(Unit) { Text("Unknown route: $route") }
        }
    )
}