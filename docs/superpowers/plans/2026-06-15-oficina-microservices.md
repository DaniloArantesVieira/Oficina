# Oficina Microservices Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Build two Spring Boot microservices for a mechanic shop assignment: clients and service appointments.

**Architecture:** Two independent Maven projects run on separate ports. `microservico-clientes` owns client data on port 8081. `microservico-agendamentos` owns appointments on port 8082 and validates `clienteId` through REST before saving or updating appointments.

**Tech Stack:** Java 8, Spring Boot 2.7.18, Spring Web, Spring Data JPA, H2, Bean Validation, Springdoc OpenAPI, JUnit 5, MockMvc.

---

### Task 1: Project Structure

**Files:**
- Create: `microservico-clientes/pom.xml`
- Create: `microservico-agendamentos/pom.xml`
- Create: application classes and `application.properties` for both services

- [ ] Create two Maven Spring Boot projects with separate package names.
- [ ] Configure ports 8081 and 8082.
- [ ] Configure independent H2 databases.

### Task 2: RED Tests

**Files:**
- Create: `microservico-clientes/src/test/java/br/com/oficina/clientes/ClienteControllerIntegrationTest.java`
- Create: `microservico-agendamentos/src/test/java/br/com/oficina/agendamentos/AgendamentoControllerIntegrationTest.java`

- [ ] Write integration tests for client CRUD and validation.
- [ ] Write integration tests for appointment CRUD, validation, and client lookup.
- [ ] Run tests before implementation and confirm failures.

### Task 3: Client Microservice

**Files:**
- Create model, repository, service, controller, DTOs, and exception handler under `microservico-clientes/src/main/java/br/com/oficina/clientes`

- [ ] Implement `Cliente` entity.
- [ ] Implement repository with CPF uniqueness checks.
- [ ] Implement request/response DTOs.
- [ ] Implement service-level CRUD rules.
- [ ] Implement REST controller.
- [ ] Implement validation and API errors.

### Task 4: Appointment Microservice

**Files:**
- Create model, repository, service, controller, DTOs, REST client, and exception handler under `microservico-agendamentos/src/main/java/br/com/oficina/agendamentos`

- [ ] Implement `Agendamento` entity.
- [ ] Implement `StatusAgendamento` enum.
- [ ] Implement request/response DTOs.
- [ ] Implement client REST lookup.
- [ ] Implement service-level CRUD rules.
- [ ] Implement REST controller and API errors.

### Task 5: Documentation and Execution

**Files:**
- Create: `README.md`

- [ ] Add run commands for both microservices.
- [ ] Document ports, Swagger URLs, H2 URLs, endpoints, and sample requests.
- [ ] Add Maven wrappers for both services.
- [ ] Run tests and package builds.
- [ ] Start both services and verify local endpoints.

