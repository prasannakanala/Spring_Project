package com.vilt.saraswati.controller;


import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vilt.saraswati.config.JwtUtil;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.model.User;
import com.vilt.saraswati.service.UserService;

import jakarta.validation.Valid;

@RestController
//@RequestMapping("/auth")
public class AuthController {

    @Autowired 
    private UserService userService;
    
    @Autowired
    private AuthenticationManager authenticationManager;
	
    @Autowired
    private JwtUtil jwtUtil;
    
//	// not protected
    @GetMapping("/auth")
	public ResponseEntity<?> showView()
	{
		
		HashMap<String, String> endpoints = new LinkedHashMap<>();
		endpoints.put("Welcome To Cricket Tournament Management", "");
		endpoints.put("Register", "/auth/register");
        endpoints.put("Login", "/auth/login");
        
        return new ResponseEntity<>(endpoints,HttpStatus.OK);
        
	}

		//permit all not protected
		@PostMapping("/auth/register")
	    public ResponseEntity<?> registerUser(@Valid @RequestBody UserRegistrationDto user) {
	        User regUser = userService.registerUser(user);
	        	Map<String, Object> response = new LinkedHashMap<>();
			    response.put("message", "Registration successful");
			    response.put("Id", regUser.getId());
			    response.put("username", regUser.getUsername());
			    response.put("role", regUser.getRole());
			    response.put("To Login", "/auth/login");
			    return ResponseEntity.status(HttpStatus.CREATED).body(response);

	    }

		@PostMapping("/auth/login")
		public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto dto) {
		    LoginResponseDto response = userService.loginUser(dto);
		    return ResponseEntity.ok(response);
		}
		
		 @GetMapping("/auth/users/profile")
		    public ResponseEntity<?> getCurrentUser(@RequestHeader("Authorization") String token){
		    	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		    	return ResponseEntity.ok(userService.getCurrentUser(authentication));
		    }

}

