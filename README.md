# Authify – Spring Boot JWT Authentication Project 🔐

Authify is a backend authentication system built using **Spring Boot** with **JWT-based security**.  
It provides secure user registration, login, and profile access with cookie-based JWT authentication.

---

## 🚀 Features

- User Registration with encrypted password (BCrypt)
- Login with JWT token generation
- JWT stored securely in **HttpOnly Cookie**
- Protected APIs using Spring Security
- Custom JWT filter
- Welcome Email on registration (Gmail SMTP)
- Global exception handling
- Clean layered architecture (Controller, Service, Repository)

---

## 🛠️ Tech Stack

- Java 17+
- Spring Boot
- Spring Security
- JWT (io.jsonwebtoken)
- Spring Data JPA (Hibernate)
- MySQL
- Maven
- Gmail SMTP

---

## 📂 Project Structure

authify
│
├── controller
│ ├── AuthController
│ └── ProfileController
│
├── service
│ ├── AppUserDetailsService
│ ├── ProfileService
│ └── EmailService
│
├── filter
│ └── JwtRequestFilter
│
├── config
│ └── SecurityConfig
│
├── entity
│ └── UserEntity
│
├── repository
│ └── UserRepository
│
├── util
│ └── JwtUtil
│
└── exception
└── GlobalExceptionHandler

