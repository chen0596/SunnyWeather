package com.example.sunnyweather

import android.app.Application
import android.content.Context

class MyApplication : Application() {
  companion object{
       const val  TOKEN= "9arlG8srBxOVDc7Y"
      lateinit var context: Context
  }
    override fun onCreate() {
        super.onCreate()
        context = applicationContext
    }
}