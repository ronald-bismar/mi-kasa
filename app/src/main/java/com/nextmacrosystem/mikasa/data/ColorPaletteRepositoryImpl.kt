package com.nextmacrosystem.mikasa.data

import androidx.compose.ui.graphics.Color
import com.nextmacrosystem.mikasa.domain.entities.ColorPalette

class ColorPaletteRepositoryImpl {
    fun getPalettes(): List<ColorPalette> {
        return listOf(
            ColorPalette(
                "palette1", listOf(
                    Color(0xFFFFF8E7), Color(0xFFFFE4B5), Color(0xFFD2B48C),
                    Color(0xFF8B4513), Color(0xFF1C3F5C), Color(0xFF2F5F8F),
                    Color(0xFF4A7BA7), Color(0xFFFFFFFF)
                )
            ),
            ColorPalette(
                "palette2", listOf(
                    Color(0xFFE91E63), Color(0xFFF06292), Color(0xFFFFA07A),
                    Color(0xFFFFD4A3), Color(0xFFFFFFFF), Color(0xFFF5F5F5),
                    Color(0xFFE0E0E0), Color(0xFFBDBDBD)
                )
            )
        )
    }
}