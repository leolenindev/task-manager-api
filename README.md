# Task Manager API

A task management REST API built with Java 21 and Spring Boot 3. 
Features JWT authentication, project-based organization, team 
collaboration and role-based access control.

## Tech Stack

![Java](https://img.shields.io/badge/Java-21-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)
![JWT](https://img.shields.io/badge/JWT-0.12.6-orange)
![Flyway](https://img.shields.io/badge/Flyway-11.7-red)

## Features

- User registration and JWT-based authentication
- Project creation and management
- Team collaboration with role-based access (OWNER / MEMBER)
- Task management with priority, status and due date
- API documentation via Swagger UI

## How to run

> Docker instructions coming soon.

## Design decisions

- **DTOs over entities**: avoids leaking database structure in 
  responses and simplifies validation.
- **Stateless JWT**: no server-side session storage, easier to 
  scale horizontally.
- **Flyway migrations**: database schema versioned alongside code.
- **JDBC awareness**: project uses JPA for simplicity, but the 
  author has 4 years of production experience with JDBC Template 
  in legacy systems.

## Status

🚧 In progress
