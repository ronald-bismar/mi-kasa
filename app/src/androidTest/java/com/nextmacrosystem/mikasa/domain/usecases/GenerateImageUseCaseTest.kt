package com.nextmacrosystem.mikasa.domain.usecases

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.nextmacrosystem.mikasa.R
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.io.FileOutputStream

@RunWith(AndroidJUnit4::class)
class GenerateImageUseCaseTest {

    @Test
    fun deberia_generar_contenido_con_imagen_y_texto(){
        runBlocking {
            // Obtener el context de la aplicación de prueba
            val context = ApplicationProvider.getApplicationContext<Context>()

            // Crear un archivo temporal con una imagen de prueba
            val inputImageFile = createTempImageFile(context)

            val prompt = "Describe esta imagen en español y genera una versión artística"
            val apiKey = "AIzaSyAHiuqVW3QGji0aOOOLCAhKp1MixgQVkdM"

            // Invoca el use case
            val result = GenerateImageUseCase(context).invoke(prompt, inputImageFile, apiKey)

            Log.d("TestResult", "Generated images count: ${result.images.size}")
            Log.d("TestResult", "Generated text parts count: ${result.textParts.size}")

            result.textParts.forEach { text ->
                Log.d("TestResult", "Text part: $text")
            }

            // Verificaciones
            assert(result.textParts.isNotEmpty() || result.images.isNotEmpty()) {
                "Debería haber al menos texto o imágenes generadas"
            }

            if (result.textParts.isNotEmpty()) {
                assert(result.textParts.first().isNotEmpty()) {
                    "El texto generado no debería estar vacío"
                }
            }

            if (result.images.isNotEmpty()) {
                result.images.forEach { bitmap ->
                    assert(bitmap.width > 0 && bitmap.height > 0) {
                        "La imagen generada debería tener dimensiones válidas"
                    }
                    Log.d("TestResult", "Image dimensions: ${bitmap.width}x${bitmap.height}")
                }
            }

            // Limpiar
            inputImageFile.delete()
        }

    }
    @Test
    fun deberia_manejar_prompt_simple_correctamente() {
        runBlocking {
            val context = ApplicationProvider.getApplicationContext<Context>()
            val inputImageFile = createTempImageFile(context)

            val prompt = "¿Qué ves en esta imagen?"
            val apiKey = "AIzaSyAHiuqVW3QGji0aOOOLCAhKp1MixgQVkdM"

            val result = GenerateImageUseCase(context).invoke(prompt, inputImageFile, apiKey)

            Log.d("TestResult", "Simple prompt result - Text parts: ${result.textParts.size}")

            // Debería generar al menos texto descriptivo
            assert(result.textParts.isNotEmpty()) {
                "Debería generar al menos una descripción de texto"
            }

            inputImageFile.delete()
        }

    }
    @Test
    fun deberia_procesar_imagen_de_alta_resolucion() {
        runBlocking {
            val context = ApplicationProvider.getApplicationContext<Context>()

            // Crear una imagen de alta resolución
            val highResBitmap = Bitmap.createBitmap(2048, 2048, Bitmap.Config.ARGB_8888)
            val inputImageFile = File(context.cacheDir, "high_res_test.jpg")

            FileOutputStream(inputImageFile).use { out ->
                highResBitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
            }

            val prompt = "Analiza esta imagen"
            val apiKey = "AIzaSyAHiuqVW3QGji0aOOOLCAhKp1MixgQVkdM"

            val result = GenerateImageUseCase(context).invoke(prompt, inputImageFile, apiKey)

            Log.d("TestResult", "High-res image processed successfully")
            assert(result.textParts.isNotEmpty() || result.images.isNotEmpty())

            inputImageFile.delete()
            highResBitmap.recycle()
        }

    }
    private fun createTempImageFile(context: Context): File {
        // Decodificar la imagen de recursos
        val bitmap = BitmapFactory.decodeResource(
            context.resources,
            R.drawable.interior_decoration
        )

        // Crear archivo temporal
        val tempFile = File(context.cacheDir, "test_input_image.jpg")

        // Guardar el bitmap como JPEG
        FileOutputStream(tempFile).use { out ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)
        }

        return tempFile
    }
}