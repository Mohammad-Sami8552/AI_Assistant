package com.sami.aiassistant

import android.graphics.Bitmap
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy

class FrameAnalyzer(
    private val onFrameProcessed: (Bitmap) -> Unit
): ImageAnalysis.Analyzer {
    override fun analyze(image: ImageProxy) {
        val bitmap = image as Bitmap
        if (bitmap != null) {
            onFrameProcessed(bitmap)
        }
        image.close()
    }
}