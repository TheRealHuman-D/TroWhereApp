package com.therealhuman.dev.trowhere.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_name", columnDefinition = "", nullable = false, unique = true)
    private String username;

    @Transient
    private String password;

    @Column(name = "hash_password", columnDefinition = "", nullable = false)
    private String hashPassword;

    @Column(name = "full_name", columnDefinition = "", nullable = true)
    private String fullName;

    @Column(name = "email", columnDefinition = "", nullable = true, unique = true)
    private String email;

    @Column(name = "phone_number", columnDefinition = "", nullable = false)
    private String phoneNumber;
}

