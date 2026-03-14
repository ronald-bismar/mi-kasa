package com.nextmacrosystem.mikasa.domain.usecases

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.asImageOrNull
import com.google.ai.client.generativeai.type.asTextOrNull
import com.google.ai.client.generativeai.type.content
import com.google.ai.client.generativeai.type.generationConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

private const val TAG = "GenerateImageUseCase"

data class GeneratedContent(
    val images: List<Bitmap>,
    val textParts: List<String>
)

class GenerateImageUseCase(private val context: Context) {

    suspend operator fun invoke(
        prompt: String,
        inputImage: File,
        apiKey: String
    ): GeneratedContent = withContext(Dispatchers.IO) {

        val generativeModel = GenerativeModel(
            modelName = "gemini-2.0-flash-exp", // Nota: el modelo de generación de imágenes puede variar
            apiKey = apiKey,
            generationConfig = generationConfig {
                // Configuración para solicitar imagen y texto
                responseMimeType = "application/json" // Puede necesitar ajustes según API
            }
        )

        // Leer la imagen de entrada
        val imageBytes = inputImage.readBytes()

        val response = generativeModel.generateContent(
            content {
                text(prompt)
                blob(mimeType = "image/jpeg", imageBytes)
            }
        )

        val images = mutableListOf<Bitmap>()
        val textParts = mutableListOf<String>()

        // Procesar la respuesta
        response.candidates.firstOrNull()?.content?.parts?.forEach { part ->
            // Procesar partes de texto
            part.asTextOrNull()?.let { text ->
                Log.d(TAG, "Text part: $text")
                textParts.add(text)
            }

//            // Procesar partes de imagen (inline data)
//            part.asImageOrNull()?.let { inlineData ->
//                try {
//                    val bitmap = BitmapFactory.decodeByteArray(
//                        inlineData.data,
//                        0,
//                        inlineData.data.size
//                    )
//                    if (bitmap != null) {
//                        images.add(bitmap)
//                        saveImage(bitmap, "generated_image_${System.currentTimeMillis()}.png")
//                        Log.d(TAG, "Image saved!")
//                    } else {
//                        Log.e(TAG, "Failed to decode image bytes")
//                    }
//                } catch (e: Exception) {
//                    Log.e(TAG, "Error processing image: ${e.message}", e)
//                }
//            }
        }

        if (images.isEmpty() && textParts.isEmpty()) {
            Log.w(TAG, "No content parts returned in response")
        }

        return@withContext GeneratedContent(images, textParts)
    }

    private fun saveImage(bitmap: Bitmap, filename: String): File {
        val file = File(context.getExternalFilesDir(null), filename)
        FileOutputStream(file).use { outputStream ->
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
        }
        Log.d(TAG, "Image saved to: ${file.absolutePath}")
        return file
    }
}