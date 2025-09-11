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
    @Size(min = 6, max = 20,message = "Username should have min 6 charecters and max 20 characters")
    private String username;

    @Email
    @NotNull(message = "Email cannot be null")
    @Pattern(
    		  regexp = "^[A-Za-z0-9._%+-]+@gmail\\.com$",
    		  message = "Email must end with @gmail.com"
    		)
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

