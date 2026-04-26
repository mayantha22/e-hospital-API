# 🏥 eHospital API

A RESTful API built with Spring Boot for managing hospital operations including patients, doctors, and appointments.

## 🛠️ Tech Stack
- Java 17
- Spring Boot 4
- Spring Security + JWT
- PostgreSQL
- JPA / Hibernate
- Lombok
- Swagger UI

## ✨ Features
- Secure authentication with JWT tokens
- Role based access control (DOCTOR / PATIENT)
- Patient management (CRUD)
- Doctor management (CRUD)
- Appointment booking system
- Input validation and proper error responses
- Pagination and sorting

## 🔍 Search
-Patients can be searched by disease using GET /patients/search?disease=fever

## 🚀 How to Run
1. Clone the repository
2. Create a PostgreSQL database called `ehospital`
3. Copy `application.properties.example` to `application.properties`
4. Fill in your database credentials and JWT secret
5. Run `EHospitalApplication.java`
6. API runs on `http://localhost:8080`

## 📄 API Documentation
After running the app, visit:
http://localhost:8080/swagger-ui/index.html

## 🔐 Authentication
1. Register → `POST /auth/register`
2. Login → `POST /auth/login` → get JWT token
3. Add token to `Authorization: Bearer <token>` header

## 👤 Author
Built by mayantha22 as a learning project