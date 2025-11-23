package com.seong.travelercalculator.activity.domain

import org.springframework.data.jpa.repository.JpaRepository

interface ActivityRepository: JpaRepository<Activity, String>
