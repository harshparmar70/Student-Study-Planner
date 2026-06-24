package com.studyplanner.weather.api

import com.studyplanner.weather.model.*
import retrofit2.Response
import retrofit2.http.*

interface WeatherApiService {

    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): Response<Weather>

    @GET("weather")
    suspend fun getCurrentWeatherByCoordinates(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): Response<Weather>

    @GET("forecast")
    suspend fun getFiveDayForecast(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): Response<Forecast>
}

data class Forecast(
    val list: List<ForecastData>,
    val city: CityData
)

data class ForecastData(
    val dt: Long,
    val main: MainData,
    val weather: List<WeatherDescription>
)

data class CityData(
    val name: String,
    val country: String,
    val timezone: Int
)
