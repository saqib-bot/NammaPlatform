package com.example.nammaplatform.model

data class Train(
    val trainName: String,
    val station: String,
    val platform: String,
    val arrivalTime: String,
    val status: String,
    val coaches: List<String>
)