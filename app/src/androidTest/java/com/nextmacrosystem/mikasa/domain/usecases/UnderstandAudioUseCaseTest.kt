package com.nextmacrosystem.mikasa.domain.usecases

import android.content.Context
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
class UnderstandAudioUseCaseTest {

    @Test
    fun deberia_describir_contenido_de_audio_en_espaniol(){
        runBlocking {
            // Obtener el context de la aplicación de prueba
            val context = ApplicationProvider.getApplicationContext<Context>()

            // Copiar el archivo de audio de recursos a un archivo temporal
            val audioFile = createTempAudioFile(context)
            val apiKey = "AIzaSyB0BAQcZUJ1qSTOwu9bEKU4ZTR7EVKtTcE"

            // Invoca el use case
            val result = UnderstandAudioUseCase().invoke(audioFile, apiKey)

            Log.d("TestResult", "Audio description: $result")

            // Verificaciones
            assert(result.isNotEmpty()) { "La descripción no debería estar vacía" }
            assert(result.split(" ").size <= 25) { "La descripción debería tener aproximadamente 20 palabras" }

            // Limpiar
            audioFile.delete()
        }
    }

    private fun createTempAudioFile(context: Context): File {
        // Crea un archivo temporal y copia el audio de recursos
        val tempFile = File(context.cacheDir, "test_audio.mp3")

        context.resources.openRawResource(R.raw.bruno_mars).use { input ->
            FileOutputStream(tempFile).use { output ->
                input.copyTo(output)
            }
        }

        return tempFile
    }
}