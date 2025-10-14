package com.example.ahorrosmart

import android.app.Application

// Si usas Hilt, necesitarás añadir la anotación @HiltAndroidApp
// @HiltAndroidApp
class App : Application() {

    override fun onCreate() {
        super.onCreate()
        // Aquí puedes inicializar librerías de forma segura.
        // Por ejemplo: Timber.plant(Timber.DebugTree())
    }
}
    