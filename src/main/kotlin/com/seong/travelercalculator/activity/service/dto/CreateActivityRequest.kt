package com.seong.travelercalculator.activity.service.dto

data class CreateActivityRequest(
    val name: String,
    val amount: Int,
    val tripId: String,
)
