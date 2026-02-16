-- EdTech Platform - Sample Data Population Script
-- Run this script AFTER application startup to populate test data
-- This creates sample admin, instructors, students, courses, and assessments

-- NOTE: Passwords are hashed with BCrypt in the application
-- For testing, use the provided test credentials below

-- Sample test users (hashed passwords included for reference)
-- These will be created by DataInitializer.java if @Component is uncommented

-- Test Credentials for Manual Login Testing:
-- Admin: admin@edtech.com / Admin@123456
-- Instructor: instructor@edtech.com / Instructor@123456  
-- Student: student@edtech.com / Student@123456

-- ============================================
-- OPTIONAL: Insert Sample Users (if DataInitializer not used)
-- ============================================
-- Uncomment to use if auto-initialization is disabled

/*
INSERT INTO users (email, password, full_name, role, is_active, is_account_locked, 
                   phone_number, bio, failed_login_attempts, created_at, updated_at) VALUES
('admin@edtech.com', 
 '$2a$10$EixZaYVK1fsbw1ZfbX3OzeQN6DYdsGbAM6Ezy1jFv6u5TEA4V1b/q',  -- Admin@123456 hashed
 'Admin User', 'ADMIN', true, false, '+1-800-ADMIN-01', 'Platform Administrator', 0, NOW(), NOW()),

('instructor@edtech.com', 
 '$2a$10$gBvP7UpTU5LmBU3FvGbgLeRO9.NQJBgC6E6VsFO3NzIqGVp6Pxfom',  -- Instructor@123456 hashed
 'John Instructor', 'INSTRUCTOR', true, false, '+1-555-1001', 'Expert Instructor', 0, NOW(), NOW()),

('student@edtech.com', 
 '$2a$10$oHQDL.lTdVxZp0PdEmLgxeVNHVVJUa1BqOa/Xg/mK9Tq3UL5pPkGK',  -- Student@123456 hashed
 'Jane Student', 'STUDENT', true, false, '+1-555-2001', 'Passionate Learner', 0, NOW(), NOW());
*/

-- ============================================
-- Sample Courses (Create by Instructor)
-- ============================================
-- Replace instructor_id with actual ID from users table

/*
INSERT INTO courses (title, description, instructor_id, category, rating, 
                     enrollment_count, is_published, created_at, updated_at) VALUES
('Java Programming Basics',
 'Learn Java from scratch. This comprehensive course covers fundamental programming concepts, object-oriented programming, and best practices.',
 2,  -- instructor_id (Change based on actual ID)
 'Programming',
 4.5,
 0,
 true,
 NOW(),
 NOW()),

('Web Development with Spring Boot',
 'Master Spring Boot framework for building scalable web applications. Learn REST APIs, database integration, and deployment.',
 2,
 'Web Development',
 4.8,
 0,
 true,
 NOW(),
 NOW()),

('Database Design & SQL',
 'Complete guide to database design, normalization, and SQL queries. Perfect for beginners and experienced developers.',
 2,
 'Database',
 4.6,
 0,
 true,
 NOW(),
 NOW());
*/

-- ============================================
-- Sample Modules (Add to Courses)
-- ============================================
-- Replace course_id with actual ID from courses table

/*
INSERT INTO modules (title, description, course_id, sequence_number, 
                    content, duration_minutes, created_at, updated_at) VALUES
('Introduction to Java',
 'Learn the basics of Java programming language',
 1,  -- course_id (Change based on actual ID)
 1,
 'Java is a high-level, class-based, object-oriented programming language...',
 45,
 NOW(),
 NOW()),

('Object-Oriented Programming',
 'Understanding classes, objects, inheritance, and polymorphism',
 1,
 2,
 'OOP is a programming paradigm that uses objects and classes...',
 60,
 NOW(),
 NOW()),

('Exception Handling',
 'Learn how to handle errors and exceptions gracefully',
 1,
 3,
 'Exception handling is a crucial part of robust Java applications...',
 30,
 NOW(),
 NOW()),

('Spring Boot Fundamentals',
 'Getting started with Spring Boot framework',
 2,
 1,
 'Spring Boot makes it easy to create stand-alone, production-grade Spring based Applications...',
 50,
 NOW(),
 NOW()),

('Building REST APIs',
 'Create RESTful web services with Spring Boot',
 2,
 2,
 'REST (Representational State Transfer) is an architectural style for designing networked applications...',
 60,
 NOW(),
 NOW());
*/

-- ============================================
-- Sample Quizzes (Add to Modules)
-- ============================================
-- Replace module_id with actual ID from modules table

/*
INSERT INTO quizzes (title, description, module_id, total_questions, 
                    passing_score, is_active, created_at, updated_at) VALUES
('Java Basics Quiz',
 'Test your knowledge on Java fundamentals',
 1,  -- module_id (Change based on actual ID)
 5,
 70,
 true,
 NOW(),
 NOW()),

('OOP Concepts Quiz',
 'Assess your understanding of object-oriented programming',
 2,
 8,
 70,
 true,
 NOW(),
 NOW()),

('Exception Handling Quiz',
 'Test your exception handling knowledge',
 3,
 5,
 75,
 true,
 NOW(),
 NOW());
*/

