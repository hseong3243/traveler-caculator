package com.seong.travelercalculator.activity.service.dto

import java.time.ZonedDateTime

data class CreateActivityRequest(
    val name: String,
    val amount: Int,
    val activityDate: ZonedDateTime,
    val tripId: String,
)
