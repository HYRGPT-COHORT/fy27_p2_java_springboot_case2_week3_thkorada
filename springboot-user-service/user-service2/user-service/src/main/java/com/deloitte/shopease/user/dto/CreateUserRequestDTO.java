package com.deloitte.shopease.user.dto;

import com.deloitte.shopease.user.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateUserRequestDTO {
	private String firstName;
	private String lastName;
	private String email;
	private String password;
	private Role role;
}
