package com.studyplanner.weather.repository

import androidx.lifecycle.LiveData
import com.studyplanner.weather.db.AppDatabase
import com.studyplanner.weather.model.Location
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LocationRepository(private val database: AppDatabase) {

    private val locationDao = database.locationDao()

    suspend fun insertLocation(location: Location) = withContext(Dispatchers.IO) {
        locationDao.insertLocation(location)
    }

    fun getAllLocationsLiveData(): LiveData<List<Location>> = locationDao.getAllLocations()

    fun getFavoriteLocationsLiveData(): LiveData<List<Location>> = locationDao.getFavoriteLocations()

    fun getDefaultLocationLiveData(): LiveData<Location?> = locationDao.getDefaultLocation()

    suspend fun updateLocation(location: Location) = withContext(Dispatchers.IO) {
        locationDao.updateLocation(location)
    }

    suspend fun deleteLocation(location: Location) = withContext(Dispatchers.IO) {
        locationDao.deleteLocation(location)
    }

    suspend fun setDefaultLocation(location: Location) = withContext(Dispatchers.IO) {
        locationDao.clearDefaultLocation()
        locationDao.updateLocation(location.copy(isDefault = true))
    }
}
