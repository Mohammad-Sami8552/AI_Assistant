package com.sami.aiassistant

import android.content.Context
import com.google.mediapipe.tasks.genai.llminference.LlmInference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext

class OnDeviceLlmManager(private val context: Context) {

    private var llmInference: LlmInference? = null
    suspend fun initializeModel(modelPath: String) {
        withContext(Dispatchers.IO) {
            if(llmInference == null) {
                val options = LlmInference.LlmInferenceOptions.builder()
                    .setModelPath(modelPath)
                    .setMaxTokens(512)
                    .setTemperature(0.7f)
                    .build()

                llmInference = LlmInference.createFromOptions(context, options)
            }
        }
    }

    // Stream responses back to the UI in real-time
    fun generateResponseStream(prompt: String): Flow<String> = flow {
        val inference = llmInference ?: throw IllegalStateException("Model not initialized!")

        // MediaPipe provides a callback-based or blocking stream.
        // We wrap it into a clean Kotlin Flow.
        inference.generateResponse(prompt)?.let { token ->
            emit(token)
        }
    }.flowOn(Dispatchers.Default) // Run inference on CPU/NPU optimized thread

    fun close() {
        llmInference?.close()
        llmInference = null
    }

}