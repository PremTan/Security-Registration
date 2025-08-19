# 🚀 Session-Based Authentication System with Spring Boot & Spring Security

This project demonstrates a **complete backend authentication flow** using **Spring Boot** and **Spring Security** with **classic HTTP sessions** (no JWT involved).  
It’s designed to be **simple, secure, and production-ready** for applications where session-based authentication is more suitable.

---

## 🔹 Features
- 📝 **User Registration** (Spring Boot + MySQL + JPA + Lombok)
- 🔐 **Login & Logout** using Spring Security’s built-in session management
- 👤 **/me endpoint** → fetches the currently logged-in user’s profile
- 🚪 **Logout endpoint** → invalidates the session and clears the `SecurityContext`
- ⚠️ **Custom unauthorized response handling** for better API feedback

---

## 🔹 Why Session-Based Auth?
- ✅ Ideal for **server-rendered** or **smaller applications**
- ✅ Simpler than JWT for apps where **backend and client share a domain**
- ✅ **Secure by default** → session IDs aren’t stored in JavaScript-accessible storage
- ✅ **Automatic expiration** & built-in Spring Security support

---

## 🔹 Authentication Flow
1. **User Registration** → Credentials saved securely in MySQL (with BCrypt hashing).  
2. **Login** → Spring Security authenticates and creates an HTTP session.  
3. **/me Endpoint** → Returns user details if logged in, else `"Not authenticated"`.  
4. **Logout** → Invalidates the session, user must log in again.  

---

## 🛠️ Tech Stack
- **Java 17+**
- **Spring Boot 3+**
- **Spring Security**
- **Spring Data JPA**
- **MySQL**
- **Lombok**

---

## 🚀 Getting Started

### 1️⃣ Clone the repository
```bash
git clone https://github.com/PremTan/Security-Registration.git
cd Security-Registration


2️⃣ Configure Database

Update your application.properties with your MySQL credentials:

spring.datasource.url=jdbc:mysql://localhost:3306/security_demo
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

3️⃣ Run the project
mvn spring-boot:run

4️⃣ API Endpoints

POST /register → Register a new user

POST /login → Login with username & password

GET /me → Get logged-in user’s profile

POST /logout → Logout and invalidate session

📌 Future Enhancements

Role-based authorization (Admin/User)

Frontend integration (React/Angular/Vue)

Email verification & password reset

👨‍💻 Author

Prem Tandalekar
🔗 GitHub
