package com.seong.travelercalculator.activity.domain

import org.springframework.data.jpa.repository.JpaRepository
import java.time.ZonedDateTime

interface ActivityRepository: JpaRepository<Activity, String> {
    fun findAllByTripIdAndActivityDate(
        tripId: String,
        activityDate: ZonedDateTime
    ): List<Activity>

    fun findAllByTripId(tripId: String): List<Activity>
}
