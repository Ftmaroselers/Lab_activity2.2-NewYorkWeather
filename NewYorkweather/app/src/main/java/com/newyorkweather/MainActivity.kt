package com.newyorkweather

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.newyorkweather.model.WeatherResponse
import com.newyorkweather.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var tvCity: TextView
    private lateinit var tvClouds: TextView
    private lateinit var tvBrokenClouds: TextView
    private lateinit var tvTemperature: TextView
    private lateinit var imgWeatherIcon: ImageView

    private val apiKey = "87b356298d27f8f47dc09406ab8b4c7f"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvCity = findViewById(R.id.tvCity)
        tvClouds = findViewById(R.id.tvClouds)
        tvBrokenClouds = findViewById(R.id.tvBrokenClouds)
        tvTemperature = findViewById(R.id.tvTemperature)
        imgWeatherIcon = findViewById(R.id.imgWeatherIcon)

        fetchWeather()
    }

    private fun fetchWeather() {
        RetrofitInstance.api.getCurrentWeather("New York", apiKey)
            .enqueue(object : Callback<WeatherResponse> {
                override fun onResponse(
                    call: Call<WeatherResponse>,
                    response: Response<WeatherResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        updateUI(response.body()!!)
                    } else {
                        Toast.makeText(
                            this@MainActivity,
                            "Failed to get weather data.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                    Toast.makeText(
                        this@MainActivity,
                        "Network error: ${t.localizedMessage}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }

    @SuppressLint("DefaultLocale")
    private fun updateUI(weather: WeatherResponse) {
        tvCity.text = weather.name
        tvClouds.text = weather.weather[0].main
        tvBrokenClouds.text = weather.weather[0].description
        tvTemperature.text = String.format("%.1f°C", weather.main.temp)

        val iconCode = weather.weather[0].icon
        val iconUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"

        Glide.with(this)
            .load(iconUrl)
            .into(imgWeatherIcon)
    }
}
