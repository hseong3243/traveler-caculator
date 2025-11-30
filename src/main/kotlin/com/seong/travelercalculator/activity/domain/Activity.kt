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
import kotlin.NoSuchElementException

/**
 * 활동
 */
@Entity
class Activity(
    val name: String,
    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "trip_id", nullable = false)
    val trip: Trip,
    val activityDate: ZonedDateTime,
    val amount: Int,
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

    /**
     * 지출의 금액을 수정한다.
     */
    fun changeExpensesAmount(expenseIdToAmounts: List<Pair<String, Int>>) {
        expenseIdToAmounts.forEach { (id, amount) ->
            changeExpenseAmount(id, amount)
        }
        validateSumOfExpenses()
    }

    private fun changeExpenseAmount(expenseId: String, amount: Int) {
        expenses.firstOrNull { it.id == expenseId }?.changeAmount(amount)
            ?: throw NoSuchElementException("존재하지 않는 지출입니다.")
    }

    private fun validateSumOfExpenses() {
        val sumOfExpensesAmount = expenses.sumOf { it.amount }
        if (sumOfExpensesAmount != amount) {
            throw IllegalArgumentException("총 지출 금액의 합과 여행자별 지출 금액의 합이 일치하지 않습니다.")
        }
    }
}
