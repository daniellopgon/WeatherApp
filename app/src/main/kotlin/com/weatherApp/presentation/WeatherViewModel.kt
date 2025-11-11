package com.weatherApp.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weatherApp.data.WeatherRepository
import com.weatherApp.data.local.db.WeatherEntity
import kotlinx.coroutines.launch

class WeatherViewModel(private val repository: WeatherRepository) : ViewModel() {

    fun refreshWeather(lat: Float?, lon: Float?) {
        viewModelScope.launch {
            repository.fetchWeather(lat, lon)
        }
    }

    fun getWeather(): LiveData<List<WeatherEntity>> {
        return repository.getWeather()
    }

    fun getLocation(): Triple<String?, Float?, Float?>{
        return repository.getSavedLocation()
    }
}
