package com.university.registration.module.auth.controller;

import com.university.registration.module.auth.dto.LoginReponse;
import com.university.registration.module.auth.dto.LoginRequest;
import com.university.registration.security.JwtTokenProvider;
import com.university.registration.security.UserPrincipal;
import io.swagger.v3.oas.models.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import io.swagger.v3.oas.models.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtTokenProvider tokenProvider;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest){
        //1. xac thuc username va password
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );
        //2. neu thanh cong, set thong tin vao Security Context
        SecurityContextHolder.getContext().setAuthentication(authentication);
        //3. tao jwt token
        String jwt = tokenProvider.generateToken(authentication);
        //4. lay role cua user tre ve FE
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        String role  = userPrincipal.getRole();

        return ResponseEntity.ok(new LoginReponse(jwt, "Bearer", role));

    }
}