package com.vilt.saraswati.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.vilt.saraswati.dto.AuthResponseDto;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.UpdateUserDto;
import com.vilt.saraswati.dto.UserDto;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.model.Role;

import jakarta.validation.Valid;
//extends UserDetailsService bcz we need a user details object provided by UserDetailsService 
//which is given to Authentication Manager to provide a custom or req Authentication provider
public interface UserService extends UserDetailsService{
    ResponseEntity<?> registerUser(@Valid UserRegistrationDto user);
    AuthResponseDto authenticate(LoginDto loginDto);
    List<UserDto> getAllUsers();
    UserDto getUserById(Long id);
    void updateUser(Long id, UpdateUserDto dto);
    void deleteUser(Long id);
    void assignRole(Long id, Role roleName);
    void logout(String token);
    AuthResponseDto refreshToken(String refreshToken);
    UserDto getCurrentUser(Authentication authentication);
}

