package com.studyplanner.weather.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.studyplanner.weather.model.Weather

@Dao
interface WeatherDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeather(weather: Weather)

    @Query("SELECT * FROM weather ORDER BY timestamp DESC LIMIT 1")
    fun getCurrentWeather(): LiveData<Weather?>

    @Query("SELECT * FROM weather WHERE city = :city ORDER BY timestamp DESC LIMIT 1")
    fun getWeatherByCity(city: String): LiveData<Weather?>

    @Update
    suspend fun updateWeather(weather: Weather)

    @Delete
    suspend fun deleteWeather(weather: Weather)

    @Query("DELETE FROM weather")
    suspend fun clearAllWeather()
}
