package com.seong.travelercalculator.traveler.service.dto

data class TravelerResult(
    val id: String,
    val name: String,
    val budget: Int,
    val remainingBudget: Int,
)
