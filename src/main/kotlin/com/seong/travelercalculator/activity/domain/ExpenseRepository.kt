package com.seong.travelercalculator.activity.domain

import com.seong.travelercalculator.traveler.domain.Traveler
import org.springframework.data.jpa.repository.JpaRepository

interface ExpenseRepository: JpaRepository<Expense, String> {
    fun findAllByTravelerIdIn(travelerIds: List<String>): List<Expense>
}
