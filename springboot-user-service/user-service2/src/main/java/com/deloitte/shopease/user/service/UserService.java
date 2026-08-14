package com.deloitte.shopease.user.service;

import com.deloitte.shopease.user.dto.CreateUserRequestDTO;
import com.deloitte.shopease.user.dto.LoginRequestDTO;
import com.deloitte.shopease.user.dto.UserResponseDTO;
import java.util.List;

public interface UserService {
    UserResponseDTO registerUser(CreateUserRequestDTO request);
    UserResponseDTO login(LoginRequestDTO request);
    UserResponseDTO getUserById(Integer id);
    UserResponseDTO getUserByEmail(String email);
    List<UserResponseDTO> getAllUsers();
    List<UserResponseDTO> getUsersByRole(String role);
    UserResponseDTO updateUser(Integer id, CreateUserRequestDTO request);
    void deleteUser(Integer id);
}