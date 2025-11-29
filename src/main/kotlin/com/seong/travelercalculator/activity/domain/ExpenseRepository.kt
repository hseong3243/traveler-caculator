package com.seong.travelercalculator.activity.domain

import org.springframework.data.jpa.repository.JpaRepository

interface ExpenseRepository: JpaRepository<Expense, String> {
    fun findByTravelerId(travelerId: String): Expense?
}
