package com.seong.travelercalculator.activity.service.dto

class UpdateActivityCommand(
    val activityId: String,
    val expenses: List<UpdateExpenseCommand>,
) {

    data class UpdateExpenseCommand(
        val expenseId: String,
        val amount: Int,
    )
}
