package com.vilt.saraswati.service;

import java.time.LocalDateTime;

import java.util.*;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.vilt.saraswati.config.UserPrinciple;
import com.vilt.saraswati.dto.AuthResponseDto;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.UpdateUserDto;
import com.vilt.saraswati.dto.UserDto;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.model.AuthToken;
import com.vilt.saraswati.model.Role;
import com.vilt.saraswati.model.User;
import com.vilt.saraswati.repository.AuthTokenRepository;
import com.vilt.saraswati.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	    User user = userRepository.findByUsername(username)
	            .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
	    
	    return UserPrinciple.build(user);	
	}


	@Override
	public ResponseEntity<?> registerUser(UserRegistrationDto dto) {
	    if (dto.getRole().equalsIgnoreCase("admin")) {
	        return ResponseEntity.badRequest().body("Admin registration not allowed via API");
	    }

	    if (userRepository.existsByUsername(dto.getUsername()) || userRepository.existsByEmail(dto.getEmail())) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body("Username or email already exists");
	    }
	    
	    Role roleEnum;
	    try {
	        roleEnum = Role.valueOf(dto.getRole().toUpperCase());
	    } catch (IllegalArgumentException e) {
	        return ResponseEntity.badRequest().body("Invalid role: must be player or organiser");
	    }

	    User user = new User();
	    user.setUsername(dto.getUsername());
	    user.setEmail(dto.getEmail());
	    user.setPassword(passwordEncoder.encode(dto.getPassword()));
	    user.setRole(roleEnum);
	    
	    userRepository.save(user);
	    
	    Map<String, Object> response = new HashMap<>();
	    response.put("message", "Registration successful");
	    response.put("username", user.getUsername());
	    response.put("role", user.getRole());
	    response.put("To Login", "/auth/login");

	    return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}


	@Override
	public AuthResponseDto authenticate(LoginDto loginDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> getAllUsers() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto getUserById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void updateUser(Long id, UpdateUserDto dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteUser(Long id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void assignRole(Long id, Role roleName) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void logout(String token) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public AuthResponseDto refreshToken(String refreshToken) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto getCurrentUser(Authentication authentication) {
		// TODO Auto-generated method stub
		return null;
	}

    
}

