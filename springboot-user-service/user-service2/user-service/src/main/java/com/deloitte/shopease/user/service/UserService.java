package com.deloitte.shopease.user.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.shopease.user.dto.CreateUserRequestDTO;
import com.deloitte.shopease.user.dto.LoginRequestDTO;
import com.deloitte.shopease.user.entity.Role;
import com.deloitte.shopease.user.entity.User;
import com.deloitte.shopease.user.exception.UnAuthorizedAcessException;
import com.deloitte.shopease.user.exception.UserAlreadyExistException;
import com.deloitte.shopease.user.exception.UserNotFoundException;

public interface UserService {
	
	public User createUser(CreateUserRequestDTO createUserRequestDTO) throws UserAlreadyExistException;

	public  Optional<User> loginUser(LoginRequestDTO loginDTO) throws UserNotFoundException, UnAuthorizedAcessException;

	public Optional<User> getUserByEmail(String email) throws UserNotFoundException;

	public Optional<User> getUserById(Long userId) throws UserNotFoundException;

	public Optional<User> updateUser(Long userId, CreateUserRequestDTO createUserRequestDTO) throws UserNotFoundException;

	public void deleteUser(Long userId) throws UserNotFoundException;

	public List<User> getAllUsersByRole(Role role);

	public List<User> getAllUsers();
	

}
