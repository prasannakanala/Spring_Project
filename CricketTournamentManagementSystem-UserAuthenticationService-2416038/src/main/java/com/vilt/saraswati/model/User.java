package com.vilt.saraswati.model;

import java.time.LocalDateTime;

import com.vilt.saraswati.model.*;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;

    @NotNull(message = "Username cannot be empty")
    @Size(min = 5, max = 20,message = "Username should be atleast 5 charcaters and max 20 characters ")
    @Column(name = "user_name", unique = true, nullable = false)
    private String username;
    
    @Email
    @NotNull
    private String email;

    @NotNull
    @Pattern(
      regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
      message = "Password must be at least 8 characters, include a digit, uppercase letter, special character, and no spaces"
    )
    @Column(name = "password",nullable = false)
    private String password;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private Role role;


    @Column(name = "created_at",nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updates_at")
    private LocalDateTime updatedAt;


    
 // Getters and setters

	
//  @PreUpdate
//  public void setUpdatedAt() {
//      this.updatedAt = LocalDateTime.now();
//  }
   
}
