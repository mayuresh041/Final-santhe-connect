package com.santheconnect.app.data.remote

import com.google.ai.client.generativeai.GenerativeModel
import com.santheconnect.app.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GeminiService @Inject constructor() {
    
    // Fallback if key is not provided
    private val apiKey = "YOUR_GEMINI_API_KEY" // TODO: Read from BuildConfig.GEMINI_API_KEY in a real app

    private val generativeModel = GenerativeModel(
        modelName = "gemini-pro",
        apiKey = apiKey
    )

    suspend fun generateTags(description: String): List<String> = withContext(Dispatchers.IO) {
        try {
            if (apiKey == "YOUR_GEMINI_API_KEY") {
                // Return dummy tags if key is not set
                return@withContext listOf("local", "culture", "karnataka")
            }
            
            val prompt = "Based on this description of a location in Karnataka: '$description', " +
                    "generate exactly 3 short tags (1-2 words each) that describe it best. " +
                    "Return ONLY the tags separated by commas, no other text."
                    
            val response = generativeModel.generateContent(prompt)
            val text = response.text ?: ""
            
            text.split(",")
                .map { it.trim().lowercase() }
                .filter { it.isNotEmpty() }
                .take(3)
        } catch (e: Exception) {
            e.printStackTrace()
            listOf("local", "explore", "karnataka") // fallback
        }
    }
}
