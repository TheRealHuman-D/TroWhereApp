package com.therealhuman.dev.trowhere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.therealhuman.dev.trowhere.dto.response.AuthenticationResponse;
import com.therealhuman.dev.trowhere.service.UserService;


@Controller
public class AuthenticationController {
    private final UserService userService;

    private final record LoginRecord(String username, String password) {
    }

    public AuthenticationController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public AuthenticationResponse login(@RequestBody LoginRecord loginRecord) {
        // TODO: process POST request

        return null; 
    }

}
