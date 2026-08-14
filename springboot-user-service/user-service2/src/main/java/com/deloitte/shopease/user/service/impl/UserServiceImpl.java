package com.deloitte.shopease.user.service.impl;

import com.deloitte.shopease.user.dto.CreateUserRequestDTO;
import com.deloitte.shopease.user.dto.LoginRequestDTO;
import com.deloitte.shopease.user.dto.UserResponseDTO;
import com.deloitte.shopease.user.entity.Role;
import com.deloitte.shopease.user.entity.User;
import com.deloitte.shopease.user.exception.UnAuthorizedAccessException;
import com.deloitte.shopease.user.exception.UserAlreadyExistException;
import com.deloitte.shopease.user.exception.UserNotFoundException;
import com.deloitte.shopease.user.repository.UserRepository;
import com.deloitte.shopease.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponseDTO registerUser(CreateUserRequestDTO request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistException(
                    "User already exists with email: " + request.getEmail());
        }
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(request.getRole())
                .profile(request.getProfile())
                .build();
        return mapToResponse(userRepository.save(user));
    }

    @Override
    public UserResponseDTO login(LoginRequestDTO request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException(
                        "No account found with email: " + request.getEmail()));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new UnAuthorizedAccessException("Invalid password. Access denied.");
        }
        return mapToResponse(user);
    }

    @Override
    public UserResponseDTO getUserById(Integer id) {
        return mapToResponse(findById(id));
    }

    @Override
    public UserResponseDTO getUserByEmail(String email) {
        return mapToResponse(
                userRepository.findByEmail(email)
                        .orElseThrow(() -> new UserNotFoundException(
                                "User not found with email: " + email))
        );
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public List<UserResponseDTO> getUsersByRole(String role) {
        Role roleEnum = Role.valueOf(role.toUpperCase());
        return userRepository.findByRole(roleEnum)
                .stream().map(this::mapToResponse).toList();
    }

    @Override
    public UserResponseDTO updateUser(Integer id, CreateUserRequestDTO request) {
        User user = findById(id);
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());
        user.setProfile(request.getProfile());
        return mapToResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(Integer id) {
        userRepository.delete(findById(id));
    }

    private User findById(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(
                        "User not found with id: " + id));
    }

    private UserResponseDTO mapToResponse(User user) {
        return UserResponseDTO.builder()
                .userId(user.getUserId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .profile(user.getProfile())
                .build();
    }
}