package com.seong.travelercalculator.activity.presentation.dto

import com.seong.travelercalculator.activity.domain.Activity
import java.time.ZonedDateTime

data class ActivityResponse(
    val id: String,
    val name: String,
    val activityDate: ZonedDateTime,
    val expenses: List<ExpenseResponse>,
) {
    companion object {
        fun from(activity: Activity): ActivityResponse {
            return ActivityResponse(
                id = activity.id,
                name = activity.name,
                activityDate = activity.activityDate,
                expenses = activity.expenses.map { ExpenseResponse.from(it) }
            )
        }
    }
}
