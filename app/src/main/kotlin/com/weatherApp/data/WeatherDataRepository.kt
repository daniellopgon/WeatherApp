package com.weatherApp.data

import androidx.lifecycle.LiveData
import com.weatherApp.data.local.db.WeatherDao
import com.weatherApp.data.local.db.WeatherEntity
import com.weatherApp.data.remote.api.WeatherApiService
import com.weatherApp.utils.PreferencesManager

class WeatherRepository(
    private val dao: WeatherDao,
    private val api: WeatherApiService,
    private val prefs: PreferencesManager
) {

    fun getSavedLocation(): Triple<String?, Float?, Float?> {
        val name = prefs.getCityName()
        val latitude = prefs.getLatitude()
        val longitude = prefs.getLongitude()
        return Triple(name,latitude,longitude)
    }

    fun saveLocation(name: String,latitude: Double,longitude: Double, ) {
        prefs.saveLocation(name,latitude.toFloat(),longitude.toFloat())
    }

    suspend fun fetchWeather(latitude: Float?, longitude: Float?) {
        val response = api.getWeather(latitude, longitude)
        val temperatures = response.hourly.temperature_2m.mapIndexed { index, temp ->
            WeatherEntity(
                id = 0,
                temperature = temp,
                time = response.hourly.time[index]
            )
        }
        dao.clearDatabase()
        dao.insertWeatherData(temperatures)
    }

    fun getWeather(): LiveData<List<WeatherEntity>> {
        return dao.retrieveWeatherData()
    }
}
