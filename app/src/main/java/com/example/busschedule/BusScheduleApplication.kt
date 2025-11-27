package com.example.busschedule

import android.app.Application
import com.example.busschedule.di.AppContainer
import com.example.busschedule.di.AppDataContainer

class BusScheduleApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}