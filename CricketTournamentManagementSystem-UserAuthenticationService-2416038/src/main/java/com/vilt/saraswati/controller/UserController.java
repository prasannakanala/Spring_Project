package com.vilt.saraswati.controller;

import java.util.HashMap;
import java.util.LinkedHashMap;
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

import com.vilt.saraswati.dto.LoginResponseDto;
import com.vilt.saraswati.dto.LoginDto;
import com.vilt.saraswati.dto.UpdateUserDto;
import com.vilt.saraswati.dto.UserDto;
import com.vilt.saraswati.dto.UserProfileDto;
import com.vilt.saraswati.model.Role;
import com.vilt.saraswati.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin")
//@RequestMapping("/api/admin")
public class UserController {
	// not protected
	@GetMapping
	public ResponseEntity<?> welcome() {
		
		HashMap<String, String> endpoints = new LinkedHashMap<>();
		endpoints.put("Admin DashBoard", "Welcome");
		endpoints.put("View all Users", "/admin/users");
        endpoints.put("Get User by id", "/admin/users/{id}");
        endpoints.put("Get User by Role", "admin/users/{role}");
        endpoints.put("Delete User by id", "/admin/users/{id}");
        endpoints.put("Get All tournaments", "/tournaments");
        endpoints.put("Get tournament by id", "/tournaments/{id}");
        endpoints.put("Create tournaments", "/tournaments");
        endpoints.put("Update tournament by id", "/tournaments/{id}");
        endpoints.put("Delete tournament by id", "/tournaments/{id}");
		return new ResponseEntity<>(endpoints, HttpStatus.OK);
	}
	@Autowired 
    private UserService userService;

    // Get all users
	@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public ResponseEntity<List<UserProfileDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // Get user by ID
    @GetMapping("/users/{id}")
    public ResponseEntity<UserProfileDto> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }
    
    
 // Get user by Role
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users/role")
    public ResponseEntity<?> getUserByRole(@RequestParam String role) { // generally return list of users 
    	if (role == null || role.isBlank()) {
            return ResponseEntity.badRequest().body("role cannot be empty");
        }
    	List<UserProfileDto> users = userService.getUsersByRole(role);
    	if(users.isEmpty())
    	{
    		return ResponseEntity.ok("No "+role+" added yet.");
    	}
        return ResponseEntity.ok(users);
    }
    

    // Update user
    @PreAuthorize("hasRole('ORGANISER') and !hasRole('ADMIN')")
    @PutMapping("/users/{id}")
    public ResponseEntity<UserProfileDto> updateUser(@PathVariable Long id,
                                                     @RequestBody UpdateUserDto userDto,
                                                     @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(userService.updateUser(id, userDto,token));
    }


    // Delete user
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

//    // Assign role to user
//    @PostMapping("/users/{id}/assign-role")
//    public ResponseEntity<String> assignRole(@PathVariable Long id, @RequestParam String roleName) {
//        userService.assignRoleToUser(id, roleName);
//        return ResponseEntity.ok("Role assigned successfully");
//    }

}
