package com.vilt.saraswati.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.UserRegistrationDto;

@FeignClient(name = "userauth-service")
public interface UserAuthClient {

    @PostMapping("/auth/register")
    ResponseEntity<?> register(@RequestBody UserRegistrationDto dto);

    @PostMapping("/auth/login")
    ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto dto);
}
