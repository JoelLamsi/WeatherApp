package com.example.weatherapp.data.models

import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.remote.RetrofitClient

class WeatherRepository {
    private val apiService = RetrofitClient.weatherApiService
    private val apiKey: String = BuildConfig.OPENWEATHER_API_KEY

    suspend fun getWeather(city: String): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeatherByCity(city, apiKey)
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    suspend fun getWeather(latitude: Double, longitude: Double): Result<WeatherResponse> {
        return try {
            val response = apiService.getWeatherByCoordinates(latitude, longitude, apiKey)
            Result.Success(response)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}