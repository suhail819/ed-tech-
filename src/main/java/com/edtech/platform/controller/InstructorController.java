package com.edtech.platform.controller;

import com.edtech.platform.dto.CourseDTO;
import com.edtech.platform.dto.ModuleDTO;
import com.edtech.platform.dto.QuizDTO;
import com.edtech.platform.dto.QuestionDTO;
import com.edtech.platform.service.CourseService;
import com.edtech.platform.service.ModuleService;
import com.edtech.platform.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.security.Principal;

@RestController
@RequestMapping("/api/instructor")
@CrossOrigin(origins = "*", maxAge = 3600)
@PreAuthorize("hasRole('INSTRUCTOR')")
public class InstructorController {
    
    @Autowired
    private CourseService courseService;

    @Autowired
    private ModuleService moduleService;

    @Autowired
    private QuizService quizService;

    @PostMapping("/course/create")
    public ResponseEntity<CourseDTO> createCourse(@RequestBody CourseDTO courseDTO, Principal principal) {
        try {
            // In a real scenario, get instructor ID from authenticated user
            Long instructorId = 1L; // Placeholder - should get from JWT token
            CourseDTO created = courseService.createCourse(instructorId, courseDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/courses")
    public ResponseEntity<List<CourseDTO>> getInstructorCourses(Principal principal) {
        try {
            Long instructorId = 1L; // Placeholder - should get from JWT token
            List<CourseDTO> courses = courseService.getInstructorCourses(instructorId);
            return ResponseEntity.ok(courses);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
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

    @PutMapping("/course/{courseId}")
    public ResponseEntity<CourseDTO> updateCourse(@PathVariable Long courseId, @RequestBody CourseDTO courseDTO) {
        try {
            CourseDTO updated = courseService.updateCourse(courseId, courseDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/course/{courseId}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long courseId) {
        try {
            courseService.deleteCourse(courseId);
            return ResponseEntity.ok("Course deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping("/course/{courseId}/module")
    public ResponseEntity<ModuleDTO> createModule(@PathVariable Long courseId, @RequestBody ModuleDTO moduleDTO) {
        try {
            ModuleDTO created = moduleService.createModule(courseId, moduleDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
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

    @PutMapping("/module/{moduleId}")
    public ResponseEntity<ModuleDTO> updateModule(@PathVariable Long moduleId, @RequestBody ModuleDTO moduleDTO) {
        try {
            ModuleDTO updated = moduleService.updateModule(moduleId, moduleDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/module/{moduleId}")
    public ResponseEntity<String> deleteModule(@PathVariable Long moduleId) {
        try {
            moduleService.deleteModule(moduleId);
            return ResponseEntity.ok("Module deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping("/module/{moduleId}/quiz")
    public ResponseEntity<QuizDTO> createQuiz(@PathVariable Long moduleId, @RequestBody QuizDTO quizDTO) {
        try {
            QuizDTO created = quizService.createQuiz(moduleId, quizDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PostMapping("/quiz/{quizId}/question")
    public ResponseEntity<String> addQuestion(@PathVariable Long quizId, @RequestBody QuestionDTO questionDTO) {
        try {
            quizService.addQuestion(quizId, questionDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body("Question added successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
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

    @PutMapping("/quiz/{quizId}")
    public ResponseEntity<QuizDTO> updateQuiz(@PathVariable Long quizId, @RequestBody QuizDTO quizDTO) {
        try {
            QuizDTO updated = quizService.updateQuiz(quizId, quizDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/quiz/{quizId}")
    public ResponseEntity<String> deleteQuiz(@PathVariable Long quizId) {
        try {
            quizService.deleteQuiz(quizId);
            return ResponseEntity.ok("Quiz deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
