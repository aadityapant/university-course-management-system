# Student Course Portal – Full Stack Application

This is a **full–stack student course registration platform** built using **Spring Boot (backend)** and **Angular (frontend)**.  
The system allows students to register, browse courses, view credit hours, enroll, and confirm their enrollment.

The application demonstrates **clean backend architecture**, **REST API integration**, and a **modular Angular frontend** using reactive forms and routing.

---

## 📌 Key Features

- User authentication
- Browse available courses
- View institute and credit hours
- Enroll in courses
- Confirm enrollment
- Validation on both frontend and backend
- DTO-driven responses (backend)
- Null-safe rendering (frontend)

---

## 🏗 Architecture Overview (High-Level)

Frontend (Angular) <----> Backend (Spring Boot) <----> Database (Postgres)

- Angular:

  - Standalone components
  - ReactiveFormsModule
  - Services + HttpClient
  - RxJS Observables
  - RouterOutlet navigation

- Spring Boot:
  - Controller → Service → Repository → Entity
  - Spring Data JPA
  - Hibernate ORM
  - DTO Response layers
  - MVC layered design

## 📂 Project Structure

```
Repository/
├── student-course-portal<backend>/
│ ├── src/main/java/com/aditya/student/course/portal/
│ ├── pom.xml
│ └── README.md
├── course-portal<frontend>/
│ ├── src/
│ ├── angular.json
│ └── README.md
└── README.md (this file)
```

## ⚙ Technologies Used

### Backend

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL

### Frontend

- Angular
- TypeScript
- HTML/CSS
- RxJS
- Angular Router

## 🚀 Getting Started (Development Setup)

### Requirements

- Node.js
- npm
- Java 17+
- MySQL

---

### 1. Start Backend

```powershell
  cd student.course.portal
  mvn spring-boot:run
```

Backend runs at: `http://localhost:8080`

### 2. Start Frontend

```powershell
  cd course-portal
  npm install
  ng serve
```

Frontend runs at: `http://localhost:4200`

## 🔗 API Endpoints (Examples)

| Method | Endpoint                   | Description        |
| ------ | -------------------------- | ------------------ |
| POST   | `/api/auth/login`          | authenticate user  |
| GET    | `/api/courses`             | list courses       |
| POST   | `/api/enroll`              | enroll in course   |
| PUT    | `/api/enroll/confirm/{id}` | confirm enrollment |

## 🔄 Data Flow

`Angular Component<-->Service<-->HttpClient<->REST API<-->Service<-->Repository<-->Database`

## ✨ Highlights

- End-to-end full-stack implementation
- Realistic project structure
- Clean architecture
- Production-friendly patterns
- Easy to extend (JWT, role-based access, pagination, etc.)

## 🗺 Possible Improvements

✔ JWT Authentication  
✔ Role-based access  
✔ Global exception handling  
✔ Pagination  
✔ Unit tests and integration tests  
✔ Swagger docs

## 🧱 Future Enhancements

- Admin dashboard for course management
- Student profile pages
- Notifications and email confirmations
- UI styling and responsive design
