package com.seong.travelercalculator.itinerary.domain

import com.seong.travelercalculator.trip.domain.Trip
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.time.ZonedDateTime
import java.util.UUID

/**
 * 여정
 */
@Entity(name = "itinerary")
class Itinerary(
    val name: String,
    val itineraryDate: ZonedDateTime,
    @field:ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id", nullable = false)
    val trip: Trip,
) {
    @Id
    val id: String = UUID.randomUUID().toString()

    @field:CreatedDate
    var createdDate: ZonedDateTime = ZonedDateTime.now()

    @field:LastModifiedDate
    var modifiedDate: ZonedDateTime = ZonedDateTime.now()
}
