package com.vilt.saraswati.dto;

import com.vilt.saraswati.model.Role;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;



@Data
@Getter
@Setter
@AllArgsConstructor
public class UpdateUserDto {
    private String username;
    private String emailString;
    private String password;
}

