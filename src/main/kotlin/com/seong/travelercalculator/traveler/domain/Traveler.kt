package com.seong.travelercalculator.traveler.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.time.ZonedDateTime
import java.util.*

/**
 * 여행자
 */
@Entity(name = "traveler")
class Traveler(
    val name: String,
) {
    @field:Id
    val id: String = UUID.randomUUID().toString()
    var budget: Int = 0
        internal set
    @field:CreatedDate
    var createdAt: ZonedDateTime = ZonedDateTime.now()
    @field:LastModifiedDate
    var updatedAt: ZonedDateTime = ZonedDateTime.now()
}
