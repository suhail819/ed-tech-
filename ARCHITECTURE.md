# EdTech Platform - System Architecture & Data Flow

## High-Level Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                       Frontend (Browser)                         │
│  HTML5 + CSS3 + JavaScript (Single-Page Login Interface)        │
└────────────────────┬────────────────────────────────────────────┘
                     │ HTTP/HTTPS Requests with JWT
                     ▼
┌─────────────────────────────────────────────────────────────────┐
│                   Spring Boot Application                        │
│  Port: 8080                                                     │
├─────────────────────────────────────────────────────────────────┤
│                    REST API Layer                               │
│  ┌──────────────┬──────────────┬────────────────────────────┐  │
│  │ AuthController│AdminController│InstructorController   │  │
│  │StudentController│PublicCourseController│WebController │  │
│  └──────────────┴──────────────┴────────────────────────────┘  │
├─────────────────────────────────────────────────────────────────┤
│                  Service Layer (Business Logic)                 │
│  ┌────────────┬─────────────┬──────────────┬────────────────┐  │
│  │AuthService │CourseService│ModuleService │QuizService     │  │
│  │EnrollmentSv│QuizAttemptSv│EmailService  │PasswordResetSv │  │
│  │ModuleProgSv│             │              │                │  │
│  └────────────┴─────────────┴──────────────┴────────────────┘  │
├─────────────────────────────────────────────────────────────────┤
│               Repository Layer (Data Access)                    │
│  ┌────────────┬──────────────┬─────────────┬────────────────┐  │
│  │UserRepo    │CourseRepo    │ModuleRepo   │QuizRepo        │  │
│  │EnrollmentRe│QuestionRepo  │QuizAttemptRe│ModuleProgressRe│  │
│  │PasswordResToken Repo      │             │                │  │
│  └────────────┴──────────────┴─────────────┴────────────────┘  │
├─────────────────────────────────────────────────────────────────┤
│                    Security Layer                               │
│  ┌──────────────────┬──────────────────────────────────────┐   │
│  │  JwtTokenProvider│JwtAuthenticationFilter             │   │
│  │  SecurityConfig  │CustomUserDetailsService            │   │
│  └──────────────────┴──────────────────────────────────────┘   │
└────────┬──────────────────────────────────────────────────────┘
         │ JDBC Connections via Spring Data JPA
         ▼
┌─────────────────────────────────────────────────────────────────┐
│                    MySQL Database (Port 3306)                   │
│                      Database: edtech_db                        │
├─────────────────────────────────────────────────────────────────┤
│ Tables:                                                         │
│ ┌────────┬─────────┬──────────┬─────────┬──────────────────┐  │
│ │Users   │Courses  │Modules   │Quizzes  │Questions         │  │
│ │Enrollmnt│ModuleProgress│QuizAttempt│PasswordResetToken│  │
│ └────────┴─────────┴──────────┴─────────┴──────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
         ▲
         │ SMTP Connection
         │
┌────────┴──────────────────────────────────────────────────────┐
│              Email Service (Gmail SMTP)                       │
│  Async Email Operations for Notifications                    │
└──────────────────────────────────────────────────────────────┘
```

## Request/Response Flow

### 1. User Authentication Flow

```
Client Browser                   Spring Boot Server              Database
      │                                  │                           │
      ├─── Login Request (Email, Pwd) ──▶│                           │
      │    {email, password, role}       │                           │
      │                                  ├─ Validate Credentials ───▶│
      │                                  │    Query users table       │
      │                                  │◀─ User Record             │
      │                                  │                           │
      │                                  ├─ Encrypt & Compare Pwd    │
      │                                  │                           │
      │                                  ├─ Generate JWT Token       │
      │                                  │   (Valid 24 hours)        │
      │                                  │                           │
      │◀──── Auth Response + Token ──────┤                           │
      │    {token, user, success}        │                           │
      │                                  │                           │
      ├─ Store Token in LocalStorage ────┤                           │
      │                                  │                           │
      ├─ Subsequent Requests with Token ─▶                          │
      │  Authorization: Bearer {token}   │                           │
      │                                  ├─ Validate JWT Token       │
      │                                  │                           │
      │                                  ├─ Extract User Info        │
      │                                  │                           │
      │◀──── Access Granted / Resource ──┤                           │
