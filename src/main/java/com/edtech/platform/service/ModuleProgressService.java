package com.edtech.platform.service;

import com.edtech.platform.entity.ModuleProgress;
import com.edtech.platform.entity.User;
import com.edtech.platform.entity.Module;
import com.edtech.platform.exception.ResourceNotFoundException;
import com.edtech.platform.repository.ModuleProgressRepository;
import com.edtech.platform.repository.UserRepository;
import com.edtech.platform.repository.ModuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ModuleProgressService {
    
    @Autowired
    private ModuleProgressRepository moduleProgressRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    public ModuleProgress startModule(Long studentId, Long moduleId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        ModuleProgress existingProgress = moduleProgressRepository.findByStudentAndModule(student, module)
                .orElse(null);

        if (existingProgress != null) {
            return existingProgress;
        }

        ModuleProgress progress = ModuleProgress.builder()
                .student(student)
                .module(module)
                .isCompleted(false)
                .watchedDurationSeconds(0)
                .build();

        return moduleProgressRepository.save(progress);
    }

    public ModuleProgress updateProgress(Long studentId, Long moduleId, Integer watchedDurationSeconds) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        ModuleProgress progress = moduleProgressRepository.findByStudentAndModule(student, module)
                .orElse(startModule(studentId, moduleId));

        progress.setWatchedDurationSeconds(watchedDurationSeconds);

        return moduleProgressRepository.save(progress);
    }

    public ModuleProgress completeModule(Long studentId, Long moduleId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        ModuleProgress progress = moduleProgressRepository.findByStudentAndModule(student, module)
                .orElse(startModule(studentId, moduleId));

        progress.setIsCompleted(true);
        progress.setCompletedAt(LocalDateTime.now());

        return moduleProgressRepository.save(progress);
    }

    public List<ModuleProgress> getStudentProgress(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return moduleProgressRepository.findByStudent(student);
    }

    public ModuleProgress getModuleProgress(Long studentId, Long moduleId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        return moduleProgressRepository.findByStudentAndModule(student, module)
                .orElseThrow(() -> new ResourceNotFoundException("Progress record not found"));
    }
}
