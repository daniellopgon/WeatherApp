package com.weatherApp.utils

import android.content.Context

class PreferencesManager(context: Context) {
    val sharedPref = context.getSharedPreferences("file",Context.MODE_PRIVATE)
    fun saveLocation(city: String, latitude: Float, longitude: Float) {
        with(sharedPref.edit()) {
            putString("city", city)
            putFloat("latitude", latitude.toFloat())
            putFloat("longitude", longitude.toFloat())
            apply()
        }
    }
    fun getCityName(): String? {
        return sharedPref.getString("city","Undefined")
    }
    fun getLatitude(): Float? {
        return sharedPref.getFloat("latitude",0.0f)
    }
    fun getLongitude(): Float? {
        return sharedPref.getFloat("longitude",0.0f)
    }
}
