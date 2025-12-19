package com.university.registration.module.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginReponse {
    private String accessToken;
    private String tokenType = "Bearer";
    private String role;
}
