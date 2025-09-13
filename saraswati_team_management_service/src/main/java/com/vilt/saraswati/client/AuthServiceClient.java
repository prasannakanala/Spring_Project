package com.vilt.saraswati.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.vilt.saraswati.dto.*;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;

@FeignClient(name = "userauth-service") 
// Ideally use service discovery (e.g., Eureka) instead of hardcoded URL
public interface AuthServiceClient {

	@PostMapping("/auth/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationDto user);

	@PostMapping("/auth/login")
	public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto dto);
}

