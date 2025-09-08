package com.vilt.saraswati.controller;


import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vilt.saraswati.config.JwtUtil;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.model.User;
import com.vilt.saraswati.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired 
    private UserService userService;
    
    @Autowired
    private AuthenticationManager authenticationManager;
	
    @Autowired
    private JwtUtil jwtUtil;
    
	// not protected
		@GetMapping
		public ResponseEntity<String> welcome() {
			return new ResponseEntity<String>("Welcome to Auth Users", HttpStatus.OK);
		}

		@PostMapping("/register")
	    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationDto user) {
	        User regUser = userService.registerUser(user);
	        	Map<String, Object> response = new HashMap<>();
			    response.put("message", "Registration successful");
			    response.put("username", regUser.getUsername());
			    response.put("role", regUser.getRole());
			    response.put("Id", regUser.getId());
			    response.put("To Login", "/auth/login");
			    return ResponseEntity.status(HttpStatus.CREATED).body(response);

	    }

		@PostMapping("/login")
		public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto dto) {
		    LoginResponseDto response = userService.loginUser(dto);
		    return ResponseEntity.ok(response);
		}
//
//    @PostMapping("/logout")
//    public ResponseEntity<String> logout(@RequestHeader("Authorization") String token) {
//        userService.logout(token);
//        return ResponseEntity.ok("Logged out");
//    }
//
//    @PostMapping("/refresh")
//    public ResponseEntity<AuthResponseDto> refreshToken(@RequestBody String refreshToken) {
//        return ResponseEntity.ok(userService.refreshToken(refreshToken));
//    }
//
//    @GetMapping("/me")
//    public ResponseEntity<UserDto> getCurrentUser(Authentication authentication) {
//        return ResponseEntity.ok(userService.getCurrentUser(authentication));
//    }
}

