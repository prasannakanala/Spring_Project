package com.vilt.saraswati.dto;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;



@Data
@Getter
@Setter
@AllArgsConstructor
public class UserRegistrationDto{

    @NotNull
    @Size(min = 8, max = 20)
    private String username;

    @Email
    @NotNull
    private String email;

    @NotNull
    @Pattern(
      regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
      message = "Password must be at least 8 characters, include a digit, uppercase letter, special character, and no spaces"
    )
    private String password;

    @NotNull(message = "Role cannot be null")
    private String role;
}

