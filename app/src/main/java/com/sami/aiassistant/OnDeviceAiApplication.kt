package com.sami.aiassistant

import android.app.Application
import android.content.ComponentCallbacks2

class OnDeviceAiApplication: Application() {
    lateinit var llmManager: OnDeviceLlmManager
    private  set
    override fun onCreate() {
        super.onCreate()

    }
    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        if(level >= ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL) {
            llmManager.close()
        }
    }
}