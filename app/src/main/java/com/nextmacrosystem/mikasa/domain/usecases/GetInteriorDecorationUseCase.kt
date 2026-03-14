package com.nextmacrosystem.mikasa.domain.usecases

import android.graphics.Bitmap
import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.asImageOrNull
import com.google.ai.client.generativeai.type.content
import com.google.ai.client.generativeai.type.asTextOrNull
import com.nextmacrosystem.mikasa.domain.entities.ColorPalette
import com.nextmacrosystem.mikasa.domain.entities.StyleOption

private const val TAG = "GetInteriorDecorationUseCase"

class GetInteriorDecorationUseCase {
    suspend operator fun invoke(
        bitMap: Bitmap,
        styleOption: StyleOption,
        colorPalette: ColorPalette,
        apiKey: String
    ): String? {
        val generativeModel = GenerativeModel(
            modelName = "gemini-2.0-flash",
            apiKey = apiKey
        )

        val response = generativeModel.generateContent(
            content {
                image(image = bitMap)
                text("Puedes describirme esta imagen?")
            }
        )

        Log.d(TAG, "Response received: $response")

        // Log all parts of the response to see their types
        response.candidates.forEach { candidate ->
            candidate.content.parts.forEach { part ->
                Log.d(TAG, "Part found: $part")
                if(part.asTextOrNull() != null)
                    Log.d(TAG, "Part text: ${part.asTextOrNull()}")
                else if(part.asImageOrNull() != null)
                    Log.d(TAG, "Part inlineData: ${part.asImageOrNull()}")
                // You can add logic here to check if a part is an image
                // For example, by checking for `part.inlineData` if the model supported it.
            }
        }

        return response.text
    }
}