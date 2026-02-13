package com.example.weatherapp.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.models.WeatherRepository
import com.example.weatherapp.data.models.WeatherResponse
import com.example.weatherapp.data.models.Result
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {
    private val _city = MutableStateFlow(String())
    val city: StateFlow<String> = _city.asStateFlow()
    private val _weatherState = MutableStateFlow<Result<WeatherResponse>>(Result.Idle)
    val weatherState: StateFlow<Result<WeatherResponse>> = _weatherState.asStateFlow()

    fun onCityChange(city: String) {
        _city.value = city
    }

    fun onSearchClicked() {
        val city = _city.value.trim()
        if (city.isNotBlank()) {
            searchWeather(city)
        }
    }
    fun searchWeather(city: String) {
        viewModelScope.launch {
            _weatherState.value = Result.Loading
            try {
                _weatherState.value = repository.getWeather(city)
            } catch (e: Exception) {
                _weatherState.value = Result.Error(e)
            }

        }
    }

    fun searchWeather(latitude: Double, longitude: Double) {
        if (latitude.isNaN() || longitude.isNaN()) return

        viewModelScope.launch {
            _weatherState.value = Result.Loading
            try {
                _weatherState.value = repository.getWeather(latitude, longitude)
            } catch (e: Exception) {
                _weatherState.value = Result.Error(e)
            }
        }
    }
}