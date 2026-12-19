package com.therealhuman.dev.trowhere.service;

import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.therealhuman.dev.trowhere.dto.request.UserCreateRequest;
import com.therealhuman.dev.trowhere.entity.User;
import com.therealhuman.dev.trowhere.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User checkUserExists(String username) {
        return userRepository.existsByUsername(username);
    }

    public User createUser(UserCreateRequest userCreateRequest) {
        User userExists = userRepository.existsByUsername(userCreateRequest.getUsername());
        if (userExists != null) {
            throw new RuntimeException("User existed.");
        }
        User user = new User();
        user.setFullName(userCreateRequest.getFullName());
        user.setUsername(userCreateRequest.getUsername());
        user.setHashPassword(passwordEncoder.encode(userCreateRequest.getPassword()));
        user.setPhoneNumber(userCreateRequest.getPhoneNumber());
        user.setEmail(userCreateRequest.getEmail());
        return userRepository.save(user);
    }

    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found."));
    }

    public User getUserByUsername(String username) {
        return userRepository.findUserByUsername(username);
    }

}
