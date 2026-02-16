package com.edtech.platform.controller;

import com.edtech.platform.dto.CourseDTO;
import com.edtech.platform.dto.ModuleDTO;
import com.edtech.platform.dto.QuizDTO;
import com.edtech.platform.entity.Enrollment;
import com.edtech.platform.entity.QuizAttempt;
import com.edtech.platform.service.CourseService;
import com.edtech.platform.service.ModuleService;
import com.edtech.platform.service.QuizService;
import com.edtech.platform.service.EnrollmentService;
import com.edtech.platform.service.QuizAttemptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.security.Principal;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*", maxAge = 3600)
@PreAuthorize("hasRole('STUDENT')")
public class StudentController {
    
    @Autowired
    private CourseService courseService;

    @Autowired
    private ModuleService moduleService;

    @Autowired
    private QuizService quizService;

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private QuizAttemptService quizAttemptService;

    @GetMapping("/courses/available")
    public ResponseEntity<List<CourseDTO>> getAvailableCourses() {
        try {
            List<CourseDTO> courses = courseService.getAllPublishedCourses();
            return ResponseEntity.ok(courses);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/courses/by-category/{category}")
    public ResponseEntity<List<CourseDTO>> getCoursesByCategory(@PathVariable String category) {
        try {
            List<CourseDTO> courses = courseService.getCoursesByCategory(category);
            return ResponseEntity.ok(courses);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/course/{courseId}")
    public ResponseEntity<CourseDTO> getCourseDetails(@PathVariable Long courseId) {
        try {
            CourseDTO course = courseService.getCourseById(courseId);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/course/{courseId}/enroll")
    public ResponseEntity<Enrollment> enrollCourse(@PathVariable Long courseId, Principal principal) {
        try {
            Long studentId = 1L; // Placeholder - should get from JWT token
            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            return ResponseEntity.status(HttpStatus.CREATED).body(enrollment);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/my-enrollments")
    public ResponseEntity<List<Enrollment>> getMyEnrollments(Principal principal) {
        try {
            Long studentId = 1L; // Placeholder - should get from JWT token
            List<Enrollment> enrollments = enrollmentService.getStudentEnrollments(studentId);
            return ResponseEntity.ok(enrollments);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/course/{courseId}/modules")
    public ResponseEntity<List<ModuleDTO>> getCourseModules(@PathVariable Long courseId) {
        try {
            List<ModuleDTO> modules = moduleService.getCourseModules(courseId);
            return ResponseEntity.ok(modules);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/module/{moduleId}")
    public ResponseEntity<ModuleDTO> getModuleDetails(@PathVariable Long moduleId) {
        try {
            ModuleDTO module = moduleService.getModuleById(moduleId);
            return ResponseEntity.ok(module);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/module/{moduleId}/quizzes")
    public ResponseEntity<List<QuizDTO>> getModuleQuizzes(@PathVariable Long moduleId) {
        try {
            List<QuizDTO> quizzes = quizService.getModuleQuizzes(moduleId);
            return ResponseEntity.ok(quizzes);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/quiz/{quizId}")
    public ResponseEntity<QuizDTO> getQuizDetails(@PathVariable Long quizId) {
        try {
            QuizDTO quiz = quizService.getQuizById(quizId);
            return ResponseEntity.ok(quiz);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/quiz/{quizId}/submit")
    public ResponseEntity<QuizAttempt> submitQuiz(@PathVariable Long quizId, 
            @RequestBody Map<String, Object> payload, Principal principal) {
        try {
            Long studentId = 1L; // Placeholder - should get from JWT token
            Map<String, String> answers = (Map<String, String>) payload.get("answers");
            Integer durationSeconds = (Integer) payload.get("durationSeconds");
            
            QuizAttempt attempt = quizAttemptService.submitQuizAttempt(studentId, quizId, answers, durationSeconds);
            return ResponseEntity.status(HttpStatus.CREATED).body(attempt);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/my-quiz-attempts")
    public ResponseEntity<List<QuizAttempt>> getMyQuizAttempts(Principal principal) {
        try {
            Long studentId = 1L; // Placeholder - should get from JWT token
            List<QuizAttempt> attempts = quizAttemptService.getStudentQuizAttempts(studentId);
            return ResponseEntity.ok(attempts);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/quiz-attempt/{attemptId}")
    public ResponseEntity<QuizAttempt> getAttemptDetails(@PathVariable Long attemptId) {
        try {
            QuizAttempt attempt = quizAttemptService.getAttemptDetails(attemptId);
            return ResponseEntity.ok(attempt);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/course/{courseId}/unenroll")
    public ResponseEntity<String> unenrollCourse(@PathVariable Long courseId, Principal principal) {
        try {
            Long studentId = 1L; // Placeholder - should get from JWT token
            enrollmentService.unenrollStudent(studentId, courseId);
            return ResponseEntity.ok("Successfully unenrolled from course");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
