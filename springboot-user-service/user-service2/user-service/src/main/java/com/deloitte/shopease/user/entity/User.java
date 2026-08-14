package com.deloitte.shopease.user.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "my_seq_gen")
	@SequenceGenerator(name = "my_seq_gen", sequenceName = "user_id_sequence", initialValue = 1001, allocationSize = 1)
	private Long userId;
	private String firstName;
	private String lastName;
	private String email;
	private String password;
	private Role role;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
