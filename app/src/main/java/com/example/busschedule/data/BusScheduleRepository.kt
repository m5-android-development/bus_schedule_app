package com.example.busschedule.data

import kotlinx.coroutines.flow.Flow

interface BusScheduleRepository {
    suspend fun insert(schedule: BusSchedule)

    suspend fun update(item: BusSchedule)

    suspend fun delete(item: BusSchedule)

    fun getBusSchedules(stopName: String): Flow<List<BusSchedule>>

    fun getAllBusSchedules(): Flow<List<BusSchedule>>
}
