package com.deloitte.shopease.user.dto;

import com.deloitte.shopease.user.entity.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponseDTO {
    private Integer userId;
    private String name;
    private String email;
    private Role role;
    private String profile;
    // password intentionally excluded ✅
}