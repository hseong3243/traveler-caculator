# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

여행자의 계산기 (Traveler's Calculator) - A trip expense calculator application for travelers to track budgets and expenses across multi-day trips.

## Technology Stack

- **Language:** Kotlin 2.2.21 (JVM 17)
- **Framework:** Spring Boot 4.0.0
- **Build:** Gradle 9.2.1 (Kotlin DSL)
- **Database:** H2 (development), MySQL (production)
- **ORM:** Spring Data JPA

## Build Commands

```bash
./gradlew build          # Build the project
./gradlew test           # Run all tests
./gradlew bootRun        # Run the application
./gradlew clean          # Clean build artifacts
./gradlew bootJar        # Create executable JAR
```

## Architecture

### Package Structure
Base package: `com.seong.travelercalculator`

### Domain Model

**Core Entities (Korean → English):**
- **사용자 (Member)** - User who creates and manages trips
- **여행 (Trip)** - Trip container with name, dates, optional password, shareable via links
- **여행자 (Traveler)** - Person participating in a trip, has name and budget (KRW or JPY)
- **여정 (Itinerary)** - Daily schedule within a trip (one per day)
- **활동 (Activity)** - Activity with expenses, can be split per-traveler or equally

**Key Business Rules:**
- Budget can be assigned per-traveler or split equally among all travelers
- Activity expenses can be assigned per-traveler or split equally
- Itinerary dates must fall within trip start/end dates
- One itinerary per day per trip
- Trips without password are publicly accessible via link

## Kotlin/JPA Configuration

The all-open plugin is configured for JPA entity classes (`@Entity`, `@MappedSuperclass`, `@Embeddable`) to allow proxy generation.

Compiler flags: `-Xjsr305=strict` for null-safety interop with Java.
- 테스트 작성시에는 항상 kotest를 이용해줘.