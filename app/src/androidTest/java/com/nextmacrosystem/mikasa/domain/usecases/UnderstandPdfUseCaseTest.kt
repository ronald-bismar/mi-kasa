package com.nextmacrosystem.mikasa.domain.usecases

import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class UnderstandPdfUseCaseTest {

    @Test
    fun deberia_descargar_y_explicar_pdf_desde_url() = runBlocking {
        // URL de un PDF público para testing
        val pdfUrl = "https://discovery.ucl.ac.uk/id/eprint/10089234/1/343019_3_art_0_py4t4l_convrt.pdf"
        val apiKey = "AIzaSyB0BAQcZUJ1qSTOwu9bEKU4ZTR7EVKtTcE"

        // Invoca el use case
        val result = UnderstandPdfUseCase().invoke(pdfUrl, apiKey)

        Log.d("TestResult", "PDF explanation: $result")

        // Verificaciones
        assert(result.isNotEmpty()) { "La explicación no debería estar vacía" }
        assert(result.split(" ").size <= 25) { "La explicación debería tener aproximadamente 20 palabras" }
    }

    @Test
    fun deberia_lanzar_excepcion_cuando_url_es_invalida() = runBlocking {
        val invalidUrl = "https://invalid-url-that-does-not-exist.com/fake.pdf"
        val apiKey = "AIzaSyB0BAQcZUJ1qSTOwu9bEKU4ZTR7EVKtTcE"

        try {
            UnderstandPdfUseCase().invoke(invalidUrl, apiKey)
            assert(false) { "Debería haber lanzado una excepción" }
        } catch (e: Exception) {
            Log.d("TestResult", "Excepción esperada: ${e.message}")
            assert(e.message?.contains("Error descargando PDF") == true ||
                    e.message?.contains("Failed to connect") == true)
        }
    }

    @Test
    fun deberia_explicar_pdf_corto_correctamente() = runBlocking {
        // URL de un PDF más pequeño para testing rápido
        val pdfUrl = "https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf"
        val apiKey = "AIzaSyAHiuqVW3QGji0aOOOLCAhKp1MixgQVkdM"

        val result = UnderstandPdfUseCase().invoke(pdfUrl, apiKey)

        Log.d("TestResult", "Short PDF explanation: $result")
        assert(result.isNotEmpty())
    }
}