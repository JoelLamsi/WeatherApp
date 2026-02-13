package com.example.weatherapp.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.weatherapp.data.models.WeatherResponse

@Composable
fun WeatherContent(weather: WeatherResponse) {
    Column(modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        val iconUrl = "https://openweathermap.org/img/wn/${weather.weather[0].icon}@4x.png"
        Card(modifier = Modifier.wrapContentSize()) {
            Box(modifier = Modifier.padding(12.dp),
                contentAlignment = Alignment.Center) {
                AsyncImage(model = iconUrl,
                    contentDescription = "Weathericon",
                    modifier = Modifier.size(120.dp))
            }
        }

        Text(text = "${weather.main.temp.toInt()} °C",
            style = MaterialTheme.typography.displayLarge)

        Text(text = weather.weather[0].description.replaceFirstChar { it.uppercase() },
            style = MaterialTheme.typography.titleLarge)

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Tuntuu kuin ${weather.main.feelsLike.toInt()} °C")
                Text(text = "Kosteus ${weather.main.humidity} %")
                Text(text = "Ilmanpaine ${weather.main.pressure} hPa")
            }
        }
    }
}