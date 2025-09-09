package com.vilt.saraswati.service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.vilt.saraswati.config.JwtUtil;
import com.vilt.saraswati.config.UserPrinciple;
import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.UpdateUserDto;
import com.vilt.saraswati.dto.UserDto;
import com.vilt.saraswati.dto.UserProfileDto;
import com.vilt.saraswati.dto.UserRegistrationDto;
import com.vilt.saraswati.exception.UserAlreadyExistsException;
import com.vilt.saraswati.exception.UserNotFoundException;
import com.vilt.saraswati.model.Role;
import com.vilt.saraswati.model.User;
import com.vilt.saraswati.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	 @Autowired
    private AuthenticationManager authenticationManager;
	
    @Autowired
    private JwtUtil jwtUtil;
	
	@Override
	public User registerUser(UserRegistrationDto dto) {
	    if (dto.getRole().equalsIgnoreCase("admin")) {
	        throw new IllegalArgumentException("Admin registration not allowed via API");
	    }

	    if (userRepository.existsByUsername(dto.getUsername()) || userRepository.existsByEmail(dto.getEmail())) {
	        throw new UserAlreadyExistsException("Username or email already exists");
	    }

	    Role roleEnum;
	    try {
	        roleEnum = Role.valueOf(dto.getRole().toUpperCase());
	    } catch (IllegalArgumentException e) {
	        throw new IllegalArgumentException("Invalid role: must be player or organiser");
	    }

	    User user = new User();
	    user.setUsername(dto.getUsername());
	    user.setEmail(dto.getEmail());
	    user.setPassword(passwordEncoder.encode(dto.getPassword()));
	    user.setRole(roleEnum);

	    return userRepository.save(user);
	}


	public LoginResponseDto loginUser(LoginDto dto) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtUtil.generateToken(authentication);
        Date expiresAt = jwtUtil.extractExpiration(jwt);
        String message = "Login successful! Welcome, " + dto.getUsername();

        return new LoginResponseDto(jwt, expiresAt, message);
    }

	 //  Get all users
    @Override
    public List<UserProfileDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToProfileDto)
                .collect(Collectors.toList());
    }

    //  Get user by ID
    @Override
    public UserProfileDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
        return convertToProfileDto(user);
    }

    //  Update user
    @Override
    public UserProfileDto updateUser(Long id, UpdateUserDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        User updated = userRepository.save(user);
        return convertToProfileDto(updated);
    }

    //  Delete user
    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + id));
        userRepository.delete(user);
    }

//    //  Assign role to user
//    @Override
//    public void assignRoleToUser(Long userId, String roleName) {
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));
//
//        Role role = roleRepo.findByName(roleName.toUpperCase())
//                .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
//
//        user.getRoles().add(role);
//        userRepository.save(user);
//    }

    //  Converting Entity to ProfileDTO bcz we dont need all info 
    private UserProfileDto convertToProfileDto(User user) {
        UserProfileDto dto = new UserProfileDto();
        dto.setId(user.getId());;
        dto.setEmail(user.getEmail());
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole().name());
        return dto;
    }
    
}

