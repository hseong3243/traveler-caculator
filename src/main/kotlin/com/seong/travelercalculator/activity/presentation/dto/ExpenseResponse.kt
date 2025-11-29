package com.seong.travelercalculator.activity.presentation.dto

import com.seong.travelercalculator.activity.domain.Expense

data class ExpenseResponse(
    val id: String,
    val amount: Int,
    val travelerName: String,
) {
    companion object {
        fun from(expense: Expense): ExpenseResponse {
            return ExpenseResponse(
                id = expense.id,
                amount = expense.amount,
                travelerName = expense.traveler.name,
            )
        }
    }
}
