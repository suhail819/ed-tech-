package com.edtech.platform.service;

import com.edtech.platform.dto.ModuleDTO;
import com.edtech.platform.entity.Module;
import com.edtech.platform.entity.Course;
import com.edtech.platform.exception.ResourceNotFoundException;
import com.edtech.platform.repository.ModuleRepository;
import com.edtech.platform.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleService {
    
    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private CourseRepository courseRepository;

    public ModuleDTO createModule(Long courseId, ModuleDTO moduleDTO) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Module module = Module.builder()
                .title(moduleDTO.getTitle())
                .description(moduleDTO.getDescription())
                .course(course)
                .sequenceNumber(moduleDTO.getSequenceNumber())
                .videoUrl(moduleDTO.getVideoUrl())
                .audioUrl(moduleDTO.getAudioUrl())
                .resourceUrl(moduleDTO.getResourceUrl())
                .content(moduleDTO.getContent())
                .durationMinutes(moduleDTO.getDurationMinutes())
                .build();

        moduleRepository.save(module);
        return convertToDTO(module);
    }

    public ModuleDTO getModuleById(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        return convertToDTO(module);
    }

    public List<ModuleDTO> getCourseModules(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        return moduleRepository.findByCourseOrderBySequenceNumber(course)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ModuleDTO updateModule(Long moduleId, ModuleDTO moduleDTO) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        if (moduleDTO.getTitle() != null) {
            module.setTitle(moduleDTO.getTitle());
        }
        if (moduleDTO.getDescription() != null) {
            module.setDescription(moduleDTO.getDescription());
        }
        if (moduleDTO.getVideoUrl() != null) {
            module.setVideoUrl(moduleDTO.getVideoUrl());
        }
        if (moduleDTO.getAudioUrl() != null) {
            module.setAudioUrl(moduleDTO.getAudioUrl());
        }
        if (moduleDTO.getResourceUrl() != null) {
            module.setResourceUrl(moduleDTO.getResourceUrl());
        }
        if (moduleDTO.getContent() != null) {
            module.setContent(moduleDTO.getContent());
        }
        if (moduleDTO.getDurationMinutes() != null) {
            module.setDurationMinutes(moduleDTO.getDurationMinutes());
        }

        moduleRepository.save(module);
        return convertToDTO(module);
    }

    public void deleteModule(Long moduleId) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        moduleRepository.delete(module);
    }

    private ModuleDTO convertToDTO(Module module) {
        return ModuleDTO.builder()
                .id(module.getId())
                .title(module.getTitle())
                .description(module.getDescription())
                .sequenceNumber(module.getSequenceNumber())
                .videoUrl(module.getVideoUrl())
                .audioUrl(module.getAudioUrl())
                .resourceUrl(module.getResourceUrl())
                .content(module.getContent())
                .durationMinutes(module.getDurationMinutes())
                .build();
    }
}
