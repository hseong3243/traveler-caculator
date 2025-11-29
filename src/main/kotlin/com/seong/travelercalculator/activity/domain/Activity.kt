package com.seong.travelercalculator.activity.domain

import com.seong.travelercalculator.trip.domain.Trip
import jakarta.persistence.CascadeType
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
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
    @field:JoinColumn(name = "trip_id", nullable = false)
    val trip: Trip,
    val activityData: ZonedDateTime,
    @field:OneToMany(fetch = FetchType.EAGER, cascade = [CascadeType.ALL], orphanRemoval = true)
    @field:JoinColumn(name = "activity_id", nullable = false)
    val expenses: List<Expense>,
) {
    @field:Id
    val id: String = UUID.randomUUID().toString()

    @field:CreatedDate
    var createdDate: ZonedDateTime = ZonedDateTime.now()

    @field:LastModifiedDate
    var updatedDate: ZonedDateTime = ZonedDateTime.now()
}
