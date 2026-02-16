package com.edtech.platform.repository;

import com.edtech.platform.entity.Course;
import com.edtech.platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByInstructor(User instructor);
    
    List<Course> findByIsPublished(Boolean isPublished);
    
    List<Course> findByCategory(String category);
}
