package com.sami.aiassistant

import android.graphics.Bitmap
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine

class MultimodalDataHub {
    val latestCameraFrame = MutableStateFlow<Bitmap?>(null)
    val latestAudioInput = MutableStateFlow<FloatArray?>(null)

    val multimodalInputState = combine(
        latestCameraFrame,
        latestAudioInput
    ) {frame, audio ->
        if(frame != null && audio != null) {
            MultimodalPayload(frame, audio)
        }
        else
        {
            null
        }
    }
}

data class MultimodalPayload(val frame: Bitmap, val audioInputs: FloatArray)