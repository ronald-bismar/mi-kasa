package com.nextmacrosystem.mikasa.data

import com.nextmacrosystem.mikasa.R
import com.nextmacrosystem.mikasa.domain.entities.StyleOption

class StylesRepositoryImpl {
    fun getStyles(): List<StyleOption> {
        return listOf(
            StyleOption(
                id = "minimalist",
                name = "Minimalista",
                imageRes = R.drawable.interior_decoration,
                prompt = "Crea una imagen de interior con un estilo minimalista"
            ),
            StyleOption(
                id = "modern",
                name = "Moderno",
                imageRes = R.drawable.exterior_decoration,
                prompt = "Crea una imagen de interior moderna"
            ),
            StyleOption(
                id = "contemporary",
                name = "Contemporaneo",
                imageRes = R.drawable.construction_planning,
                prompt = "Crea una imagen de interior con un estilo contemporaneo"
            )
        )
    }
}