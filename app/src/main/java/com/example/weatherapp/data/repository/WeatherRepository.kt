package com.example.weatherapp.data.repository

import com.example.weatherapp.data.NetworkResponse
import com.example.weatherapp.data.model.WeatherModel
import com.example.weatherapp.data.remote.RetrofitInstance
import com.example.weatherapp.data.remote.WeatherApi
import com.example.weatherapp.util.Constant

interface WeatherRepository {
    suspend fun getWeather(city: String): NetworkResponse<WeatherModel>
}

class WeatherRepositoryImpl(
    private val weatherApi: WeatherApi = RetrofitInstance.weatherApi
) : WeatherRepository {

    override suspend fun getWeather(city: String): NetworkResponse<WeatherModel> {
        return try {
            val response = weatherApi.getWeather(Constant.apiKey, city)
            if (response.isSuccessful) {
                response.body()?.let {
                    NetworkResponse.Success(it)
                } ?: NetworkResponse.Error("Failed to load data.")
            } else {
                NetworkResponse.Error("Failed to load data.")
            }
        } catch (e: Exception) {
            NetworkResponse.Error("Failed to load data.")
        }
    }
}
