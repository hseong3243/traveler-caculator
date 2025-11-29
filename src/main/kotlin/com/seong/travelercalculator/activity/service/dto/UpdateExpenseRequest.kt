package com.seong.travelercalculator.activity.service.dto

data class UpdateExpenseRequest(
    val travelerId: String,
    val amount: Int,
)
