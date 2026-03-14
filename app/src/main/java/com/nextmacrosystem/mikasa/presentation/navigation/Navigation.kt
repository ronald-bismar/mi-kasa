package com.nextmacrosystem.mikasa.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Screen : NavKey {
    @Serializable
    data object Home : Screen()

    @Serializable
    data object InteriorDecoration : Screen()

    // Opcional: Si InteriorDecorationScreen necesitara un ID, sería un data class
    // @Serializable data class InteriorDecorationDetail(val id: String) : Screen()
}