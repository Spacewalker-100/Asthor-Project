# Asthor Ops-Hub - IT Infrastructure & Incident Management Platform

![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green?style=flat-square&logo=springboot)
![Docker](https://img.shields.io/badge/Docker-Containerized-blue?style=flat-square&logo=docker)
![Architecture](https://img.shields.io/badge/Architecture-Microservices-purple?style=flat-square)

**Asthor Ops-Hub** is a production-ready microservices-based platform designed for IT infrastructure asset tracking, incident management, and automated operational alerting. 

---

## 🏛️ Architecture Overview

```text
[ Client / Postman ]
        │
        ▼
[ API Gateway Service ] ── (OAuth2 / JWT Token Validation & Rate Limiting)
        │
        ▼
[ Core Incident & Asset Service ]
        │
        ▼
[ PostgreSQL Database ]

Key Services
api-gateway: Entry point handling request routing, CORS policies, rate-limiting, and centralized JWT security.

core-service: Domain microservice managing IT asset inventory, ITSM ticket workflows, SLA monitoring, and alert triggers.

🛠️ Tech Stack
Backend: Java 21, Spring Boot 3, Spring Cloud Gateway, Spring Data JPA, Lombok.

Security: OAuth2 / JWT Resource Server integration.

Database: PostgreSQL 16.

DevOps & Containerization: Docker, Docker Compose, Multi-stage builds.

Testing: JUnit 5, Mockito.

🚀 Getting Started
Prerequisites
Docker & Docker Compose

Java 21 JDK (optional for local execution without Docker)

Quick Start (Docker)
Clone the repository:

Bash
git clone [https://github.com/Spacewalker-100/asthor-project.git](https://github.com/Spacewalker-100/asthor-project.git)
cd asthor-project
Run the environment:

Bash
docker compose up -d --build
Verify service health:

API Gateway: http://localhost:8080/actuator/health
