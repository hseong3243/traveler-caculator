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
- **Testing:** Kotest 6.0.0, MockK 1.14.2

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

Organized by domain-driven design:
- `{domain}/domain` - Entity models and repositories
- `{domain}/service` - Business logic and DTOs
- `{domain}/presentation` - Controllers and API DTOs
- `common` - Shared components (e.g., ApiResponse)

### Domain Model

**Core Entities (Korean → English):**
- **사용자 (Member)** - User who creates and manages trips
- **여행 (Trip)** - Trip container with name, dates, optional password, shareable via links
- **여행자 (Traveler)** - Person participating in a trip, has name and budget (KRW or JPY)
- **활동 (Activity)** - Activity with expenses, can be split per-traveler or equally
- **지출 (Expense)** - Individual expense tied to a traveler within an activity

**Entity Relationships:**
- Trip 1→N Traveler (ManyToOne from Traveler to Trip, LAZY fetch)
- Trip 1→N Activity (ManyToOne from Activity to Trip, LAZY fetch)
- Activity 1→N Expense (OneToMany from Activity, EAGER fetch, cascade ALL, orphan removal)
- Expense N→1 Traveler (ManyToOne, EAGER fetch)

**Key Business Rules:**
- Budget can be assigned per-traveler or split equally among all travelers
- Activity expenses can be assigned per-traveler or split equally
- Trips without password are publicly accessible via link
- Budget and expense amounts must be >= 0 (validated in domain entities)
- Expense distribution: when splitting equally, remainders are distributed one-by-one to ensure exact total match

## Kotlin/JPA Configuration

The all-open plugin is configured for JPA entity classes (`@Entity`, `@MappedSuperclass`, `@Embeddable`) to allow proxy generation.

Compiler flags: `-Xjsr305=strict` for null-safety interop with Java.

## Testing

**Framework:** Kotest (FunSpec style)

**Test Structure:**
```kotlin
class MyServiceTest : FunSpec({
    context("method name") {
        test("scenario description") {
            // test implementation
        }
    }
})
```

**Test Guidelines:**
- Always use Kotest for new tests
- Use MockK for mocking dependencies
- Use Kotest matchers (e.g., `shouldBe`, `shouldHaveSize`, `shouldBeGreaterThanOrEqual`)
- Organize tests with `context` for grouping related scenarios
- 프론트엔드 스타일 요구사항은 다음과 같아.  1. 애플리케이션은 주로 모바일 환경에서 동작할거야 2.검은색과 흰색을 주로 사용했으면 좋겠어 3.이외의 스타일은 대중적인 스타일로 네가 결정하면 돼 4.페이지의 요소는 최소한으로 구성하며 직관적이어야 해
- 프론트엔드의 스타일은 @frontend/src/index.css 를 베이스로 해주고 새로운 공통 스타일을 정의할 때도 해당 파일을 갱신하도록 해.