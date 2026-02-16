package com.edtech.platform.service;

import com.edtech.platform.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    
    @Autowired
    private JavaMailSender mailSender;

    @Async
    public void sendPasswordResetEmail(User user, String resetToken) {
        String resetLink = "http://localhost:8080/api/auth/reset-password?token=" + resetToken;
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Password Reset Request - EdTech Platform");
        message.setText("Dear " + user.getFullName() + ",\n\n" +
                "You have requested to reset your password. Click the link below to proceed:\n" +
                resetLink + "\n\n" +
                "This link will expire in 24 hours.\n\n" +
                "If you did not request this, please ignore this email.\n\n" +
                "If you need further assistance, contact us at admin@edtech.com\n\n" +
                "Best regards,\n" +
                "EdTech Platform Admin");
        
        try {
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send password reset email: " + e.getMessage());
        }
    }

    @Async
    public void sendPasswordResetConfirmationEmail(User user) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Password Reset Successful - EdTech Platform");
        message.setText("Dear " + user.getFullName() + ",\n\n" +
                "Your password has been successfully reset.\n\n" +
                "You can now login with your new password.\n\n" +
                "If you did not initiate this change, please contact admin@edtech.com immediately.\n\n" +
                "Best regards,\n" +
                "EdTech Platform Admin");
        
        try {
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send confirmation email: " + e.getMessage());
        }
    }

    @Async
    public void sendAccountLockedEmail(User user, String reason) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Account Locked - EdTech Platform");
        message.setText("Dear " + user.getFullName() + ",\n\n" +
                "Your account has been locked due to: " + reason + "\n\n" +
                "Please contact admin@edtech.com for assistance in unlocking your account.\n\n" +
                "Best regards,\n" +
                "EdTech Platform Admin");
        
        try {
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send account locked email: " + e.getMessage());
        }
    }

    @Async
    public void sendAccountUnlockedEmail(User user) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Account Unlocked - EdTech Platform");
        message.setText("Dear " + user.getFullName() + ",\n\n" +
                "Your account has been unlocked. You can now login again.\n\n" +
                "Best regards,\n" +
                "EdTech Platform Admin");
        
        try {
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send account unlocked email: " + e.getMessage());
        }
    }

    @Async
    public void sendCourseEnrollmentConfirmation(User student, String courseName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(student.getEmail());
        message.setSubject("Course Enrollment Confirmation - EdTech Platform");
        message.setText("Dear " + student.getFullName() + ",\n\n" +
                "You have successfully enrolled in the course: " + courseName + "\n\n" +
                "You can now access the course materials and start learning.\n\n" +
                "Best regards,\n" +
                "EdTech Platform");
        
        try {
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Failed to send enrollment confirmation email: " + e.getMessage());
        }
    }
}
