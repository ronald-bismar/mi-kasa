package com.nextmacrosystem.mikasa.domain.usecases

import android.content.Context
import android.util.Log
import android.graphics.BitmapFactory
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nextmacrosystem.mikasa.R
import com.nextmacrosystem.mikasa.data.ColorPaletteRepositoryImpl
import com.nextmacrosystem.mikasa.data.StylesRepositoryImpl
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GetInteriorDecorationUseCaseTest {
    @Test
    fun deberia_generar_imagen_interior_con_estilo_y_paleta_de_colores() = runBlocking {
        // Obtener el context de la aplicación de prueba
        val context = ApplicationProvider.getApplicationContext<Context>()

        val fakeBitmap =
            BitmapFactory.decodeResource(context.resources, R.drawable.interior_decoration)
        val styleOption = StylesRepositoryImpl().getStyles().first()
        val colorPalette = ColorPaletteRepositoryImpl().getPalettes().first()
        val apiKey = "AIzaSyAHiuqVW3QGji0aOOOLCAhKp1MixgQVkdM"

        // Invoca el use case
        val result = GetInteriorDecorationUseCase().invoke(fakeBitmap, styleOption, colorPalette, apiKey)
        Log.d("TestResult", "Result message: $result")
        assert(!result.isNullOrEmpty())

    }
}