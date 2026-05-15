package com.santheconnect.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SantheConnectApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialization if needed
    }
}