```

### 2. Course Enrollment Flow

```
Student                     Instructor                  Database
   │                             │                          │
   ├─ Browse Courses ────────────▶ API (Get Public Courses) │
   │                             │                          │
   │                             ├─ Query Courses ─────────▶│
   │                             │ WHERE isPublished=true   │
   │                             │◀─ Course List           │
   │                             │                          │
   │◀─ Display Available Courses─┤                          │
   │                             │                          │
   ├─ Click Enroll ──────────────▶ Enroll Endpoint ────────▶│
   │                             │ INSERT into enrollments  │
   │                             │ UPDATE enrollment_count  │
   │                             │◀─ Enrollment Created    │
   │                             │                          │
   │◀─ Enrollment Confirmation ──┤                          │
   │  (Email Sent Async)         ├─ Send Email ──────────┐ │
   │                             │ (Non-blocking)        │ │
   │                             │ To: Student Email     │ │
   │                             │                       │ │
   │                             │                  (Background)
```

### 3. Quiz Submission & Scoring Flow

```
Student         Quiz Service              Database        Instructor
   │                  │                        │                │
   ├─ Load Quiz ─────▶│                        │                │
   │                  ├─ Fetch Questions ─────▶│                │
   │                  │◀─ Questions with ────┤                │
   │◀─ Display Quiz───┤   Options & Correctness               │
   │                  │   (Hidden until submit)                 │
   │                  │                        │                │
   ├─ Answer & Submit─▶ Submit Endpoint        │                │
   │                  │ {answers: {...}}      │                │
   │                  │                        │                │
   │                  ├─ Evaluate Answers     │                │
   │                  │ ├─ Compare with Keys  │                │
   │                  │ ├─ Calculate Score    │                │
   │                  │ └─ Check Pass/Fail    │                │
   │                  │                        │                │
   │                  ├─ Save Attempt ───────▶│                │
   │                  │ INSERT quiz_attempt   │                │
   │                  │◀─ Saved Record       │                │
   │                  │                        │                │
   │◀─ Results Page ──┤                        │                │
   │  Score: 85/100   │                        │                │
   │  Status: PASSED  │                        │                │
   │  Feedback        │                        │                │
   │                  │                        │ (Async) ────── │
   │                  │                        │ Update Student│
   │                  │                        │ Progress      │
```

### 4. Module Progress Tracking

```
Student    Module Progress Service    Database
   │            │                         │
   ├─ Open Mod──▶ Start Module            │
   │             ├─ Create Progress ─────▶│
   │             │ INSERT module_progress │
   │             │◀─ Record Created      │
   │             │                        │
   ├─ Watch Video (30 sec)─ Update ─────▶│
   │             │ watched_duration: 30   │
   │             │◀─ Updated             │
   │             │                        │
   ├─ Complete Module ──▶ Complete ──────▶│
   │             │ is_completed: true     │
   │             │ completed_at: now()    │
   │             │◀─ Module Marked Done  │
   │             │                        │
   │◀─ "Module Complete" ──┤              │
   │  Progress: 20/50      │              │
   │  (Enrollment Progress) │              │
```

## Data Model Relationships

```
User (1) ──────────── (N) Course
    ├─ id              └─ instructor_id
    ├─ email           └─ (Instructor creates courses)
    ├─ role
    └─ password      Course (1) ──────────── (N) Module
                          ├─ id              └─ course_id
                          ├─ title           └─ (Sequential content)
                          └─ category
                                          Module (1) ──────────── (N) Quiz
                                                ├─ id                └─ module_id
                                                ├─ video_url         └─ (After module)
                                                └─ audio_url
                                                              Quiz (1) ──────────── (N) Question
                                                                   ├─ id                └─ quiz_id
                                                                   └─ title             └─ (4 options)

User (1) ──────────── (N) Enrollment
    │                      ├─ student_id (Foreign Key to User)
    │                      ├─ course_id (Foreign Key to Course)
    │                      └─ completion_percentage
    └─ Student
        └─ Takes courses

User (1) ──────────── (N) ModuleProgress
    │                      ├─ student_id
    │                      ├─ module_id
    │                      └─ is_completed

