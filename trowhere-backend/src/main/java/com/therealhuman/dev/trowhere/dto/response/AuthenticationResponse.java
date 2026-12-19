package com.therealhuman.dev.trowhere.dto.response;

import lombok.Getter;

public class AuthenticationResponse {
    @Getter 
    private String token;
    @Getter 
    private boolean status;

    public AuthenticationResponse(String token, boolean status) {
        this.token = token;
        this.status = status;
    }
}
