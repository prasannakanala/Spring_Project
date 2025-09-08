package com.vilt.saraswati.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;

import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.UpdateUserDto;
import com.vilt.saraswati.dto.UserDto;
import com.vilt.saraswati.dto.UserProfileDto;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.model.Role;
import com.vilt.saraswati.model.User;

import jakarta.validation.Valid;
//extends UserDetailsService bcz we need a user details object provided by UserDetailsService 
//which is given to Authentication Manager to provide a custom or req Authentication provider
public interface UserService{
    User registerUser(@Valid UserRegistrationDto user);
    LoginResponseDto loginUser(LoginDto loginDto);//for authenticating

//    UserDto getUserById(Long id);
//    void updateUser(Long id, UpdateUserDto dto);
//    void assignRole(Long id, Role roleName);
//    void logout(String token);
//    AuthResponseDto refreshToken(String refreshToken);
//    UserDto getCurrentUser(Authentication authentication);
    
    public List<UserProfileDto> getAllUsers();
    public UserProfileDto getUserById(Long id);
    public UserProfileDto updateUser(Long id, UpdateUserDto userDto);
    public void deleteUser(Long id);
//    public void assignRoleToUser(Long userId, String roleName);

}

