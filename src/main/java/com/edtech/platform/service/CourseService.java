package com.edtech.platform.service;

import com.edtech.platform.dto.CourseDTO;
import com.edtech.platform.entity.Course;
import com.edtech.platform.entity.User;
import com.edtech.platform.exception.ResourceNotFoundException;
import com.edtech.platform.repository.CourseRepository;
import com.edtech.platform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {
    
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private UserRepository userRepository;

    public CourseDTO createCourse(Long instructorId, CourseDTO courseDTO) {
        User instructor = userRepository.findById(instructorId)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));

        Course course = Course.builder()
                .title(courseDTO.getTitle())
                .description(courseDTO.getDescription())
                .category(courseDTO.getCategory())
                .instructor(instructor)
                .thumbnailUrl(courseDTO.getThumbnailUrl())
                .isPublished(false)
                .rating(0.0)
                .enrollmentCount(0)
                .build();

        courseRepository.save(course);
        return convertToDTO(course);
    }

    public CourseDTO getCourseById(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return convertToDTO(course);
    }

    public List<CourseDTO> getAllPublishedCourses() {
        return courseRepository.findByIsPublished(true)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CourseDTO> getCoursesByCategory(String category) {
        return courseRepository.findByCategory(category)
                .stream()
                .filter(Course::getIsPublished)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<CourseDTO> getInstructorCourses(Long instructorId) {
        User instructor = userRepository.findById(instructorId)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));
        
        return courseRepository.findByInstructor(instructor)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public CourseDTO updateCourse(Long courseId, CourseDTO courseDTO) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (courseDTO.getTitle() != null) {
            course.setTitle(courseDTO.getTitle());
        }
        if (courseDTO.getDescription() != null) {
            course.setDescription(courseDTO.getDescription());
        }
        if (courseDTO.getCategory() != null) {
            course.setCategory(courseDTO.getCategory());
        }
        if (courseDTO.getThumbnailUrl() != null) {
            course.setThumbnailUrl(courseDTO.getThumbnailUrl());
        }
        if (courseDTO.getIsPublished() != null) {
            course.setIsPublished(courseDTO.getIsPublished());
        }

        courseRepository.save(course);
        return convertToDTO(course);
    }

    public void deleteCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        courseRepository.delete(course);
    }

    private CourseDTO convertToDTO(Course course) {
        return CourseDTO.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .category(course.getCategory())
                .rating(course.getRating())
                .enrollmentCount(course.getEnrollmentCount())
                .thumbnailUrl(course.getThumbnailUrl())
                .isPublished(course.getIsPublished())
                .build();
    }
}
