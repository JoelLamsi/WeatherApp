package com.example.weatherapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.data.models.Result
import com.example.weatherapp.viewmodels.WeatherViewModel

@Composable
fun WeatherScreen() {
    val viewModel: WeatherViewModel = viewModel()
    val weatherState by viewModel.weatherState.collectAsState()
    val city by viewModel.city.collectAsState()

    Column(modifier = Modifier.padding(20.dp).padding(top = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(value = city,
                onValueChange = { viewModel.onCityChange(it) },
                label = {Text("Hae Kaupunki")},
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { viewModel.onSearchClicked() }),
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(onClick = { viewModel.onSearchClicked() },
                modifier = Modifier.align(Alignment.CenterVertically)) {
                Icon(imageVector = Icons.Default.Search,
                    contentDescription = "Search")
            }
        }

        when (val state = weatherState) {
            is Result.Idle -> {}
            is Result.Loading -> {
                Box(modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is Result.Success -> {
                WeatherContent(weather = state.data)
            }
            is Result.Error -> {
                Text(text = getErrorMessage(state.exception))
            }
        }
    }
}

fun getErrorMessage(e: Throwable): String {
    return when (e) {
        is java.net.UnknownHostException -> "Verkkovirhe"
        is java.net.SocketTimeoutException -> "Yhteyden luonti epäonnistui"
        else -> e.message ?: "Palvelinvika: selvitämme ongelmaa"
    }
}