# Requirements Management App

A team-based academic web application for managing software requirements and design artifacts.

## Features
- User registration, authentication and profile management
- Project creation, sharing and collaboration
- Management of use cases and CRC cards
- Comments and links between use cases and CRC cards
- Generation of UML use case and class diagrams

## Technologies
Java 17, Spring Boot, Spring Security, Spring Data JPA, MySQL, Thymeleaf, Maven, JUnit 5 and Mockito.

## Getting started
1. Install Java 17 and MySQL.
2. Create a MySQL database named `requirements_app` and a database user with access to it.
3. Configure `DB_USERNAME` and `DB_PASSWORD` as environment variables (after updating `application.properties` to read these variables).
4. From the project root, run `mvnw.cmd spring-boot:run` on Windows Command Prompt (or `./mvnw spring-boot:run` on Linux/macOS).
5. Open http://localhost:8080.

## Project context
Developed collaboratively as an academic software engineering project at the University of Ioannina.
