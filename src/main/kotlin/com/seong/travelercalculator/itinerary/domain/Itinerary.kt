package com.seong.travelercalculator.itinerary.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.time.ZonedDateTime
import java.util.UUID

/**
 * 여정
 */
@Entity(name = "itinerary")
class Itinerary(
    val itineraryDate: ZonedDateTime,
) {
    @Id
    val id:String = UUID.randomUUID().toString()
    @field:CreatedDate
    var createdDate: ZonedDateTime = ZonedDateTime.now()
    @field:LastModifiedDate
    var modifiedDate: ZonedDateTime = ZonedDateTime.now()
}
