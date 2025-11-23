package com.seong.travelercalculator.trip.service.dto

import java.time.ZonedDateTime

data class CreateTripRequest(
    val name: String,
    val password: String?,
    val startDate: ZonedDateTime,
    val endDate: ZonedDateTime,
)
