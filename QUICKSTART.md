# EdTech Platform - Quick Start Guide

## Setup Instructions

### 1. Database Setup

Create the MySQL database with the following SQL:

```sql
CREATE DATABASE edtech_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Application Configuration

Edit `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/edtech_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root

# Email Configuration (Optional)
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

### 3. Enable Sample Data Initialization (Optional)

To auto-populate sample test accounts on first run:

1. Open `src/main/java/com/edtech/platform/config/DataInitializer.java`
2. Uncomment the `@Component` annotation above the class declaration
3. Rebuild and run the application

**Sample Test Credentials:**
```
Admin: admin@edtech.com / Admin@123456
Instructor: instructor@edtech.com / Instructor@123456
Student: student@edtech.com / Student@123456
```

### 4. Build & Run

```bash
# Navigate to project directory
cd "e:\SIGMA WD\ed tech plat"

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start at `http://localhost:8080`

## Platform Workflow

### For Admin
1. Login at `http://localhost:8080` with Admin credentials
2. Access `/api/admin/*` endpoints to:
   - View all instructors and students
   - Manage user accounts
   - Lock/unlock suspicious accounts
   - Monitor platform usage

### For Instructor
1. Register or login as Instructor
2. Create courses and add descriptions
3. Upload multimedia content (videos, audio, documents)
4. Create modules with sequential lessons
5. Design MCQ quizzes for each module
6. Monitor student enrollment and progress

### For Student
1. Register or login as Student
2. Browse available courses by category
3. Enroll in desired courses
4. Access course modules and multimedia content
5. Complete MCQ quizzes after each module
6. Track learning progress and quiz scores

## File Upload Configuration

Uploaded files (videos, audio, documents) are stored in:
```
src/main/resources/uploads/
├── videos/
└── audio/
```

Maximum file size: 500MB per file

## API Testing

Use Postman or similar tools to test endpoints:

### Test Login Flow
```bash
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "email": "student@edtech.com",
  "password": "Student@123456",
  "role": "STUDENT"
}
```

Response will include JWT token:
```json
{
  "token": "eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9...",
  "user": {
    "id": 1,
    "email": "student@edtech.com",
    "fullName": "Jane Student",
    "role": "STUDENT"
  },
  "success": true,
  "message": "Login successful!"
}
```

Use token in Authorization header for protected endpoints:
```
Authorization: Bearer eyJhbGciOiJIUzUxMiIsInR5cCI6IkpXVCJ9...
```

## Troubleshooting

### Issue: Maven build fails
**Solution:** Ensure Java 17 JDK is installed
```bash
java -version  # Should show Java 17.x.x
```

### Issue: Database connection refused
**Solution:** Start MySQL service
```bash
# Windows
net start MySQL80

# Or check MySQL is listening on port 3306
```

### Issue: Port 8080 already in use
**Solution:** Run on different port
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

### Issue: Emails not sending
**Solution:** 
1. Enable "Less secure app access" in Gmail settings
2. Use application-specific password
3. Check SMTP configuration in properties file

## Email Configuration Example (Gmail)

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your-email@gmail.com
spring.mail.password=your-16-char-app-password
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required=true
```

## Performance Optimization Tips

1. **Database Indexing**: Indexes are created automatically on primary keys
2. **Lazy Loading**: Relationships use lazy loading to reduce memory usage
3. **Connection Pooling**: Default HikariCP connection pool (10 connections)
4. **JWT Caching**: Token validation reduces database queries
5. **Async Email**: Non-blocking email operations

## Security Reminders

- Always use HTTPS in production
- Change default JWT secret in application.properties
- Keep passwords strong (minimum 8 characters recommended)
- Regularly update dependencies: `mvn clean package dependency:update-properties`
- Use environment variables for sensitive data (email, database password)

## Contact & Support

For issues or questions:
- Email: admin@edtech.com
- Report bugs through platform admin interface

## Version Info

- Spring Boot: 3.2.2
- Java: 17
- MySQL: 8.0+
- Maven: 3.8+

---

Happy Learning! 🎓
