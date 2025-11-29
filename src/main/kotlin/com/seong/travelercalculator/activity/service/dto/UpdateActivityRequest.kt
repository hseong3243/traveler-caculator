package com.seong.travelercalculator.activity.service.dto

class UpdateActivityRequest(
    val activityId: String,
    val expenses: List<UpdateExpenseRequest>,
) {

    data class UpdateExpenseRequest(
        val expenseId: String,
        val amount: Int,
    )
}
