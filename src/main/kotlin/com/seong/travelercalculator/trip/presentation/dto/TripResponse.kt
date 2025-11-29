package com.seong.travelercalculator.trip.presentation.dto

import com.seong.travelercalculator.trip.domain.Trip
import java.time.ZonedDateTime

/**
 * 여행 응답 dto
 * @property id 식별자
 * @property name 여행 이름
 * @property startDate 여행 시작일
 * @property endDate 여행 종료일
 */
data class TripResponse(
    val id: String,
    val name: String,
    val startDate: ZonedDateTime,
    val endDate: ZonedDateTime,
) {
    companion object {
        fun from(trip: Trip) = TripResponse(
            id = trip.id,
            name = trip.name,
            startDate = trip.startDate,
            endDate = trip.endDate,
        )
    }
}
