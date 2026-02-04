package com.example.sunnyweather.logic.network

import android.util.Log
import com.google.gson.Gson
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ServiceCreator {


    private const val  BASE_URL="https://api.caiyunapp.com/"
    val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY // 设置日志级别
    }
    val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor ).build()
    private val retrofit =Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .client(okHttpClient)
        .build()

    fun <T> creata(serviceClass: Class<T>): T = retrofit.create(serviceClass)

    inline  fun  <reified  T>  creata() :T = creata(T::class.java)
}