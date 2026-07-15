package com.sami.aiassistant

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class AssistantViewModel(
    private val dataHub: MultimodalDataHub,
    private val aiManager: OnDeviceLlmManager
): ViewModel() {
   init {
       observeMultimodalInput()
   }

    private fun observeMultimodalInput() {
        viewModelScope.launch(Dispatchers.Default) {
            dataHub.multimodalInputState.collectLatest { payload ->
                payload?.let {
                    val textFromSpeech = performSpeechToText(it.audioInputs)
                    val finalPrompt = "Context: [Image Analyzed]. User asked: $textFromSpeech"

                    aiManager.generateResponseStream(finalPrompt).collect {token ->
                        updateUiWithToken(token)
                    }
                }
            }
        }
    }

    private fun performSpeechToText(audio: FloatArray): String {
        return "What is this object?"
    }
    private fun updateUiWithToken(token: String) {
        //Thread-safe UI update logic
    }
}