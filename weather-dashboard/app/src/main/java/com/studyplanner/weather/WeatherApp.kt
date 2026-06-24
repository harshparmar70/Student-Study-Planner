package com.studyplanner.weather

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for Weather Dashboard
 * Initializes Hilt dependency injection
 */
@HiltAndroidApp
class WeatherApp : Application() {

    override fun onCreate() {
        super.onCreate()
    }
}
