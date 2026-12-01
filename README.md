# Personal Finance Manager — Java Full Stack Project

![Java](https://img.shields.io/badge/Java-Development-E76F00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Planned-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Planned-4169E1?logo=postgresql&logoColor=white)
![Angular](https://img.shields.io/badge/Angular-Planned-DD0031?logo=angular&logoColor=white)
![Status](https://img.shields.io/badge/Status-In%20Progress-orange)
![Progress](https://img.shields.io/badge/Roadmap-7%2F44%20days-blue)

[Overview](#overview) · [Technologies](#technologies) · [Features](#features) · [Roadmap](#development-roadmap) · [Getting Started](#getting-started) · [Learning Process](#learning-process)

## Overview

Personal Finance Manager is an incremental software development project designed to simulate personal income and expense management. It evolves from a Java console application into a full stack system with a REST API, relational database, and Angular frontend.

The project is part of a 44-day learning roadmap focused on practical software development, code quality, testing, and preparation for junior Java, backend, and full stack roles.

## Technologies

| Area | Technologies |
|---|---|
| Core | Java |
| Backend (planned) | Spring Boot, Maven, JPA/Hibernate, Spring Security |
| Database (planned) | PostgreSQL, SQL |
| Frontend (planned) | Angular, TypeScript |
| Testing (planned) | JUnit, Mockito, integration tests |
| Version control and delivery | Git, GitHub, GitHub Actions and Docker (planned) |

## Project Objectives

- Develop readable, maintainable Java applications using OOP, collections, generics and exception handling.
- Apply Clean Code, SOLID, DRY, KISS and YAGNI without overengineering.
- Design a REST API with persistence, DTOs, validation and consistent error handling.
- Model relational data and apply SQL joins, aggregations and transactions.
- Implement unit and integration tests, basic security and appropriate resilience practices.
- Build an Angular interface that consumes the API.
- Automate builds and tests, document technical decisions and deliver a reproducible demo.

## Features

The following checklist describes the planned product scope. Implementation status will be updated when verified in the repository.

<details open>
<summary><b>Version 1 — Java console application</b></summary>

- [ ] Register sample income and expenses.
- [ ] Calculate balance and savings percentage.
- [ ] Validate inputs and separate calculations into clear methods.

</details>

<details>
<summary><b>Version 2 — Object-oriented application</b></summary>

- [ ] Model transactions and categories.
- [ ] Separate business logic from input/output.
- [ ] Refactor using Clean Code and SOLID.
- [ ] Test calculations and edge cases.

</details>

<details>
<summary><b>Version 3 — Spring Boot REST API</b></summary>

- [ ] Implement CRUD for transactions and categories.
- [ ] Connect to PostgreSQL.
- [ ] Add DTOs, validation and consistent error responses.
- [ ] Add unit and integration tests.
- [ ] Implement basic security within project scope.

</details>

<details>
<summary><b>Version 4 — Full stack application</b></summary>

- [ ] Build an Angular interface to view, register and edit transactions.
- [ ] Integrate HTTP services and handle loading and error states.
- [ ] Document setup and technical decisions.
- [ ] Deliver a deployed or locally reproducible demo.

</details>

## Development Roadmap

**Progress:** 7/44 learning days completed (15.9%). Updated November 30, 2026.

`███░░░░░░░░░░░░░░░░░` 15.9%

| Phase | Roadmap days | Revised schedule | Deliverable | Status |
|---|---|---|---|---|
| Java fundamentals | 1–7 | Before Dec 1 | Console application | Learning completed |
| Intermediate Java and code quality | 8–14 | Dec 1–5 | OOP refactoring and unit tests | Next |
| SQL and Spring Boot | 15–21 | Dec 7–11 | REST CRUD API | Planned |
| Testing, security and resilience | 22–28 | Dec 11–17 | Tested backend | Planned |
| Angular integration | 29–35 | Dec 18–22 | Functional interface | Planned |
| CI/CD and deployment | 36–40 | Dec 23–26 | Pipeline and reproducible demo | Planned |
| Review and portfolio | 41–44 | Dec 28–31 | Final demo and interview practice | Planned |

Dates are targets, not proof of mastery. Some learning days are combined to fit the revised schedule. Java, Spring Boot, SQL, testing and a working application take priority over optional complexity.

<details>
<summary><b>Detailed technical checklist</b></summary>

### Java Core
- [ ] Verify mastery of variables, types, operators, conditionals, loops, methods, arrays and strings.
- [ ] Verify classes, objects, constructors, encapsulation, inheritance, polymorphism, abstraction and interfaces.
- [ ] Collections, generics and exceptions.
- [ ] Lambdas, Streams and Optional.
- [ ] Debugging and Maven.

### Design and code quality
- [ ] Readable naming, cohesive methods and clear responsibilities.
- [ ] Safe refactoring and elimination of unnecessary duplication.
- [ ] SOLID: SRP, OCP, LSP, ISP and DIP.
- [ ] DRY, KISS and YAGNI.
- [ ] Evaluate when abstractions add value.

### SQL and backend
- [ ] Relational modeling, keys and relationships.
- [ ] SELECT, filters, JOIN, GROUP BY, subqueries and transactions.
- [ ] HTTP, status codes and REST design.
- [ ] Controllers, services, repositories and dependency injection.
- [ ] DTOs, validation, JPA/Hibernate and global error handling.
- [ ] Authentication and authorization with Spring Security.

### Testing, resilience and operations
- [ ] JUnit, Mockito and integration tests for endpoints and persistence.
- [ ] Edge cases, invalid data and expected errors.
- [ ] Logging without exposing secrets.
- [ ] Transient failures, timeouts, retries and idempotency.
- [ ] GitHub Actions builds and tests.
- [ ] Docker and basic deployment.

### Frontend
- [ ] TypeScript fundamentals.
- [ ] Angular components, services, routing and forms.
- [ ] HTTP integration, loading states and error handling.
- [ ] End-to-end user flows.

</details>

## Project Structure

Proposed target structure (directories will be added as the project evolves):

```text
personal-finance-manager/
├── README.md
├── .gitignore
├── learning_log.md
├── backend/          # Java / Spring Boot (planned)
├── frontend/         # Angular (planned)
├── docs/             # Design and setup notes (planned)
└── .github/
    └── workflows/    # CI/CD (planned)
```

## Getting Started

### Prerequisites

- Java JDK and Git.
- A Java-compatible IDE or editor.
- Maven, PostgreSQL, Node.js and Angular tooling for later phases.

### Local setup

Clone this repository and open the existing Java project in your IDE. Build and run instructions, required versions and configuration details will be added once the implementation is verified.

## Learning Process

<details>
<summary><b>Study routine and quality criteria</b></summary>

The revised December plan allocates three hours per study day to Java, including theory, independent coding and project work. Review and practice are integrated into each block.

Understand → explain without notes → implement → test → review errors → apply to the project → revisit later.

A feature is complete when it works for expected and relevant edge cases, uses clear responsibilities, includes appropriate tests, has a meaningful commit and can be explained independently.

</details>

<details>
<summary><b>Git, GitHub and CI/CD</b></summary>

- [ ] Basic Git commands and .gitignore.
- [ ] Branches, merges and conflict resolution.
- [ ] Pull requests and diff review.
- [ ] GitHub Actions with Maven builds and tests.
- [ ] Environment variables, secrets and deployment.

Example commit conventions:

```text
feat: calculate monthly savings
refactor: extract transaction validation
test: cover invalid amounts
docs: document local setup
```

Use fictional financial data. Never commit passwords, tokens or real personal financial information.

</details>

<details>
<summary><b>Weekly learning log and career preparation</b></summary>

```text
Week:
What I learned:
What I built:
What I can explain without notes:
Errors I resolved:
Tests I ran:
GitHub evidence:
Job applications:
What to reinforce next:
```

Keep CV and GitHub updated, track job requirements, practice technical explanations in Spanish and English, and apply for relevant roles throughout the program. Measure progress through working features, independent exercises, tests and explanations, not commit count alone.

</details>

## Project Status

Work in progress. The roadmap tracks learning progress separately from verified product features. The project will evolve incrementally, with documentation and evidence added as implementation progresses.

## Author

Gabriela Rivera
