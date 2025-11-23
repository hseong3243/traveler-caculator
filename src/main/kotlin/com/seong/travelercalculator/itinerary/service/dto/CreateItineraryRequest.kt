package com.seong.travelercalculator.itinerary.service.dto

import java.time.ZonedDateTime

data class CreateItineraryRequest(
    val name: String,
    val itineraryDate: ZonedDateTime,
    val tripId: String,
)
