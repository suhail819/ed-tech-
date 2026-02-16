package com.edtech.platform.repository;

import com.edtech.platform.entity.Enrollment;
import com.edtech.platform.entity.User;
import com.edtech.platform.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByStudentAndCourse(User student, Course course);
    
    List<Enrollment> findByStudent(User student);
    
    List<Enrollment> findByCourse(Course course);
}
