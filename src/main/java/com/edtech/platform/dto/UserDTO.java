package com.edtech.platform.dto;

import com.edtech.platform.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDTO {
    private Long id;
    private String email;
    private String fullName;
    private User.UserRole role;
    private Boolean isActive;
    private String phoneNumber;
    private String bio;
    private String profileImage;
}
