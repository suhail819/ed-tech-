package com.edtech.platform.repository;

import com.edtech.platform.entity.ModuleProgress;
import com.edtech.platform.entity.User;
import com.edtech.platform.entity.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface ModuleProgressRepository extends JpaRepository<ModuleProgress, Long> {
    Optional<ModuleProgress> findByStudentAndModule(User student, Module module);
    
    List<ModuleProgress> findByStudent(User student);
    
    List<ModuleProgress> findByModule(Module module);
}
