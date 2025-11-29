package com.seong.travelercalculator.traveler.domain

import com.seong.travelercalculator.trip.domain.Trip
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
 * 여행자
 */
@Entity(name = "traveler")
class Traveler(
    val name: String,
    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "trip_id", nullable = false)
    val trip: Trip,
) {
    @field:Id
    val id: String = UUID.randomUUID().toString()
    var budget: Int = 0
        internal set

    @field:CreatedDate
    var createdAt: ZonedDateTime = ZonedDateTime.now()

    @field:LastModifiedDate
    var updatedAt: ZonedDateTime = ZonedDateTime.now()

    /**
     * 예산을 수정한다.
     * 예산은 0보다 작을 수 없다.
     *
     * @param budget 변경할 예산
     */
    fun changeBudget(budget: Int) {
        if (budget < 0) {
            throw IllegalArgumentException("여행자의 예산은 0보다 작을 수 없습니다.")
        }
        this.budget = budget
    }
}
