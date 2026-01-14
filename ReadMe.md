# 🎫 Support Ticket Mini System

A full-stack **Support Ticket Management System** built using  
**Spring Boot (Backend)**, **React (Frontend)**, and **MySQL (Database)**.

This project demonstrates **authentication, authorization, JWT security, and CRUD operations** and is designed to be **interview-ready**.

---

## 📌 Features

### 🔐 Authentication & Authorization
- User Registration & Login
- JWT-based authentication
- Role-based access (`USER`, `ADMIN`)
- Secure password storage using BCrypt

### 🎟 Ticket Management
- Create support tickets
- View tickets
- Update ticket status & priority (Admin)
- Delete tickets (Admin / Owner with rules)
- Ticket lifecycle management

### 🌐 Frontend
- React + Vite
- Protected routes
- Axios with JWT interceptor
- Clean and simple UI

### 🛠 Backend
- Spring Boot REST APIs
- Spring Security
- JWT (JJWT 0.11.5)
- MySQL with JPA & Hibernate
- Global exception handling
- Request logging filter

---

## 🧰 Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- JWT (jjwt 0.11.5)
- MySQL
- Maven

### Frontend
- React (Vite)
- JavaScript
- Axios
- React Router DOM

---

## 📂 Project Structure

### Backend
```
src/main/java/com/anka/SupportTicketApplication
├── config
│   ├── JwtUtil.java
│   ├── SecurityConfig.java
│   └── RequestLoggingFilter.java
├── controller
│   ├── AuthController.java
│   └── TicketController.java
├── service
│   ├── AuthService.java
│   └── TicketService.java
├── repository
│   ├── UserRepository.java
│   └── TicketRepository.java
├── model
│   ├── User.java
│   ├── Ticket.java
│   └── Role.java
├── exception
│   └── GlobalExceptionHandler.java
└── SupportTicketApplication.java
```

### Frontend
```
src
├── api
│   └── axios.js
├── auth
│   └── AuthContext.jsx
├── components
│   └── Navbar.jsx
├── pages
│   ├── Login.jsx
│   ├── Register.jsx
│   ├── TicketList.jsx
│   ├── CreateTicket.jsx
│   └── TicketDetail.jsx
├── routes
│   └── ProtectedRoute.jsx
└── App.jsx
```

---

## ⚙️ How to Run the Project

### 🔹 Prerequisites
- Java 17+
- Node.js (v18+)
- Maven
- MySQL
- VS Code / IntelliJ

---

## 🟢 Backend Setup

### 1️⃣ Create Database
```sql
CREATE DATABASE support_ticket_db;
```

### 2️⃣ Configure application.properties
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/support_ticket_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

### 3️⃣ Run Backend
```bash
mvn clean install
mvn spring-boot:run
```

Backend runs on:
```
http://localhost:8080
```

---

## 🟢 Frontend Setup

### 1️⃣ Install Dependencies
```bash
cd support-ticket-frontend
npm install
```

### 2️⃣ Start Frontend
```bash
npm run dev
```

Frontend runs on:
```
http://localhost:5173
```

---

## 🔄 End-to-End Flow
```
Register a user
↓
Login → JWT is generated
↓
JWT stored in localStorage
↓
Axios interceptor attaches JWT to requests
↓
User is redirected to ticket dashboard
↓
Perform ticket operations
↓
Logout clears JWT
```

---

## 🔐 Security Details
```
Passwords are hashed using BCrypt

JWT contains:
- userId (subject)
- role (claim)
- Token expiration: 1 hour

Backend enforces all authorization rules

Frontend does not trust client-side roles
```

---

## 🧪 API Endpoints

| Method | Endpoint         | Description     |
|--------|------------------|-----------------|
| POST   | `/auth/register` | Register user   |
| POST   | `/auth/login`    | Login & get JWT |
| GET    | `/tickets`       | Get tickets     |
| POST   | `/tickets`       | Create ticket   |
| GET    | `/tickets/{id}`  | View ticket     |
| PATCH  | `/tickets/{id}`  | Update ticket   |
| DELETE | `/tickets/{id}`  | Delete ticket   |

---

## 👤 Author
```
Arbaaz SK
Full-Stack Developer
📍 India
```