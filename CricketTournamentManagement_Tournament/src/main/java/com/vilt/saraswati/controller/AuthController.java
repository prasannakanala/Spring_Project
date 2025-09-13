package com.vilt.saraswati.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vilt.saraswati.client.UserAuthClient;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.UserRegistrationDto;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserAuthClient userAuthClient;

    @Autowired
    public AuthController(UserAuthClient userAuthClient) {
        this.userAuthClient = userAuthClient;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegistrationDto dto) {
        return userAuthClient.register(dto);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto dto) {
        return userAuthClient.login(dto);
    }
}
