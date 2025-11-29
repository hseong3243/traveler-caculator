package com.seong.travelercalculator.activity.presentation.dto

import com.seong.travelercalculator.activity.service.dto.UpdateActivityCommand

data class UpdateActivityRequest(
    val expenses: List<UpdateExpenseRequest>,
) {
    data class UpdateExpenseRequest(
        val expenseId: String,
        val amount: Int,
    )
}
