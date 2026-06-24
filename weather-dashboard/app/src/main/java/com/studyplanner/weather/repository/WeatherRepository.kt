package com.studyplanner.weather.repository

import androidx.lifecycle.LiveData
import com.studyplanner.weather.api.ApiClient
import com.studyplanner.weather.db.AppDatabase
import com.studyplanner.weather.model.Weather
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository(private val database: AppDatabase) {

    private val weatherApi = ApiClient.getWeatherService()
    private val weatherDao = database.weatherDao()

    suspend fun fetchCurrentWeather(city: String, apiKey: String): Result<Weather> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = weatherApi.getCurrentWeather(
                city = city,
                apiKey = apiKey,
                units = "metric"
            )

            if (response.isSuccessful && response.body() != null) {
                val weather = response.body()!!
                weatherDao.insertWeather(weather)
                Result.success(weather)
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchWeatherByCoordinates(latitude: Double, longitude: Double, apiKey: String): Result<Weather> = withContext(Dispatchers.IO) {
        return@withContext try {
            val response = weatherApi.getCurrentWeatherByCoordinates(
                latitude = latitude,
                longitude = longitude,
                apiKey = apiKey,
                units = "metric"
            )

            if (response.isSuccessful && response.body() != null) {
                val weather = response.body()!!
                weatherDao.insertWeather(weather)
                Result.success(weather)
            } else {
                Result.failure(Exception("API Error: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun getCurrentWeatherLiveData(): LiveData<Weather?> = weatherDao.getCurrentWeather()

    fun getWeatherByCityLiveData(city: String): LiveData<Weather?> = weatherDao.getWeatherByCity(city)
}
