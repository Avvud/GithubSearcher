package com.example.retrofiapp

import android.app.Application

class RetrofiappApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        ServiceLocator.init(this)
    }
}
