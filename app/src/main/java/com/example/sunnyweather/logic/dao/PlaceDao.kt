package com.example.sunnyweather.logic.dao

import android.content.Context
import androidx.core.content.edit
import com.example.sunnyweather.MyApplication
import com.example.sunnyweather.logic.model.Place
import com.google.gson.Gson

object PlaceDao {

    fun  savePlace(place: Place){
        sharedPreferences().edit{
            putString("place",Gson().toJson(place))
        }

    }

    fun getSavePlace():Place{
        val placeJson= sharedPreferences().getString("place","")
        return Gson().fromJson(placeJson,Place::class.java)
    }
    fun isPlaceSaved()= sharedPreferences().contains("place")


    private fun sharedPreferences() =MyApplication.context.getSharedPreferences("sunnyweather",Context.MODE_PRIVATE)
}