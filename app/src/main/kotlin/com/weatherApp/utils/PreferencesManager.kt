package main.kotlin.com.weatherApp.utils

import android.content.Context

class PreferencesManager(context: Context,filename:String) {
    val sharedPref = context.getSharedPreferences(filename,Context.MODE_PRIVATE)
    fun saveLocation(city: String, latitude: Float, longitude: Float) {
        with(sharedPref.edit()) {
            putString("city", city)
            putFloat("latitude", latitude)
            putFloat("longitude", longitude)
            apply()
        }
    }
    fun getCityName(city:String): String? {
        return sharedPref.getString("city","Undefined")
    }
    fun getLatitude(latitude:Float): Float? {
        return sharedPref.getFloat("latitude",0.0f)
    }
    fun getLongitude(longitude:Float): Float? {
        return sharedPref.getFloat("longitude",0.0f)
    }
}
