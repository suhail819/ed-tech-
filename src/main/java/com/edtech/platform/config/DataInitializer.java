package com.edtech.platform.config;

import com.edtech.platform.entity.User;
import com.edtech.platform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Initialize sample data for testing purposes.
 * Uncomment @Component if you want to auto-run on startup.
 */
//@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create Admin if not exists
        if (!userRepository.existsByEmail("admin@edtech.com")) {
            User admin = User.builder()
                    .email("admin@edtech.com")
                    .password(passwordEncoder.encode("Admin@123456"))
                    .fullName("Admin User")
                    .role(User.UserRole.ADMIN)
                    .isActive(true)
                    .isAccountLocked(false)
                    .phoneNumber("+1-800-ADMIN-01")
                    .bio("Platform Administrator")
                    .failedLoginAttempts(0)
                    .build();
            userRepository.save(admin);
            System.out.println("Admin account created: admin@edtech.com / Admin@123456");
        }

        // Create Sample Instructor if not exists
        if (!userRepository.existsByEmail("instructor@edtech.com")) {
            User instructor = User.builder()
                    .email("instructor@edtech.com")
                    .password(passwordEncoder.encode("Instructor@123456"))
                    .fullName("John Instructor")
                    .role(User.UserRole.INSTRUCTOR)
                    .isActive(true)
                    .isAccountLocked(false)
                    .phoneNumber("+1-555-1001")
                    .bio("Expert Instructor with 5+ years of experience")
                    .failedLoginAttempts(0)
                    .build();
            userRepository.save(instructor);
            System.out.println("Instructor account created: instructor@edtech.com / Instructor@123456");
        }

        // Create Sample Student if not exists
        if (!userRepository.existsByEmail("student@edtech.com")) {
            User student = User.builder()
                    .email("student@edtech.com")
                    .password(passwordEncoder.encode("Student@123456"))
                    .fullName("Jane Student")
                    .role(User.UserRole.STUDENT)
                    .isActive(true)
                    .isAccountLocked(false)
                    .phoneNumber("+1-555-2001")
                    .bio("Passionate learner")
                    .failedLoginAttempts(0)
                    .build();
            userRepository.save(student);
            System.out.println("Student account created: student@edtech.com / Student@123456");
        }
    }
}
