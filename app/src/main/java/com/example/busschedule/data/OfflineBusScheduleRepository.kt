package com.example.busschedule.data

import kotlinx.coroutines.flow.Flow

class OfflineBusScheduleRepository(
    private val busScheduleDao: BusScheduleDao
) : BusScheduleRepository {
    override suspend fun insert(schedule: BusSchedule) =
        busScheduleDao.insert(schedule)

    override suspend fun update(item: BusSchedule) =
        busScheduleDao.update(item)

    override suspend fun delete(item: BusSchedule) =
        busScheduleDao.delete(item)

    override fun getBusSchedules(stopName: String): Flow<List<BusSchedule>> =
        busScheduleDao.getBusSchedules(stopName)

    override fun getAllBusSchedules(): Flow<List<BusSchedule>> =
        busScheduleDao.getAllBusSchedules()
}
