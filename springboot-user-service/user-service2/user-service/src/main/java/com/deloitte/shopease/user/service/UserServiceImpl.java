package com.deloitte.shopease.user.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deloitte.shopease.user.dto.CreateUserRequestDTO;
import com.deloitte.shopease.user.dto.LoginRequestDTO;
import com.deloitte.shopease.user.entity.Role;
import com.deloitte.shopease.user.entity.User;
import com.deloitte.shopease.user.exception.UnAuthorizedAcessException;
import com.deloitte.shopease.user.exception.UserAlreadyExistException;
import com.deloitte.shopease.user.exception.UserNotFoundException;
import com.deloitte.shopease.user.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public User createUser(CreateUserRequestDTO dto) throws UserAlreadyExistException {

		if (getUserByEmail(dto.getEmail()).isPresent()) {
			throw new UserAlreadyExistException("User with email " + dto.getEmail() + " already exists.");
		}
		User newUser = new User();
		newUser.setFirstName(dto.getFirstName());
		newUser.setLastName(dto.getLastName());
		newUser.setEmail(dto.getEmail());
		newUser.setPassword(dto.getPassword());
		newUser.setRole(dto.getRole());
		newUser.setCreatedAt(LocalDateTime.now());
		newUser.setUpdatedAt(LocalDateTime.now());
		newUser = userRepository.save(newUser);

		return userRepository.save(newUser);
	}

	@Override
	public Optional<User> loginUser(LoginRequestDTO loginDTO) throws UserNotFoundException, UnAuthorizedAcessException {
		Optional<User> existingUser = userRepository.findByEmailAndPassword(loginDTO.getEmail(),
				loginDTO.getPassword());
		if (existingUser.isEmpty()) {
			throw new UserNotFoundException("User with email " + loginDTO.getEmail() + " not found.");
		} else if (existingUser.get().getRole() != loginDTO.getRole()) {
			throw new UnAuthorizedAcessException(
					"User with email " + loginDTO.getEmail() + " is not authorized to access this resource.");
		}
		return existingUser;
	}

	@Override
	public Optional<User> getUserByEmail(String email) throws UserNotFoundException {
		return userRepository.findByEmail(email);
	}

	@Override
	public Optional<User> getUserById(Long userId) throws UserNotFoundException {
		return userRepository.findById(userId);
	}

	@Override
	public Optional<User> updateUser(Long userId, CreateUserRequestDTO createUserRequestDTO)
			throws UserNotFoundException {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public void deleteUser(Long userId) throws UserNotFoundException {
		// TODO Auto-generated method stub

	}

	@Override
	public List<User> getAllUsersByRole(Role role) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

}
