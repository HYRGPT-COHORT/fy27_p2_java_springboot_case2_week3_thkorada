package com.deloitte.shopease.user.dto;

import com.deloitte.shopease.user.entity.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserResponseDTO {
   private User user = new User();
   private String message;
}
