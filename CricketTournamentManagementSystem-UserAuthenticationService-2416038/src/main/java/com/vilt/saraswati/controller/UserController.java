package com.vilt.saraswati.controller;

import java.util.List;

import javax.crypto.interfaces.DHPublicKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vilt.saraswati.dto.AuthResponseDto;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.UpdateUserDto;
import com.vilt.saraswati.dto.UserDto;
import com.vilt.saraswati.model.Role;
import com.vilt.saraswati.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	private UserService userService;

	// not protected
	@GetMapping
	public ResponseEntity<String> welcome() {
		return new ResponseEntity<String>("Welcome to Users", HttpStatus.OK);
	}

//	// protected and role based access controlled
//
//	@GetMapping
//	public ResponseEntity<List<UserDto>> getAllUsers() {
//		return ResponseEntity.ok(userService.getAllUsers());
//	}
//
//	@GetMapping("/{id}")
//	public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
//		return ResponseEntity.ok(userService.getUserById(id));
//	}
//
//	@PutMapping("/{id}")
//	public ResponseEntity<String> updateUser(@PathVariable Long id, @RequestBody UpdateUserDto dto) {
//		userService.updateUser(id, dto);
//		return ResponseEntity.ok("User updated");
//	}
//
//	@DeleteMapping("/{id}")
//	public ResponseEntity<String> deleteUser(@PathVariable Long id) {
//		userService.deleteUser(id);
//		return ResponseEntity.ok("User deleted");
//	}
//
//	@PostMapping("/{id}/assign-role")
//	public ResponseEntity<String> assignRole(@PathVariable Long id, @RequestParam Role roleName) {
//		userService.assignRole(id, roleName);
//		return ResponseEntity.ok("Role assigned");
//	}
}
