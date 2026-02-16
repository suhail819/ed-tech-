package com.edtech.platform.controller;

import com.edtech.platform.dto.UserDTO;
import com.edtech.platform.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*", maxAge = 3600)
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    
    @Autowired
    private AuthService authService;

    @GetMapping("/instructors")
    public ResponseEntity<List<UserDTO>> getAllInstructors() {
        try {
            List<UserDTO> instructors = authService.getAllInstructors();
            return ResponseEntity.ok(instructors);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/students")
    public ResponseEntity<List<UserDTO>> getAllStudents() {
        try {
            List<UserDTO> students = authService.getAllStudents();
            return ResponseEntity.ok(students);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PutMapping("/user/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        try {
            UserDTO updated = authService.updateUser(id, userDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping("/lock-user/{id}")
    public ResponseEntity<String> lockUserAccount(@PathVariable Long id, @RequestParam String reason) {
        try {
            authService.lockUserAccount(id, reason);
            return ResponseEntity.ok("User account locked successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PostMapping("/unlock-user/{id}")
    public ResponseEntity<String> unlockUserAccount(@PathVariable Long id) {
        try {
            authService.unlockUserAccount(id);
            return ResponseEntity.ok("User account unlocked successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/contact-info")
    public ResponseEntity<String> getAdminContactInfo() {
        return ResponseEntity.ok("Admin Contact: admin@edtech.com | Support: support@edtech.com");
    }
}
