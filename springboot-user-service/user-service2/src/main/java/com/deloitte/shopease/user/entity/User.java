package com.deloitte.shopease.user.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    // role TINYINT in DB → stored as ordinal (0=ADMIN, 1=DEVELOPER, 2=VIEWER)
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "role", columnDefinition = "TINYINT")
    private Role role;

    @Column(name = "email", length = 255, unique = true)
    private String email;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "password", length = 255)
    private String password;

    @Column(name = "profile", length = 255)
    private String profile;
}