package com.seong.travelercalculator.activity.service

import com.seong.travelercalculator.activity.domain.ActivityRepository
import com.seong.travelercalculator.traveler.domain.Traveler
import com.seong.travelercalculator.traveler.service.TravelerCommandService
import com.seong.travelercalculator.trip.domain.Trip
import com.seong.travelercalculator.trip.service.TripService
import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.ints.shouldBeGreaterThanOrEqual
import io.kotest.matchers.ints.shouldBeLessThanOrEqual
import io.kotest.matchers.shouldBe
import io.mockk.mockk
import java.time.ZonedDateTime

class ActivityServiceTest : FunSpec({

    val activityCommandService = ActivityCommandService(
        activityRepository = mockk<ActivityRepository>(),
        tripService = mockk<TripService>(),
        travelerService = mockk<TravelerCommandService>(),
    )

    fun createTravelers(count: Int): List<Traveler> {
        val trip = Trip(
            name = "테스트 여행",
            password = null,
            startDate = ZonedDateTime.now(),
            endDate = ZonedDateTime.now().plusDays(3),
        )
        return (1..count).map { Traveler(name = "여행자$it", trip = trip) }
    }

    context("distributeAmount") {

        test("금액이 여행자 수로 나누어떨어지면 모두 동일한 금액을 분배받는다") {
            val travelers = createTravelers(4)
            val amount = 100

            val expenses = activityCommandService.distributeAmount(amount, travelers)

            expenses shouldHaveSize 4
            expenses.forEach { it.amount shouldBe 25 }
            expenses.sumOf { it.amount } shouldBe amount
        }

        test("금액이 나누어떨어지지 않으면 일부 여행자가 1원 더 분배받는다") {
            val travelers = createTravelers(4)
            val amount = 5

            val expenses = activityCommandService.distributeAmount(amount, travelers)

            expenses shouldHaveSize 4
            expenses.sumOf { it.amount } shouldBe amount

            // 5 / 4 = 1, 5 % 4 = 1 → 3명은 1원, 1명은 2원
            val sortedAmounts = expenses.map { it.amount }.sorted()
            sortedAmounts shouldBe listOf(1, 1, 1, 2)
        }

        test("나머지가 여러 명에게 분배되는 경우도 합계가 정확하다") {
            val travelers = createTravelers(3)
            val amount = 10

            val expenses = activityCommandService.distributeAmount(amount, travelers)

            expenses shouldHaveSize 3
            expenses.sumOf { it.amount } shouldBe amount

            // 10 / 3 = 3, 10 % 3 = 1 → 2명은 3원, 1명은 4원
            val sortedAmounts = expenses.map { it.amount }.sorted()
            sortedAmounts shouldBe listOf(3, 3, 4)
        }

        test("분배된 금액은 기본 금액과 기본 금액+1 사이의 값만 가진다") {
            val travelers = createTravelers(7)
            val amount = 100

            val expenses = activityCommandService.distributeAmount(amount, travelers)

            val baseAmount = amount / travelers.size  // 14
            expenses.forEach { expense ->
                expense.amount shouldBeGreaterThanOrEqual baseAmount
                expense.amount shouldBeLessThanOrEqual baseAmount + 1
            }
            expenses.sumOf { it.amount } shouldBe amount
        }

        test("여행자가 1명이면 전체 금액을 분배받는다") {
            val travelers = createTravelers(1)
            val amount = 77

            val expenses = activityCommandService.distributeAmount(amount, travelers)

            expenses shouldHaveSize 1
            expenses.first().amount shouldBe 77
        }

        test("금액이 0이면 모든 여행자가 0원을 분배받는다") {
            val travelers = createTravelers(3)
            val amount = 0

            val expenses = activityCommandService.distributeAmount(amount, travelers)

            expenses shouldHaveSize 3
            expenses.forEach { it.amount shouldBe 0 }
            expenses.sumOf { it.amount } shouldBe 0
        }
    }
})
