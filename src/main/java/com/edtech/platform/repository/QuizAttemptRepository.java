package com.edtech.platform.repository;

import com.edtech.platform.entity.QuizAttempt;
import com.edtech.platform.entity.User;
import com.edtech.platform.entity.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {
    List<QuizAttempt> findByStudent(User student);
    
    List<QuizAttempt> findByQuiz(Quiz quiz);
    
    List<QuizAttempt> findByStudentAndQuiz(User student, Quiz quiz);
}
