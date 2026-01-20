package com.sevanta.backend.payload;

import lombok.Data;

@Data
public class LoginResponse {
    private Object user;
    private String access_token;
    private String token_type = "bearer";
    private Long expires_in;
}
