package com.seong.travelercalculator.trip.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.time.ZonedDateTime
import java.util.*

/**
 * 여행
 */
@Entity(name = "trip")
class Trip(
    val name: String,
    val password: String?,
    val startDate: ZonedDateTime,
    val endDate: ZonedDateTime,
) {
    @field:Id
    val id: String = UUID.randomUUID().toString()
    @field:CreatedDate
    var createdAt: ZonedDateTime = ZonedDateTime.now()
    @field:LastModifiedDate
    var updatedAt: ZonedDateTime = ZonedDateTime.now()
}
