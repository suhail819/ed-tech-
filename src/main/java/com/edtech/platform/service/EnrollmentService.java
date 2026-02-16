package com.edtech.platform.service;

import com.edtech.platform.entity.Enrollment;
import com.edtech.platform.entity.User;
import com.edtech.platform.entity.Course;
import com.edtech.platform.exception.InvalidCredentialsException;
import com.edtech.platform.exception.ResourceNotFoundException;
import com.edtech.platform.repository.EnrollmentRepository;
import com.edtech.platform.repository.UserRepository;
import com.edtech.platform.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnrollmentService {
    
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private EmailService emailService;

    public Enrollment enrollStudent(Long studentId, Long courseId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (enrollmentRepository.findByStudentAndCourse(student, course).isPresent()) {
            throw new InvalidCredentialsException("Student is already enrolled in this course");
        }

        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .completionPercentage(0.0)
                .isCompleted(false)
                .build();

        course.setEnrollmentCount(course.getEnrollmentCount() + 1);
        courseRepository.save(course);

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        emailService.sendCourseEnrollmentConfirmation(student, course.getTitle());

        return savedEnrollment;
    }

    public List<Enrollment> getStudentEnrollments(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return enrollmentRepository.findByStudent(student);
    }

    public List<Enrollment> getCourseEnrollments(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return enrollmentRepository.findByCourse(course);
    }

    public void unenrollStudent(Long studentId, Long courseId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Enrollment enrollment = enrollmentRepository.findByStudentAndCourse(student, course)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        course.setEnrollmentCount(Math.max(0, course.getEnrollmentCount() - 1));
        courseRepository.save(course);

        enrollmentRepository.delete(enrollment);
    }

    public Enrollment updateEnrollmentProgress(Long enrollmentId, Double completionPercentage) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));

        enrollment.setCompletionPercentage(completionPercentage);
        if (completionPercentage >= 100.0) {
            enrollment.setIsCompleted(true);
            enrollment.setCompletedAt(LocalDateTime.now());
        }

        return enrollmentRepository.save(enrollment);
    }
}
