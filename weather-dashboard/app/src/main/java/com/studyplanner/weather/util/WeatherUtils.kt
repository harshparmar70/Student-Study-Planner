package com.studyplanner.weather.util

import com.studyplanner.weather.R
import java.text.SimpleDateFormat
import java.util.*

object WeatherUtils {

    fun celsiusToFahrenheit(celsius: Double): Double = (celsius * 9/5) + 32

    fun fahrenheitToCelsius(fahrenheit: Double): Double = (fahrenheit - 32) * 5/9

    fun getWeatherIcon(iconCode: String): Int = when (iconCode) {
        "01d" -> R.drawable.ic_sunny
        "01n" -> R.drawable.ic_night
        "02d", "02n" -> R.drawable.ic_cloudy
        "03d", "03n", "04d", "04n" -> R.drawable.ic_overcast
        "09d", "09n", "10d", "10n" -> R.drawable.ic_rainy
        "11d", "11n" -> R.drawable.ic_thunderstorm
        "13d", "13n" -> R.drawable.ic_snowy
        "50d", "50n" -> R.drawable.ic_foggy
        else -> R.drawable.ic_sunny
    }

    fun formatDate(timestamp: Long, format: String = "MMM dd, yyyy"): String {
        val sdf = SimpleDateFormat(format, Locale.getDefault())
        return sdf.format(Date(timestamp * 1000))
    }

    fun formatTime(timestamp: Long, format: String = "hh:mm a"): String {
        val sdf = SimpleDateFormat(format, Locale.getDefault())
        return sdf.format(Date(timestamp * 1000))
    }

    fun getWindDirection(degree: Int): String = when (degree) {
        in 0..22 -> "N"
        in 23..67 -> "NE"
        in 68..112 -> "E"
        in 113..157 -> "SE"
        in 158..202 -> "S"
        in 203..247 -> "SW"
        in 248..292 -> "W"
        in 293..337 -> "NW"
        else -> "N"
    }
}
