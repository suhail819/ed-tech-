package com.edtech.platform.repository;

import com.edtech.platform.entity.Quiz;
import com.edtech.platform.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByModule(Module module);
}
