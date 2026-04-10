package com.example.loterial

import android.app.Application
import com.example.loterial.data.AppDatabase

class App : Application() {
    // inicializar depois
    lateinit var db: AppDatabase

    override fun onCreate() {
        super.onCreate()
        db = AppDatabase.getInstance(this)
    }
}