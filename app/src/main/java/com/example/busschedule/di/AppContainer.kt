package com.example.busschedule.di

import android.content.Context
import com.example.busschedule.data.BusScheduleDatabase
import com.example.busschedule.data.BusScheduleRepository
import com.example.busschedule.data.OfflineBusScheduleRepository

interface AppContainer {
    val busScheduleRepository: BusScheduleRepository
}

class AppDataContainer(
    private val context: Context
) : AppContainer {
    override val busScheduleRepository: BusScheduleRepository by lazy {
        OfflineBusScheduleRepository(
            BusScheduleDatabase.Companion
                .getDatabase(context)
                .busScheduleDao()
        )
    }
}