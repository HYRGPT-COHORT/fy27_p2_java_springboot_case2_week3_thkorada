package com.deloitte.shopease.user.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.shopease.user.dto.CreateUserRequestDTO;
import com.deloitte.shopease.user.dto.LoginRequestDTO;
import com.deloitte.shopease.user.dto.UserResponseDTO;
import com.deloitte.shopease.user.entity.User;
import com.deloitte.shopease.user.exception.UnAuthorizedAcessException;
import com.deloitte.shopease.user.exception.UserAlreadyExistException;
import com.deloitte.shopease.user.exception.UserNotFoundException;
import com.deloitte.shopease.user.service.UserService;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

	@Autowired
	private UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping()
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	@PostMapping()
	public ResponseEntity<UserResponseDTO> createUser(@RequestBody CreateUserRequestDTO user) {
		UserResponseDTO response = new UserResponseDTO();

		try {
			User savedUser = userService.createUser(user);
			response.getUser().setUserId(savedUser.getUserId());
			response.getUser().setFirstName(savedUser.getFirstName());
			response.getUser().setLastName(savedUser.getLastName());
			response.getUser().setEmail(savedUser.getEmail());
			response.getUser().setPassword(savedUser.getPassword());
			response.getUser().setRole(savedUser.getRole());
			response.getUser().setCreatedAt(savedUser.getCreatedAt());
			response.getUser().setUpdatedAt(savedUser.getUpdatedAt());
		} catch (UserAlreadyExistException e) {
			response.setMessage(e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.CONFLICT);
		}
		response.setMessage("User created successfully");
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@PostMapping("/login")
	public ResponseEntity<UserResponseDTO> loginUser(@RequestBody LoginRequestDTO loginDTO) {
		UserResponseDTO response = new UserResponseDTO();
		try {
			Optional<User> loggedInUser = userService.loginUser(loginDTO);
			User user = loggedInUser.get();
			response.getUser().setUserId(user.getUserId());
			response.getUser().setFirstName(user.getFirstName());
			response.getUser().setLastName(user.getLastName());
			response.getUser().setEmail(user.getEmail());
			response.getUser().setRole(user.getRole());
			response.getUser().setPassword(user.getPassword());
			response.getUser().setCreatedAt(user.getCreatedAt());
			response.getUser().setUpdatedAt(user.getUpdatedAt());

		} catch (UserNotFoundException e) {
			response.setMessage(e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
		} catch (UnAuthorizedAcessException e) {
			response.setMessage(e.getMessage());
			return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
		}
		response.setMessage("Login successful");
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}