-- ============================================
-- Sample Questions (Add to Quizzes)
-- ============================================
-- Replace quiz_id with actual ID from quizzes table

/*
INSERT INTO questions (quiz_id, question_text, option_a, option_b, option_c, option_d,
                       correct_answer, explanation, sequence_number, created_at, updated_at) VALUES

-- Quiz 1: Java Basics Questions
(1, 
 'What is the output of System.out.println(5 + 3 + "Java");?',
 '8Java',
 '5 + 3 + Java',
 '53Java',
 '5+3Java',
 'A',
 'In Java, the + operator performs addition for numbers, but when a string is concatenated, it performs string concatenation. So 5 + 3 = 8, then 8 + "Java" = "8Java"',
 1,
 NOW(),
 NOW()),

(1,
 'Which of the following is NOT a primitive data type in Java?',
 'int',
 'String',
 'double',
 'boolean',
 'B',
 'String is a class in Java, not a primitive data type. Primitive data types include int, float, double, boolean, char, byte, short, and long.',
 2,
 NOW(),
 NOW()),

(1,
 'What is the default value of an instance variable of type int in Java?',
 '0',
 'null',
 'undefined',
 '-1',
 'A',
 'The default value of an int variable in a class is 0. For reference types, the default is null.',
 3,
 NOW(),
 NOW()),

(1,
 'Which keyword is used to create a class in Java?',
 'class',
 'Class',
 'CLASS',
 'Cls',
 'A',
 'The keyword "class" (lowercase) is used to define a class in Java.',
 4,
 NOW(),
 NOW()),

(1,
 'What does the "new" keyword do in Java?',
 'Creates a new variable',
 'Allocates memory and creates an instance of a class',
 'Declares a new method',
 'Imports a new package',
 'B',
 'The "new" keyword is used to allocate memory and create an instance (object) of a class.',
 5,
 NOW(),
 NOW()),

-- Quiz 2: OOP Concepts Questions  
(2,
 'What is inheritance in OOP?',
 'A mechanism to reuse code from one class in another',
 'A way to hide data',
 'A method to encrypt data',
 'A type of loop',
 'A',
 'Inheritance is a mechanism where a new class (child) inherits properties and methods from an existing class (parent).',
 1,
 NOW(),
 NOW()),

(2,
 'What is polymorphism?',
 'Many forms',
 'Single method',
 'Multiple inheritance',
 'Object creation',
 'A',
 'Polymorphism means "many forms". It allows objects to take multiple forms and methods to behave differently based on the object.',
 2,
 NOW(),
 NOW()),

(2,
 'What is encapsulation?',
 'Hiding internal details and providing a controlled interface',
 'Creating new classes',
 'Extending classes',
 'Implementing interfaces',
 'A',
 'Encapsulation is the bundling of data (variables) and methods (functions) within a single unit (class), with restricted access to the internal details.',
 3,
 NOW(),
 NOW());
*/

-- ============================================
-- Sample Enrollments (Student enrolls in Courses)
-- ============================================
-- Replace student_id and course_id with actual IDs

/*
INSERT INTO enrollments (student_id, course_id, completion_percentage, is_completed, enrolled_at) VALUES
(3, 1, 0.0, false, NOW()),    -- Student enrolls in Java Programming
(3, 2, 0.0, false, NOW());    -- Student enrolls in Spring Boot
*/

-- ============================================
-- Sample Module Progress (Track student progress)
-- ============================================
-- Replace student_id and module_id with actual IDs

/*
INSERT INTO module_progress (student_id, module_id, is_completed, 
                            watched_duration_seconds, started_at) VALUES
(3, 1, false, 1200, NOW()),   -- Watched 20 minutes of Introduction to Java
(3, 2, false, 0, NOW());      -- Started OOP module but not watched yet
*/

-- ============================================
-- IMPORTANT NOTES
-- ============================================
-- 1. Replace all IDs (instructor_id, course_id, module_id, quiz_id, student_id) 
--    with actual IDs from your database
--
-- 2. You can get actual IDs by running:
--    SELECT id, email FROM users;
--    SELECT id, title FROM courses;
--    SELECT id, title FROM modules;
--    SELECT id, title FROM quizzes;
--
-- 3. To generate BCrypt passwords, you can:
--    - Use online BCrypt generator: https://www.bcryptcalculator.com/
--    - Or let DataInitializer create sample users automatically
--
-- 4. Video/Audio URLs should point to actual files or streaming URLs
--    Example: https://example.com/videos/java-intro.mp4
--
-- 5. Thumbnail URLs are image paths
--    Example: https://example.com/images/java-course.jpg
--
-- 6. Course categories should match your business logic
--    Common categories: Programming, Web Development, Mobile, Database, etc.

-- ============================================
-- Quick Test Procedure
-- ============================================
-- 1. Start application: mvn spring-boot:run
-- 2. Application will auto-create tables and sample users
-- 3. Login with test credentials in web browser
-- 4. Create courses as Instructor
-- 5. Add modules, quizzes, and questions
-- 6. Enroll as Student and take quizzes
-- 7. View progress as Admin

-- This SQL script provides optional manual data insertion
-- The DataInitializer.java automatically creates test users on first run
