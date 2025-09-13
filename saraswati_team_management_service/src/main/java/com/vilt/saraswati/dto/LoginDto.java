package com.vilt.saraswati.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;



@Data
@Getter
@Setter
@AllArgsConstructor
public class LoginDto {
    private String username;
    private String password;
}

