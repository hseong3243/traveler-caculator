# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

여행자의 계산기 (Traveler's Calculator) - A trip expense calculator application for travelers to track budgets and expenses across multi-day trips.

## Technology Stack

### Backend
- **Language:** Kotlin 2.2.21 (JVM 17)
- **Framework:** Spring Boot 4.0.0
- **Build:** Gradle 9.2.1 (Kotlin DSL)
- **Database:** H2 (development), MySQL (production)
- **ORM:** Spring Data JPA
- **Testing:** Kotest 6.0.0, MockK 1.14.2

### Frontend
- **Framework:** React 19.2.0 with TypeScript 5.9.3
- **Build:** Vite 6.0.7
- **Routing:** React Router DOM 7.9.6
- **HTTP Client:** Axios 1.13.2

## Development Commands

### Backend
```bash
./gradlew build          # Build the project
./gradlew test           # Run all tests
./gradlew bootRun        # Run the application (port 8080)
./gradlew clean          # Clean build artifacts
./gradlew bootJar        # Create executable JAR
```

### Frontend
```bash
cd frontend
npm install              # Install dependencies
npm run dev              # Run dev server (Vite)
npm run build            # Build for production
npm run lint             # Run ESLint
npm run preview          # Preview production build
```

## Architecture

### Backend Package Structure
Base package: `com.seong.travelercalculator`

Organized by domain-driven design with CQRS pattern:
- `{domain}/domain` - Entity models and repositories
- `{domain}/service` - Business logic split into:
  - `{Domain}CommandService` - Write operations (create, update, delete)
  - `{Domain}QueryService` - Read operations (queries, lookups)
  - `dto` - Service-layer DTOs for requests/commands
- `{domain}/presentation` - Controllers and API DTOs
  - `dto` - API-layer DTOs for request/response
- `common` - Shared components (e.g., ApiResponse, WebConfig)

**CQRS Pattern:** Services are separated into Command (write) and Query (read) responsibilities. Commands may use Query services for lookups, but not vice versa.

### Frontend Structure
```
frontend/src/
├── components/     # Reusable UI components
├── pages/          # Page-level components (routed)
├── index.css       # Global styles (base for all styling)
├── App.tsx         # App root with routing
└── main.tsx        # Entry point
```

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
- Expense distribution: when splitting equally, remainders are distributed one-by-one to ensure exact total match (see `ActivityCommandService.distributeAmount`)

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

## Frontend Styling Requirements

**Design Principles:**
1. Mobile-first design (primary target device)
2. Black & white color scheme (see CSS variables in `index.css`)
3. Minimal, intuitive UI elements
4. All common styles defined in `frontend/src/index.css`

**Base Styles:**
- Use CSS custom properties from `:root` in `index.css` for colors
- Common classes: `.page-container`, `.page-header`, `.page-title`, `.button-primary`, `.button-secondary`, `.input-field`
- Always update `index.css` when defining new common styles

**Key Variables:**
```css
--color-background: #ffffff
--color-text: #000000
--color-button-bg: #000000
--color-input-bg: #f8f8f8
```