package com.therealhuman.dev.trowhere.controller;

import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.therealhuman.dev.trowhere.dto.request.UserCreateRequest;
import com.therealhuman.dev.trowhere.dto.response.ApiResponse;
import com.therealhuman.dev.trowhere.entity.User;
import com.therealhuman.dev.trowhere.service.UserService;
import jakarta.validation.Valid;

@CrossOrigin(origins = "http://localhost:5173")
@RestController()
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/")
    public ApiResponse<List<User>> getAllUser() {
        List<User> users = userService.getAllUser();
        ApiResponse<List<User>> response = new ApiResponse<>();
        response.setCode(200);
        response.setData(users);
        return response;
    }

    @PostMapping("/register")
    public ApiResponse<User> register(@RequestBody @Valid UserCreateRequest userCreateRequest) {
        User user = userService.createUser(userCreateRequest);
        ApiResponse<User> response = new ApiResponse<>();
        response.setCode(200);
        response.setData(user);
        return response;
    }
}
