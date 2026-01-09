# 📝 Secure Spring Boot To-Do Application

A full-stack, production-style To-Do web application built using Spring Boot, Spring Security, PostgreSQL, and Thymeleaf.  
The application supports user authentication, profile management, and task tracking with a clean and modern UI.

---

## 🚀 Features

- User Registration & Login using Spring Security
- Password Encryption with BCrypt
- Create, Update, Delete To-Do items
- Mark tasks as completed
- Profile dropdown with logged-in username
- View Profile page
- Change Password functionality
- Secure Logout with CSRF protection
- Responsive and modern UI using Bootstrap

---

## 🛠 Tech Stack

**Backend**
- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA (Hibernate)

**Database**
- PostgreSQL

**Frontend**
- Thymeleaf
- Bootstrap
- CSS

**Build Tool**
- Maven

---

## 📂 Project Structure

```text
src
├── main
│   ├── java
│   │   └── com.devTanmay.todoapp
│   │       ├── config
│   │       ├── controller
│   │       ├── entity
│   │       ├── repository
│   │       └── service
│   └── resources
│       ├── templates
│       ├── static/css
│       └── application.properties
