package com.nextmacrosystem.mikasa.domain.usecases

import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.content
import java.io.File

private const val TAG = "UnderstandAudioUseCase"

class UnderstandAudioUseCase {
    suspend operator fun invoke(audio: File, apiKey: String): String {
        val generativeModel = GenerativeModel(
            modelName = "gemini-2.0-flash-exp",
            apiKey = apiKey
        )

        val response = generativeModel.generateContent(
            content {
                text("Describe en que consiste este audio en español por favor en unas 20 palabras")
                blob(mimeType = "audio/mpeg", audio.readBytes())
            }
        )

        Log.d(TAG, "Response received: $response")
        return response.text ?: ""
    }
}