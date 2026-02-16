package com.edtech.platform.service;

import com.edtech.platform.dto.UserDTO;
import com.edtech.platform.dto.LoginRequest;
import com.edtech.platform.dto.RegisterRequest;
import com.edtech.platform.dto.AuthResponse;
import com.edtech.platform.entity.User;
import com.edtech.platform.exception.InvalidCredentialsException;
import com.edtech.platform.exception.ResourceNotFoundException;
import com.edtech.platform.repository.UserRepository;
import com.edtech.platform.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private EmailService emailService;

    public AuthResponse register(RegisterRequest request) {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new InvalidCredentialsException("Passwords do not match");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new InvalidCredentialsException("Email already registered");
        }

        User.UserRole role = User.UserRole.valueOf(request.getRole().toUpperCase());

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .fullName(request.getFullName())
                .role(role)
                .phoneNumber(request.getPhoneNumber())
                .isActive(true)
                .isAccountLocked(false)
                .failedLoginAttempts(0)
                .build();

        userRepository.save(user);

        String token = jwtTokenProvider.generateTokenFromUsername(user.getEmail(), role.toString());
        UserDTO userDTO = convertToDTO(user);

        return AuthResponse.builder()
                .token(token)
                .user(userDTO)
                .message("Registration successful!")
                .success(true)
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        if (!user.getRole().toString().equalsIgnoreCase(request.getRole())) {
            throw new InvalidCredentialsException("Invalid role for this account");
        }

        if (!user.getIsActive()) {
            throw new InvalidCredentialsException("Account is inactive");
        }

        if (user.getIsAccountLocked()) {
            throw new InvalidCredentialsException("Account is locked. Contact admin at admin@edtech.com");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            user.setFailedLoginAttempts(user.getFailedLoginAttempts() + 1);
            if (user.getFailedLoginAttempts() >= 5) {
                user.setIsAccountLocked(true);
            }
            userRepository.save(user);
            throw new InvalidCredentialsException("Invalid email or password");
        }

        user.setFailedLoginAttempts(0);
        user.setLastLogin(LocalDateTime.now());
        userRepository.save(user);

        String token = jwtTokenProvider.generateTokenFromUsername(user.getEmail(), user.getRole().toString());
        UserDTO userDTO = convertToDTO(user);

        return AuthResponse.builder()
                .token(token)
                .user(userDTO)
                .message("Login successful!")
                .success(true)
                .build();
    }

    public UserDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return convertToDTO(user);
    }

    public UserDTO getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        return convertToDTO(user);
    }

    public List<UserDTO> getAllInstructors() {
        return userRepository.findByRole(User.UserRole.INSTRUCTOR)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public List<UserDTO> getAllStudents() {
        return userRepository.findByRole(User.UserRole.STUDENT)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public UserDTO updateUser(Long id, UserDTO userDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (userDTO.getFullName() != null) {
            user.setFullName(userDTO.getFullName());
        }
        if (userDTO.getPhoneNumber() != null) {
            user.setPhoneNumber(userDTO.getPhoneNumber());
        }
        if (userDTO.getBio() != null) {
            user.setBio(userDTO.getBio());
        }
        if (userDTO.getProfileImage() != null) {
            user.setProfileImage(userDTO.getProfileImage());
        }

        userRepository.save(user);
        return convertToDTO(user);
    }

    public void lockUserAccount(Long id, String reason) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        user.setIsAccountLocked(true);
        userRepository.save(user);
        emailService.sendAccountLockedEmail(user, reason);
    }

    public void unlockUserAccount(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        user.setIsAccountLocked(false);
        user.setFailedLoginAttempts(0);
        userRepository.save(user);
        emailService.sendAccountUnlockedEmail(user);
    }

    private UserDTO convertToDTO(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .role(user.getRole())
                .isActive(user.getIsActive())
                .phoneNumber(user.getPhoneNumber())
                .bio(user.getBio())
                .profileImage(user.getProfileImage())
                .build();
    }
}
