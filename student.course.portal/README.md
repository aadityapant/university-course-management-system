## Frontend Behaviour Highlights

### Uses ReactiveFormsModule:

For example, registerForm.get('name')?.touched && registerForm.get('name')?.invalid
is used to show validation messages only when a field has been touched and is invalid.

### Uses the safe navigation operator ?. in templates:

Example:

```html
{{ course.creditHours ?? '-' }}
```

This prevents errors if course.creditHours is null or undefined and shows a fallback.

### Uses button state binding:

Example:

```html
<button
  class="primary-btn"
  [disabled]="confirming"
  (click)="onConfirmEnrollment()"
>
  {{ confirming ? 'Confirming...' : 'Confirm Enrollment' }}
</button>
```

### Entities

1. Account

2. Course

3. User

4. Enrollment

### Repositories

1. AccountRepository

2. CourseRepository

3. EnrollmentRepository

4. UserRepository

### Services

1. AccountService

2. CourseService

3. EnrollmentService

4. UserService

### DTO

**Auth:**

```
   a. LoginRequest
   b. LoginResponse
```

**Course**

```
   a. CourseResponse
```

**Enrolment**

```
   a. BulkEnolmentRequest
   b. BulkEnrolmentResult
   c. DeleteEnrolment
   d. DeleteEnrolment
   e. FailedCourse
   f. ListEnrolledCoursesResponse
```

**User**

```
   a. UserCreateRequest
   b. UserGetRequest
   c. UserResponse
   d. UserUpdateRequest
```

### Controller

```
1. AuthController

2. CourseController

3. EnrollmentController

4. UserController
```

## Security

The application includes a SecurityConfig using

```java
@EnableWebSecurity
@Configuration
```

Security uses a basic configuration for development:

```java
csrf().disable()
```

all requests are currently allowed

ready for JWT setup later

## Installation and Setup

### Step 1 : Clone the repository

```powershell
   git clone https://github.com/your-username/student-course-portal-backend.git
   cd student-course-portal-backend
```

### Step 2 : Configure database (application.properties)

Set your DB credentials:

```xml
spring.datasource.url=jdbc:mysql://localhost:3306/portal_db
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Step 3 : Build and run

```powershell
mvn clean install
mvn spring-boot:run
```

Server runs by default on:

```html
http://localhost:8080
```

## DTO Examples

Example Course Response:

```java
{
"courseCode": "CSE101",
"name": "Intro to Programming",
"creditHours": 3,
"institute": "ASU"
}
```

## Entities Example

```java
@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Integer creditHours;

    @ManyToOne
    private Account account;
}
```

## How Spring Boot Works (Quick)

- Uses IoC container

- Automatically manages object lifecycle

- Beans are injected via @Autowired

- Repositories are created dynamically by Spring Data

- Controllers expose REST endpoints

- DTO layer shapes response data

- JPA handles database persistence

## Related Repository

**Frontend (Angular)**: Student Course Portal Frontend Repo

## Contact

If you have questions or suggestions, please feel free to open an Issue or pull request.
