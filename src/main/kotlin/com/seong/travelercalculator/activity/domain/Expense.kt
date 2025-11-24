package com.seong.travelercalculator.activity.domain

import com.seong.travelercalculator.traveler.domain.Traveler
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import java.util.UUID

/**
 * 지출
 */
@Entity
class Expense(
    amount: Int = 0,
    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "traveler_id", nullable = false)
    val traveler: Traveler,
) {
    @Id
    val id: String = UUID.randomUUID().toString()
    var amount: Int = amount
        internal set
}
