<div align="center">

# 🏋️ AI Fitness Tracker

**A microservices-based fitness tracking platform with AI-powered activity recommendations**

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![React](https://img.shields.io/badge/React-20232A?style=for-the-badge&logo=react&logoColor=61DAFB)](https://react.dev/)
[![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)](https://www.docker.com/)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![MongoDB](https://img.shields.io/badge/MongoDB-47A248?style=for-the-badge&logo=mongodb&logoColor=white)](https://www.mongodb.com/)

</div>

---

## 📖 Overview

**AI Fitness Tracker** is a full-stack, microservices-based application that lets users log their workouts and receive **AI-generated, personalized fitness recommendations** based on their activity history. The system is built around a Spring Cloud microservices architecture — with independent services for users, activity tracking, and AI-driven insights — all secured, containerized, and communicating through a mix of synchronous and event-driven patterns.

The project was built as a hands-on deep dive into production-grade backend patterns: service discovery, centralized configuration, API gateways, message queues, and identity management, combined with a real AI integration rather than a toy example.

---

## ✨ Features

- 📊 **Activity Logging** — Track workouts, sets, duration, calories, and other activity metrics
- 🤖 **AI-Powered Recommendations** — Get personalized suggestions and insights generated from your logged activity data via Google Gemini AI
- 🔐 **Secure Authentication & Authorization** — Centralized identity and access management with Keycloak (OAuth2 / OpenID Connect)
- 🧩 **Microservices Architecture** — Independently deployable services for users, activities, and AI recommendations
- 🔎 **Service Discovery** — Services register and discover each other dynamically via Eureka
- 🚪 **API Gateway** — Single entry point that routes requests to the right downstream service
- ⚙️ **Centralized Configuration** — Externalized configuration managed through a Config Server
- 📨 **Event-Driven Communication** — Asynchronous messaging between services using RabbitMQ (e.g., activity events triggering AI recommendation generation)
- 🗄️ **Polyglot Persistence** — PostgreSQL for structured/relational data, MongoDB for activity and AI recommendation documents
- 🐳 **Containerized** — Every service is Dockerized for consistent local development and deployment
- 💻 **React Frontend** — A frontend client to log activities and view AI-generated insights

---

## 🏗️ Architecture

The application follows a **Spring Cloud microservices** architecture:

```
                                   ┌────────────────────┐
                                   │ React Frontend     │
                                   │fitness-app-frontend│
                                   └──────────┬──────────
                                              │
                                              ▼
                                   ┌────────────────────┐
                                   │     API Gateway    │
                                   │       (gateway)    │
                                   └──────────┬──────────
                                              │
                     ┌────────────────────────┼─────────────────────────┐
                     ▼                        ▼                         ▼
           ┌──────────────────┐   ┌──────────────────────┐   ┌──────────────────┐
           │   User Service   │   │   Activity Service    │   │    AI Service   │
           │  (userservice)   │   │   (activityservice)   │   │   (aiservice)   │
           │  → PostgreSQL    │   │   → MongoDB           │   │   → MongoDB     │
           └──────────────────┘  └──────────┬──────────────┘  └─────────┬────────┘
                                              │  RabbitMQ (async event)     │
                                              └──────────────────────────────┘
                                                          │
                                                          ▼
                                              ┌────────────────────────┐
                                              │     Google Gemini AI   │
                                              │ (recommendation engine)│
                                              └────────────────────────┘

     All services register with Eureka (service discovery)
     All services pull shared config from the Config Server
     Keycloak secures the API Gateway and downstream services (OAuth2 / OIDC)
```

**Flow:** A user logs an activity → the Activity Service persists it and publishes an event to RabbitMQ → the AI Service consumes the event, calls the Gemini AI API, and stores a personalized recommendation → the frontend fetches and displays it.

---

## 🧰 Tech Stack

| Layer | Technology |
|---|---|
| **Backend Language** | Java |
| **Backend Framework** | Spring Boot, Spring Cloud (Eureka, Gateway, Config Server) |
| **Frontend** | React.js |
| **Authentication** | Keycloak (OAuth2 / OpenID Connect) |
| **Messaging** | RabbitMQ |
| **Databases** | PostgreSQL (relational data), MongoDB (activity & recommendation documents) |
| **AI** | Google Gemini AI API |
| **Containerization** | Docker |
| **Service Discovery** | Netflix Eureka |

---

## 📁 Project Structure

```
AI-Fitness-Tracker/
├── activityservice/         # Logs and manages user workout/activity data (MongoDB)
├── aiservice/                # Consumes activity events, calls Gemini AI, stores recommendations
├── configserver/             # Centralized externalized configuration for all services
├── eureka/                   # Service discovery / registry server
├── gateway/                  # API Gateway — single entry point, request routing
├── userservice/              # User management (PostgreSQL)
├── fitness-app-frontend/     # React frontend client
└── README.md
```

---

## ⚙️ Prerequisites

- **Java 17+** and **Maven**
- **Node.js** and **npm** (for the frontend)
- **Docker** — used to run RabbitMQ and Keycloak locally
- A **Google Gemini API key** ([get one here](https://ai.google.dev/))
- PostgreSQL and MongoDB running locally

---

## 🔐 Authentication Flow

1. Users authenticate against **Keycloak**, which issues an OAuth2 access token.
2. The React frontend attaches this token to API requests.
3. The **API Gateway** validates the token before routing requests downstream.
4. Downstream services (User, Activity, AI) trust the gateway-validated identity for authorization decisions.

---

## 📨 Event-Driven AI Recommendations

Rather than generating recommendations synchronously (which would slow down activity logging), the system uses **RabbitMQ** to decouple the two concerns:

1. User logs a new activity → **Activity Service** saves it to MongoDB.
2. Activity Service publishes an `ActivityLoggedEvent` to a RabbitMQ exchange.
3. **AI Service** consumes the event, builds a prompt from the user's recent activity data, and calls the **Gemini AI API**.
4. The generated recommendation is stored in MongoDB and made available via the AI Service's API for the frontend to display.

This keeps activity logging fast and responsive while recommendation generation happens asynchronously in the background.

---

## 🗺️ Roadmap

- [ ] Add automated tests (unit + integration) across services
- [ ] Add a `docker-compose.yml` to spin up the entire stack (infra + services) with one command
- [ ] Add CI/CD pipeline (GitHub Actions) for build and deployment
- [ ] Expand AI recommendations to include meal/nutrition suggestions
- [ ] Add real-time activity sync from wearables
- [ ] Add API documentation (Swagger / OpenAPI) for each service

---

## 🤝 Contributing

Contributions, issues, and feature requests are welcome!

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---


## 👤 Author

**Debarghya Mukherjee**

- GitHub: [@Sonu-9999](https://github.com/Sonu-9999)
- LinkedIn: [Debarghya Mukherjee](https://www.linkedin.com/in/debarghya-mukherjee-839a00332)
- Email: debarghyamukherjee60@gmail.com

<div align="center">

⭐ If you found this project interesting, consider giving it a star!

</div>
