package com.example.sunnyweather.logic

import androidx.lifecycle.liveData
import com.example.sunnyweather.logic.model.Place
import com.example.sunnyweather.logic.network.SunnyweatherNetWork
import kotlinx.coroutines.Dispatchers
import java.lang.Exception


object Repository {

    fun searchPlaces(query: String) = liveData(Dispatchers.IO) {
        val result = try {

            val placeResponse = SunnyweatherNetWork.searchPlaces(query)
            if (placeResponse.status == "ok"){
                val  place =placeResponse.places
                Result.success(place)
            }else{
                Result.failure(RuntimeException(" status is ${placeResponse.status}"))

            }

        }catch(e :Exception){
            Result.failure<List<Place>>(e)
        }
        emit(result)
    }
}