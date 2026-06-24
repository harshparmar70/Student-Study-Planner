package com.studyplanner.weather.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.studyplanner.weather.model.Alert

@Dao
interface AlertDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: Alert)

    @Query("SELECT * FROM alert WHERE isSeen = 0 ORDER BY createdAt DESC")
    fun getUnseenAlerts(): LiveData<List<Alert>>

    @Query("SELECT * FROM alert ORDER BY createdAt DESC")
    fun getAllAlerts(): LiveData<List<Alert>>

    @Update
    suspend fun updateAlert(alert: Alert)

    @Delete
    suspend fun deleteAlert(alert: Alert)

    @Query("UPDATE alert SET isSeen = 1 WHERE id = :id")
    suspend fun markAsRead(id: Long)
}
