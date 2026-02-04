package com.example.sunnyweather.logic.model

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Transformations
import androidx.lifecycle.ViewModel
import com.example.sunnyweather.logic.Repository

class WeatherViewModel  :ViewModel(){

    private val locationLiveData =MutableLiveData<Location>()
    var locationLng=""
    var locationLat=""
    var placeName=""
    val weatherLiveData =Transformations.switchMap(locationLiveData){
        Repository.refresWeather(it.lng,it.lat)
    }


    fun refreshWeather(lng:String ,lat :String){
        locationLiveData.value =Location(lng,lat)

    }

}