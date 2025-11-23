package com.seong.travelercalculator.activity.domain

import com.seong.travelercalculator.itinerary.domain.Itinerary
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.time.ZonedDateTime
import java.util.*

/**
 * 활동
 */
@Entity
class Activity(
    val name: String,
    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "itinerary_id", nullable = false)
    val itinerary: Itinerary,
) {
    @field:Id
    val id: String = UUID.randomUUID().toString()

    @field:CreatedDate
    var createdDate: ZonedDateTime = ZonedDateTime.now()

    @field:LastModifiedDate
    var updatedDate: ZonedDateTime = ZonedDateTime.now()
}
