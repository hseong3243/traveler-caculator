package com.seong.travelercalculator.activity.service.dto

import java.time.ZonedDateTime

data class SearchActivityRequest(
    val tripId: String,
    val activityDate: ZonedDateTime? = null,
)
