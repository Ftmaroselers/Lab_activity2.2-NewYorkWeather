package com.newyorkweather.network

import com.newyorkweather.model.WeatherResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherService {
    // Example: https://api.openweathermap.org/data/2.5/weather?q=New%20York&appid=YOUR_API_KEY&units=metric
    @GET("data/2.5/weather")
    fun getCurrentWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): Call<WeatherResponse>
}