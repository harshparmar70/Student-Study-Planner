package com.studyplanner.weather.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.studyplanner.weather.model.Location

@Dao
interface LocationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLocation(location: Location)

    @Query("SELECT * FROM location WHERE isDefault = 1 LIMIT 1")
    fun getDefaultLocation(): LiveData<Location?>

    @Query("SELECT * FROM location WHERE isFavorite = 1 ORDER BY cityName ASC")
    fun getFavoriteLocations(): LiveData<List<Location>>

    @Query("SELECT * FROM location ORDER BY createdAt DESC")
    fun getAllLocations(): LiveData<List<Location>>

    @Update
    suspend fun updateLocation(location: Location)

    @Delete
    suspend fun deleteLocation(location: Location)

    @Query("UPDATE location SET isDefault = 0")
    suspend fun clearDefaultLocation()
}
