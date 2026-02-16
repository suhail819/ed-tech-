# EdTech Platform

A comprehensive multi-role Educational Technology platform built with Spring Boot and MySQL, featuring role-based access control for Admins, Instructors, and Students.

## Features

### 1. **Multi-Role Authentication**
- **Admin Account**: Manage the platform, view all users, control access
- **Instructor Account**: Create and manage courses, upload multimedia content, create MCQ questions
- **Student Account**: Enroll in courses, watch videos/audios, complete modules, attempt quizzes

### 2. **Single Login Page with Three Role Options**
- Unified login interface accessible from `http://localhost:8080`
- Separate tabs for Admin, Instructor, and Student login
- Role-specific credential validation

### 3. **Multimedia Support**
- **Video Support**: MP4, WebM, and other video formats
- **Audio Support**: MP3, WAV, and other audio formats
- **Resource Files**: PDF documents, presentations, and other course materials
- Efficient file storage in `src/main/resources/uploads/`

### 4. **MCQ Assessment System**
- Module-based quizzes after each lesson completion
- Multiple-choice questions with 4 options (A, B, C, D)
- Automatic scoring and passing criteria
- Detailed feedback and explanations for answers
- Quiz attempt tracking and history

### 5. **Admin Dashboard Features**
- View all instructors and students with usage statistics
- Account management and locking/unlocking
- Access to platform analytics
- User status monitoring

### 6. **Instructor Dashboard**
- Create and manage multiple courses
- Upload course materials (videos, audios, documents)
- Create modules with sequential content
- Design and manage MCQ quizzes
- Track student progress and completion rates
- Monitor engagement metrics

### 7. **Student Dashboard**
- Browse available published courses by category
- Enroll in courses
- Access course modules with multimedia content
- Progress tracking with percentage completion
- Attempt quizzes with immediate scoring
- View quiz history and detailed results

### 8. **Security Features**
- JWT token-based authentication
- Password encryption with bcrypt
- Account locking after failed login attempts
- Password reset functionality with email verification
- Role-based access control (RBAC)
- CORS support for cross-origin requests

### 9. **Credential Recovery**
- Forgot password feature for all roles
- Email-based password reset with token validation
- 24-hour token expiration for security
- Admin contact information provided for account recovery assistance
- Direct support channel: admin@edtech.com

## Architecture

### Database Schema
- **Users**: Admin, Instructor, Student accounts with roles
- **Courses**: Course information with instructor mapping
- **Modules**: Lesson content with video/audio URLs
- **Quizzes**: MCQ assessments at module level
- **Questions**: Individual quiz questions with options
- **Enrollments**: Student-Course relationships and progress tracking
- **QuizAttempts**: Student quiz submission records
- **PasswordResetTokens**: Secure password reset tokens

### Project Structure
```
src/
├── main/
│   ├── java/com/edtech/platform/
│   │   ├── config/          # Security and Spring configuration
│   │   ├── controller/      # REST API endpoints
│   │   ├── service/         # Business logic
│   │   ├── entity/          # JPA entities
│   │   ├── repository/      # Database access layer
│   │   ├── dto/             # Data transfer objects
│   │   ├── security/        # JWT and security utilities
│   │   ├── exception/       # Custom exceptions
│   │   └── EdTechPlatformApplication.java
│   └── resources/
│       ├── templates/       # HTML login page
│       ├── static/          # CSS, JS, images
│       ├── uploads/         # Multimedia files
│       └── application.properties
└── pom.xml
```

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.2.2
- **Language**: Java 17
- **Build Tool**: Maven
- **Database**: MySQL 8.0
- **Security**: Spring Security + JWT (JJWT 0.12.3)
- **ORM**: Spring Data JPA with Hibernate

### Frontend
- HTML5, CSS3, JavaScript (Vanilla)
- Responsive design with mobile support
- Async/Await for API calls

## API Endpoints

### Authentication (`/api/auth`)
- `POST /register` - User registration
- `POST /login` - User login
- `POST /forgot-password` - Request password reset
- `POST /reset-password` - Reset password with token
- `GET /validate-reset-token/{token}` - Validate reset token
- `GET /user/{id}` - Get user details
- `GET /user/email/{email}` - Get user by email

### Admin (`/api/admin`)
- `GET /instructors` - List all instructors
- `GET /students` - List all students
- `PUT /user/{id}` - Update user information
- `POST /lock-user/{id}` - Lock user account
- `POST /unlock-user/{id}` - Unlock user account
- `GET /contact-info` - Get admin contact details

