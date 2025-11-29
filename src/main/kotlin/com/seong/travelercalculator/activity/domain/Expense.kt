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
    @field:ManyToOne(fetch = FetchType.EAGER)
    @field:JoinColumn(name = "traveler_id", nullable = false)
    val traveler: Traveler,
) {
    @Id
    val id: String = UUID.randomUUID().toString()
    var amount: Int = amount
        internal set

    /**
     * 지출의 금액을 변경한다.
     *
     * @param amount 변경할 금액
     */
    fun changeAmount(amount: Int) {
        if (amount < 0) {
            throw IllegalArgumentException("변경할 지출의 금액은 0보다 작을 수 없습니다.")
        }
        this.amount = amount
    }
}
