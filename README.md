# 🔐 Spring Boot JWT Authentication Project

## 📌 Features
- User Registration
- User Login
- JWT Token Generation
- JWT Token Validation
- Protected API
- Stateless Authentication
- Simple Frontend (HTML + JS)

## 🛠 Tech Stack
- Spring Boot
- Spring Security
- JWT (jjwt)
- MySQL
- JPA (Hibernate)
- HTML + JavaScript

## 🚀 How to Run

1. Clone the repository
2. Create MySQL database:
   CREATE DATABASE dac;
3. Update application.properties with your DB username & password
4. Run the Spring Boot application
5. Open browser:
   http://localhost:8080/

## 🔄 Flow
Frontend → /auth/login  
↓  
AuthenticationManager  
↓  
CustomUserDetailsService  
↓  
JWT Generated  
↓  
Token sent in Authorization Header  
↓  
JwtFilter validates token  
↓  
Protected API accessed

## 📂 Project Structure
- config
- controller
- entity
- repository
- service
- util

---

✨ Created by Ram Wandile
