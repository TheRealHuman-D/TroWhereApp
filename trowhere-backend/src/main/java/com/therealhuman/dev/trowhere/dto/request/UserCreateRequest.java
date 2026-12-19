package com.therealhuman.dev.trowhere.dto.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateRequest {
    
    private String fullName;

    private String username;

    @Size(min = 8, message = "Password length must be at least 8 characters")
    private String password;

    private String email;

    private String phoneNumber;
}
