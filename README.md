# 🎓 Student Skill Tracking Portal

A full-stack **Student Skill Tracking Portal** designed to help students monitor their skills, analyze test performance, build resumes, and predict placement readiness.

---

## 🚀 Project Overview

This platform enables students to:

* Track and improve technical skills
* Analyze performance through tests
* Build professional resumes
* Get placement readiness predictions
* Follow structured learning paths

---

## 🛠️ Tech Stack

### 🔹 Backend

* Java (Spring Boot)
* Spring Security + JWT
* Spring Data JPA (Hibernate)
* MySQL

### 🔹 Frontend

* React.js
* HTML, CSS, JavaScript

---

## 📂 Project Structure

```
StudentSkillPortal/
│
├── backend/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── model/
│   ├── dto/
│   ├── security/
│   ├── config/
│   └── exception/
│
├── frontend/
│   ├── components/
│   ├── pages/
│   ├── services/
│   ├── context/
│   └── App.js
```

---

## 🗄️ Database Design

### Core Tables:

* `users` – Student & admin details
* `skills` – Master skill list
* `student_skills` – Skill proficiency mapping
* `tests` – Test metadata
* `questions` – Test questions
* `test_results` – Student performance
* `projects` – Resume projects
* `certifications` – Student certifications
* `resumes` – Generated resumes
* `placement_predictions` – Placement score
* `learning_paths` – Skill improvement paths
* `student_learning_paths` – Progress tracking

---

## 🔗 API Endpoints

### 🔐 Authentication

* `POST /api/auth/register`
* `POST /api/auth/login`

---

### 👤 User Profile

* `GET /api/users/profile`
* `PUT /api/users/profile`

---

### 🧠 Skills

* `GET /api/skills`
* `POST /api/skills` (Admin)
* `POST /api/student-skills`

---

### 📝 Tests

* `GET /api/tests`
* `POST /api/tests` (Admin)
* `GET /api/tests/{id}/questions`
* `POST /api/tests/{id}/submit`

---

### 📊 Results & Analytics

* `GET /api/results`
* `GET /api/dashboard`

---

### 📄 Resume

* `POST /api/resume/generate`
* `GET /api/resume/download`

---

### 📁 Projects & Certifications

* `POST /api/projects`
* `GET /api/projects`
* `POST /api/certifications`

---

### 🤖 Placement Prediction

* `GET /api/placement/predict`

---

## 🔐 Authentication & Security

* JWT-based authentication
* Stateless session management
* BCrypt password hashing
* Protected APIs using Bearer token

---

## 📊 Key Features

### ✅ Skill Dashboard

* Track proficiency levels
* Identify strong & weak areas

### ✅ Test System

* Take skill-based tests
* Automatic score calculation

### ✅ Performance Analytics

* Average score tracking
* Weak area identification

### ✅ Resume Builder

* Auto-generate resume from profile
* Includes skills, projects, certifications

### ✅ Placement Prediction

* Based on:

  * Test scores
  * Skill levels
* Provides suggestions for improvement

### ✅ Learning Paths

* Structured roadmap for skill development
* Track progress

---

## ⚙️ Setup Instructions

### 🔹 Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

---

### 🔹 Database

```sql
CREATE DATABASE skill_tracker;
```

Update `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/skill_tracker
spring.datasource.username=root
spring.datasource.password=yourpassword
```

---

### 🔹 Frontend

```bash
cd frontend
npm install
npm start
```

---

## 🧪 Testing APIs

Use:

* Postman / Thunder Client

Steps:

1. Register user
2. Login → get JWT token
3. Use token in headers:

   ```
   Authorization: Bearer <token>
   ```

---

## 🎯 Future Enhancements

* PDF resume generation
* AI-based placement prediction
* Company-wise eligibility tracking
* Interview preparation module

---

## 💡 Highlights

* Clean architecture (Controller → Service → Repository)
* Proper DB normalization
* Secure JWT authentication
* Scalable design
* Industry-level backend structure

---

## ⭐ If you like this project

Give it a ⭐ on GitHub!

