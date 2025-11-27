package com.example.busschedule.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BusScheduleDao{
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(schedule: BusSchedule)

    @Update
    suspend fun update(item: BusSchedule)

    @Delete
    suspend fun delete(item: BusSchedule)

    @Query("SELECT * FROM Schedule WHERE stop_name = :stopName")
    fun getBusSchedules(stopName: String): Flow<List<BusSchedule>>

    @Query("SELECT * FROM Schedule ORDER BY arrival_time ASC")
    fun getAllBusSchedules(): Flow<List<BusSchedule>>
}