### Instructor (`/api/instructor`)
- `POST /course/create` - Create new course
- `GET /courses` - Get instructor's courses
- `PUT /course/{courseId}` - Update course
- `DELETE /course/{courseId}` - Delete course
- `POST /course/{courseId}/module` - Add module to course
- `GET /course/{courseId}/modules` - Get course modules
- `PUT /module/{moduleId}` - Update module
- `DELETE /module/{moduleId}` - Delete module
- `POST /module/{moduleId}/quiz` - Create quiz for module
- `POST /quiz/{quizId}/question` - Add question to quiz
- `PUT /quiz/{quizId}` - Update quiz
- `DELETE /quiz/{quizId}` - Delete quiz

### Student (`/api/student`)
- `GET /courses/available` - List published courses
- `GET /courses/by-category/{category}` - Filter courses by category
- `POST /course/{courseId}/enroll` - Enroll in course
- `GET /my-enrollments` - Get student's enrollments
- `GET /course/{courseId}/modules` - Get course modules
- `GET /module/{moduleId}` - Get module details
- `GET /module/{moduleId}/quizzes` - Get module quizzes
- `POST /quiz/{quizId}/submit` - Submit quiz answers
- `GET /my-quiz-attempts` - Get quiz attempt history
- `GET /quiz-attempt/{attemptId}` - Get attempt details
- `POST /course/{courseId}/unenroll` - Unenroll from course

### Public (`/api/courses/public`)
- `GET /` - List published courses
- `GET /{courseId}` - Get course details
- `GET /category/{category}` - Filter by category

## Installation & Setup

### Prerequisites
- Java 17 JDK
- MySQL 8.0 Server
- Maven 3.8+

### Steps

1. **Clone/Download Project**
   ```bash
   cd "e:\SIGMA WD\ed tech plat"
   ```

2. **Create Database**
   ```sql
   CREATE DATABASE edtech_db;
   ```

3. **Configure Database (application.properties)**
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/edtech_db?useSSL=false&serverTimezone=UTC
   spring.datasource.username=root
   spring.datasource.password=root
   ```

4. **Configure Email (application.properties)**
   ```properties
   spring.mail.username=your-email@gmail.com
   spring.mail.password=your-app-password
   ```

5. **Build Project**
   ```bash
   mvn clean install
   ```

6. **Run Application**
   ```bash
   mvn spring-boot:run
   ```

7. **Access Platform**
   - Open browser: `http://localhost:8080`
   - Login with your role credentials

## Default Admin Account Setup

Since the platform requires role-based access, here's how to create the first admin:

1. Register as any user role first
2. Manually update the user role in database:
   ```sql
   UPDATE users SET role = 'ADMIN' WHERE id = 1;
   ```

Alternatively, create admin during first startup by modifying the startup sequence.

## Key Features in Detail

### Smooth Data Flow
- **Optimized Database Queries**: Lazy loading for relationships
- **Caching Strategy**: JWT tokens minimize database hits
- **Async Email**: Non-blocking email operations
- **Connection Pooling**: Efficient database connection management

### Security
- **Password Reset Tokens**: Expire after 24 hours
- **Failed Login Tracking**: Account locks after 5 failed attempts
- **JWT Token Validation**: Automatic token verification on every request
- **CORS Protection**: Configured for specific origins
- **SQL Injection Prevention**: Parameterized queries via JPA

### User Experience
- **Responsive Design**: Mobile-friendly login interface
- **Progress Tracking**: Real-time enrollment progress updates
- **Immediate Feedback**: Quiz results with explanations
- **Email Notifications**: Registration, password reset, and enrollment confirmations

## Troubleshooting

### Database Connection Error
- Verify MySQL is running
- Check credentials in application.properties
- Ensure database `edtech_db` exists

### Email Not Sending
- Enable "Less secure app access" in Gmail settings
- Use application-specific password for Gmail
- Check SMTP configuration in properties file

### Login Fails with "Invalid Role"
- Ensure role is uppercase (ADMIN, INSTRUCTOR, STUDENT)
- Check user's role in database

### Port 8080 Already in Use
```bash
mvn spring-boot:run -Dserver.port=8081
```

## Future Enhancements
- Video streaming optimization with compression
- Real-time progress synchronization
- Advanced analytics dashboard
- Discussion forums per course
- Peer-to-peer assessment
- Mobile application development
- Live instructor sessions
- Certificate generation

## Support
For issues or assistance, contact: **admin@edtech.com**

## License
This project is proprietary and for educational purposes only.
