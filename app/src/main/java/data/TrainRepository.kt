package com.example.nammaplatform.data

import android.content.Context
import com.example.nammaplatform.model.Train
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TrainRepository {

    fun getTrains(context: Context): List<Train> {

        val json = context.assets.open("trains.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<Train>>() {}.type

        return Gson().fromJson(json, type)
    }
}