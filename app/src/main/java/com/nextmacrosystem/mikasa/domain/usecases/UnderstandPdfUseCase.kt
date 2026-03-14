package com.nextmacrosystem.mikasa.domain.usecases

import android.util.Base64
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

private const val TAG = "UnderstandPdfHttpUseCase"

class UnderstandPdfUseCase {
    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    suspend operator fun invoke(pdfUrl: String, apiKey: String): String {
        return withContext(Dispatchers.IO) {
            // 1. Descargar el PDF
            val pdfData = downloadPdf(pdfUrl)

            // 2. Convertir a Base64
            val base64Pdf = Base64.encodeToString(pdfData, Base64.NO_WRAP)

            // 3. Crear el JSON request según la API de Gemini
            val requestBody = createGeminiRequest(base64Pdf)

            // 4. Hacer la petición HTTP a Gemini API
            val response = callGeminiApi(requestBody, apiKey)

            Log.d(TAG, "Response received: $response")
            return@withContext response
        }
    }

    private fun downloadPdf(url: String): ByteArray {
        val request = Request.Builder()
            .url(url)
            .build()

        httpClient.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                throw IOException("Error descargando PDF: ${response.code}")
            }
            return response.body?.bytes()
                ?: throw IOException("El PDF descargado está vacío")
        }
    }

    private fun createGeminiRequest(base64Pdf: String): String {
        val json = JSONObject().apply {
            put("contents", JSONArray().apply {
                put(JSONObject().apply {
                    put("parts", JSONArray().apply {
                        // Primero el PDF
                        put(JSONObject().apply {
                            put("inline_data", JSONObject().apply {
                                put("mime_type", "application/pdf")
                                put("data", base64Pdf)
                            })
                        })
                        // Luego el prompt de texto
                        put(JSONObject().apply {
                            put("text", "Explicame este documento en español por favor en unas 20 palabras")
                        })
                    })
                })
            })
        }

        return json.toString()
    }

    private fun callGeminiApi(requestBody: String, apiKey: String): String {
        val url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash-exp:generateContent?key=$apiKey"

        val request = Request.Builder()
            .url(url)
            .post(requestBody.toRequestBody("application/json".toMediaType()))
            .addHeader("Content-Type", "application/json")
            .build()

        httpClient.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                val errorBody = response.body?.string() ?: "No error details"
                Log.e(TAG, "Error en API: ${response.code} - $errorBody")
                throw IOException("Error llamando a Gemini API: ${response.code}\n$errorBody")
            }

            val responseBody = response.body?.string()
                ?: throw IOException("Respuesta vacía de Gemini API")

            return parseGeminiResponse(responseBody)
        }
    }

    private fun parseGeminiResponse(responseBody: String): String {
        try {
            val json = JSONObject(responseBody)

            // Estructura: candidates[0].content.parts[0].text
            val candidates = json.getJSONArray("candidates")
            if (candidates.length() == 0) {
                return "No se generó contenido"
            }

            val firstCandidate = candidates.getJSONObject(0)
            val content = firstCandidate.getJSONObject("content")
            val parts = content.getJSONArray("parts")

            val textBuilder = StringBuilder()
            for (i in 0 until parts.length()) {
                val part = parts.getJSONObject(i)
                if (part.has("text")) {
                    textBuilder.append(part.getString("text"))
                }
            }

            return textBuilder.toString()
        } catch (e: Exception) {
            Log.e(TAG, "Error parseando respuesta: ${e.message}", e)
            Log.e(TAG, "Response body: $responseBody")
            throw IOException("Error parseando respuesta de Gemini: ${e.message}")
        }
    }
}