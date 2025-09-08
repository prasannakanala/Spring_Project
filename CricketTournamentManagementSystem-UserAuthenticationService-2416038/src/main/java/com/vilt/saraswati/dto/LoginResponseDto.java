package com.vilt.saraswati.dto;

import java.time.LocalDateTime;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;



@Data
@Getter
@Setter
@AllArgsConstructor
public class LoginResponseDto {
    private String token;
    private Date expiresAt;
    private String message;
}

