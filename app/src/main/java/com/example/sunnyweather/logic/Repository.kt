package com.example.sunnyweather.logic

import android.content.Context
import androidx.lifecycle.liveData
import com.example.sunnyweather.logic.dao.PlaceDao
import com.example.sunnyweather.logic.model.Place
import com.example.sunnyweather.logic.model.Weather
import com.example.sunnyweather.logic.network.SunnyweatherNetWork
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import java.lang.Exception
import kotlin.coroutines.CoroutineContext


object Repository {


    fun searchPlaces(query: String) = fire(Dispatchers.IO) {

        val placeResponse = SunnyweatherNetWork.searchPlaces(query)
        if (placeResponse.status == "ok") {
            val place = placeResponse.places
            Result.success(place)
        } else {
            Result.failure(RuntimeException(" status is ${placeResponse.status}"))

        }

    }

    fun refresWeather(lng: String, lat: String) = fire(Dispatchers.IO) {

        coroutineScope {

            val realtimeResponse = SunnyweatherNetWork.getRealtimeWeahther(lng, lat)

            delay(1000)
            val dailyResponse = SunnyweatherNetWork.getDailyWeahther(lng, lat)

            if (realtimeResponse.status == "ok" && dailyResponse.status == "ok") {
                val weather =
                    Weather(realtimeResponse.result.realtime, dailyResponse.result.daily)

                Result.success(weather)
            } else {
                Result.failure(RuntimeException("realtimeResponse status is${realtimeResponse.status}" + "dailyResponse status is ${dailyResponse.status}"))
            }


        }


    }

    private fun <T> fire(context: CoroutineContext, block: suspend () -> Result<T>) =
        liveData(context) {
            val result = try {
                block()
            } catch (e: Exception) {
                Result.failure<T>(e)
            }
            emit(result)
        }


    fun savePlace(place: Place) = PlaceDao.savePlace(place)
    fun getSavePlace() = PlaceDao.getSavePlace()
    fun isPlaceSaved() = PlaceDao.isPlaceSaved()
}