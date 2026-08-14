package com.deloitte.shopease.user.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.shopease.user.entity.Role;
import com.deloitte.shopease.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);

	Optional<User> findByEmailAndPassword(String email, String password);
	
	List<User> findByRole(Role role);

}