User (1) ──────────── (N) QuizAttempt
    │                      ├─ student_id
    │                      ├─ quiz_id
    │                      ├─ score
    │                      └─ is_passed
    └─ Takes quizzes

User (1) ──────────── (N) PasswordResetToken
         │                      └─ (For credential recovery)
         └─ Forgot password
```

## Data Flow Optimization

### 1. Lazy Loading Pattern
```
Service Layer          Repository           Database
    │                      │                    │
    ├─ Load User ─────────▶│ SELECT user ─────▶│
    │ (with ID only)       │ WHERE id = ?      │
    │                      │◀─ User Object    │
    │                      │ (relationships     │
    │◀─ User loaded        │  NOT loaded yet)  │
    │                      │                   │
    ├─ Access User.courses─▶│ SELECT courses ──▶│
    │ (Triggered once)     │ WHERE instructor_│
    │                      │   id = ?          │
    │                      │◀─ Courses Loaded │
    │◀─ Course list loaded │                   │
```

### 2. JWT Token Validation (Reduces DB Hits)
```
Request with Token          JWT Provider         Database
      │                           │                  │
      ├─ Bearer: {JWT} ──────────▶│                  │
      │                           ├─ Validate Sig    │
      │                           ├─ Check Expiry    │
      │                           │ (No DB call)     │
      │                           │                  │
      │                           ├─ Extract Email   │
      │                           │ from token       │
      │                           │                  │
      │◀─ Token Valid + Email ────┤                  │
      │                           ├─ Load User Details ──────▶│
      │                           │ (Only if needed)  │
      │                           │◀─ User Details   │
      │                           │                  │
      │◀─ Proceed with request ───┤                  │
```

## Performance Optimization Strategies

### 1. Connection Pooling (HikariCP)
- Default pool size: 10 connections
- Max pool size: 20 connections
- Reduces connection establishment overhead

### 2. Caching Strategy
- JWT tokens cached in browser LocalStorage
- Reduces authentication DB queries by ~90%
- Token expiration after 24 hours

### 3. Async Email Operations
```
Email Sending (Non-blocking)
├─ User registers
├─ Controller returns immediately
└─ EmailService.send() runs in background thread
   └─ No delay in user response
```

### 4. Database Indexing
- Auto-created on primary keys (id)
- Manual indexes on frequently queried columns:
  - `users.email` (UNIQUE)
  - `enrollments.student_id, course_id` (UNIQUE)
  - `quiz_attempts.student_id`

## Security Data Flow

```
Password Flow
User Input     SecurityConfig          Encryption
    │                  │                    │
    ├─ Raw Password ──▶│                    │
    │  "MyPass123"     ├─ BCryptPasswordEncoder
    │                  │  .encode() ────────▶│
    │                  │◀─ Encrypted Hash ──┤
    │                  │  "$2a$10$..."      │
    │                  │                    │
    │                  ├─ Store in DB       │
    │                  │ users.password     │
    │                  │   = "$2a$10$..."   │
    │                  │                    │

Login Validation
Input Password      AuthService          Database
    │                    │                   │
    ├─ "MyPass123" ─────▶│                   │
    │                    ├─ Query User ─────▶│
    │                    │◀─ User + Hash ────┤
    │                    │   "$2a$10$..."    │
    │                    │                   │
    │                    ├─ BCrypt.matches() │
    │                    │ ("MyPass123",     │
    │                    │  "$2a$10$...")    │
    │                    │                   │
    │                    ├─ Compare Result   │
    │                    │ TRUE = Success    │
    │                    │                   │
    │◀─ Auth Token ──────┤                   │
```

## Scalability Considerations

### Future Optimization Points
1. **Database Replication**: Read replicas for high traffic
2. **Caching Layer**: Redis for session caching
3. **Load Balancing**: Multiple Spring Boot instances
4. **CDN**: Serve video/audio content from CDN
5. **Message Queue**: RabbitMQ for email notifications
6. **Microservices**: Separate auth, course, and quiz services

---

This architecture ensures:
✅ **Smooth Data Flow**: Optimized queries and lazy loading
✅ **No Lag**: Async operations and connection pooling
✅ **Security**: Encrypted passwords and JWT tokens
✅ **Scalability**: Stateless design for horizontal scaling
✅ **Maintainability**: Clear separation of concerns
